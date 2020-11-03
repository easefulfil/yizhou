package com.mz3co.sysadmin.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mz3co.sysadmin.dao.SysRolesResourcesMapper;
import com.mz3co.sysadmin.service.utils.ReflectionUtils;
import com.mz3co.sysadmin.service.utils.RoleResourceOrganization;
import com.mz3co.sysadmin.service.utils.SysConst;
import com.mz3co.sysadmin.service.utils.SysOrganizationStructureTreeNode;
import com.mz3co.sysadmin.service.utils.SysResourcesTreeNode;
import com.mz3co.sysadmin.service.SysRolesResourcesService;
import com.mz3co.sysadmin.service.SysUsersRolesService;
import com.mz3co.sysadmin.model.SysOrganizationStructure;
import com.mz3co.sysadmin.model.SysResources;
import com.mz3co.sysadmin.model.SysRolesResources;
import com.mz3co.sysadmin.model.SysRolesResourcesExample;
import com.mz3co.sysadmin.model.SysUsersRoles;
import com.mz3co.sysadmin.model.SysRolesResourcesExample.Criteria;

@Service
public class SysRolesResourcesServiceImpl implements SysRolesResourcesService {

	@Autowired
	private SysRolesResourcesMapper rolesResourcesMapper;

	@Autowired
	private SysResourcesServiceImpl resourcesService;

	@Autowired
	private SysUsersRolesService usersRolesService;

	@Autowired
	private SysOrganizationStructureServiceImpl organizationStructureService;

	/**
	 * 获得所有的资源，并根据指定角色已分配的资源，设置资源node checked= true
	 */
	public List<SysResourcesTreeNode> getRolesResources(String roleId) {

		if (roleId == null || "".equals(roleId))
			return null;

		SysRolesResourcesExample example = new SysRolesResourcesExample();

		example.or().andRidEqualTo(new BigDecimal(Integer.parseInt(roleId)));
		
		example.setOrderByClause(" \"resid\" asc");

		List<SysRolesResources> rsList = rolesResourcesMapper
				.selectByExample(example);

		List<String> types = new ArrayList<String>();
		types.add("用户");
		types.add("数据");

		List<SysResources> resList = resourcesService.getResources(types);
		// Map<Integer,ResourcesTreeNode> rtnMap =
		// Const.RESOURCESTREE_UNINCLUDE_BUSINESS.getTree();

		List<SysResourcesTreeNode> rtnList = new ArrayList<SysResourcesTreeNode>();
		for (SysResources res : resList) {

			SysResourcesTreeNode rtNode = new SysResourcesTreeNode();

//			ReflectionUtils.parentToChild(res, rtNode);
			
			BeanUtils.copyProperties(res, rtNode);
			boolean selected = this.isSelectedResource(rtNode, rsList);
			rtNode.setChecked(selected);
			rtNode.setName(res.getText());
			
			rtnList.add(rtNode);

		}

		// System.out.println(JSONArray.fromObject(rtnList));

		return rtnList;

	}

	/**
	 * 判断指定的节点及其孩子节点是否分配给角色，如分配给角色，则设置checked == true
	 * 
	 * @param rtNode
	 * @param rsList
	 * @return
	 */
	private boolean isSelectedResource(SysResourcesTreeNode rtNode,
			List<SysRolesResources> rsList) {

		// 根据角色已分配的资源，设置资源树的节点是否选中
		for (SysRolesResources rs : rsList) {

			if (rs.getResid().equals(rtNode.getId()))
				return true;

		}


		return false;
	}

	/**
	 * 1 获得指定resourcesId 的所有叶子节点 2 依次插入叶子节点 2.1 需判断 roleId，resourceId 的节点是否已分配
	 * 2.2 将未分配的资源的 roleId，resourceId 插入到 roles_resources表中
	 */
	@Transactional
	public boolean insert(String roleId, String resourceId) {

		if (roleId == null || "".equals(roleId) || resourceId == null
				|| "".equals(resourceId))
			return false;

		// todo1 根据resourceId 返回其所有的叶子节点
		List<SysResourcesTreeNode> childrenTreeNodes = SysConst.RESOURCESTREE_UNINCLUDE_BUSINESS
				.getLeafNodes(SysConst.RESOURCESTREE_UNINCLUDE_BUSINESS
						.getNode(Integer.parseInt(resourceId)));

		boolean re = false;
		for (SysResourcesTreeNode node : childrenTreeNodes) {

			SysRolesResources record = new SysRolesResources();

			record.setRid(new BigDecimal(Integer.parseInt(roleId)));
			record.setResid(node.getId());
			String resourceType = SysConst.RESOURCESTREE_UNINCLUDE_BUSINESS
					.typeOfResource(node.getId().intValue());
			if (resourceType != null && resourceType.equals("数据"))
				record.setOrganizationId(new BigDecimal(-1));

			if (this.isExistRoleResource(Integer.parseInt(roleId), node.getId().intValue()))
				continue;
			else
				re = rolesResourcesMapper.insertSelective(record) == 1 ? true
						: false;
		}

		if (re) {
			// 同步系统常量
			init_ROLE_RESOURCE();
		}

		return true;
	}

	/**
	 * 判断指定roleId，resourcesId的记录是否存在
	 * 
	 * @param roleId
	 * @param resourceId
	 * @return
	 */
	private boolean isExistRoleResource(Integer roleId, Integer resourceId) {

		SysRolesResourcesExample example = new SysRolesResourcesExample();
		Criteria criteria = example.createCriteria();

		criteria.andRidEqualTo(new BigDecimal(roleId));
		criteria.andResidEqualTo(new BigDecimal(resourceId));

		if (rolesResourcesMapper.countByExample(example) > 0)
			return true;

		return false;

	}

	public boolean insert(String roleId, String resourceId, String orgStrId) {

		if (roleId == null || "".equals(roleId) || resourceId == null
				|| "".equals(resourceId) || orgStrId == null
				|| "".equals(orgStrId))
			return false;

		SysRolesResources rs = new SysRolesResources();

		rs.setRid(new BigDecimal(Integer.parseInt(roleId)));
		rs.setResid(new BigDecimal(Integer.parseInt(resourceId)));
		Integer orgId = Integer.parseInt(orgStrId);
		if (orgId == null)
			orgId = new Integer(-1);
		rs.setOrganizationId(new BigDecimal(orgId));

		boolean re = rolesResourcesMapper.insertSelective(rs) == 1 ? true
				: false;
		if (re) {
			// 同步系统常量
			init_ROLE_RESOURCE();
		}
		return re;
	}

	/**
	 * 1 获得指定resourcesId 的所有叶子节点 2 依次删除叶子节点
	 */
	@Transactional
	public boolean delete(String roleId, String resourceId) {

		if (roleId == null || "".equals(roleId) || resourceId == null
				|| "".equals(resourceId))
			return false;

		// todo1 根据resourceId 返回其所有的叶子节点
		List<SysResourcesTreeNode> childrenTreeNodes = SysConst.RESOURCESTREE_UNINCLUDE_BUSINESS
				.getLeafNodes(SysConst.RESOURCESTREE_UNINCLUDE_BUSINESS
						.getNode(Integer.parseInt(resourceId)));

		for (SysResourcesTreeNode node : childrenTreeNodes) {

			this.deleteLeafResource(Integer.parseInt(roleId), node.getId().intValue());

		}
		init_ROLE_RESOURCE();
		return true;
	}

	/**
	 * 删除已分配的叶子节点资源
	 * 
	 * @param roleId
	 * @param resourceId
	 * @return
	 */
	private boolean deleteLeafResource(Integer roleId, Integer resourceId) {
		SysRolesResourcesExample example = new SysRolesResourcesExample();
		Criteria criteria = example.createCriteria();
		criteria.andRidEqualTo(new BigDecimal(roleId));
		criteria.andResidEqualTo(new BigDecimal(resourceId));
		boolean re = rolesResourcesMapper.deleteByExample(example) < 1 ? true
				: false;

		if (re) {
			// 同步系统常量
			init_ROLE_RESOURCE();
		}
		return re;

	}

	/**
	 * 获得指定角色，指定资源id 已分配的组织架构
	 */
	@Override
	public List<SysOrganizationStructureTreeNode> getRolesResourcesOS(
			String roleId, String resourceId) {

		if (roleId == null || resourceId == null || "".equals(roleId)
				|| "".equals(resourceId))
			return null;

		SysRolesResourcesExample example = new SysRolesResourcesExample();

		Criteria criteria = example.createCriteria();

		criteria.andRidEqualTo(new BigDecimal(Integer.parseInt(roleId)));
		criteria.andResidEqualTo(new BigDecimal(Integer.parseInt(resourceId)));

		List<SysRolesResources> rsList = rolesResourcesMapper
				.selectByExample(example);

		List<SysOrganizationStructure> osList = organizationStructureService
				.getOrganizationStructure();

		List<SysOrganizationStructureTreeNode> ostnList = new ArrayList<SysOrganizationStructureTreeNode>();
		for (SysOrganizationStructure os : osList) {

			SysOrganizationStructureTreeNode osNode = new SysOrganizationStructureTreeNode();

//			ReflectionUtils.parentToChild(os, osNode);

			BeanUtils.copyProperties(os, osNode);
			osNode.setChecked(this.isSelectedOrganizationStructure(osNode,
					rsList));

			ostnList.add(osNode);

		}

		return ostnList;

	}

	/**
	 * 判断指定的节点是否选中
	 * 
	 * @param rtNode
	 * @param rsList
	 * @return
	 */
	private boolean isSelectedOrganizationStructure(
			SysOrganizationStructureTreeNode osNode, List<SysRolesResources> rsList) {

		// 根据角色已分配的资源，设置资源树的节点是否选中
		for (SysRolesResources rs : rsList) {

			if (rs.getOrganizationId().equals(osNode.getOsId()))
				return true;

		}

		return false;
	}

	@Override
	public boolean delete(String roleId, String resourceId, String orgStrId) {

		if (roleId == null || "".equals(roleId) || resourceId == null
				|| "".equals(resourceId) || orgStrId == null
				|| "".equals(orgStrId))
			return false;

		// TODO Auto-generated method stub
		SysRolesResourcesExample example = new SysRolesResourcesExample();
		Criteria criteria = example.createCriteria();
		criteria.andRidEqualTo(new BigDecimal(Integer.parseInt(roleId)));
		criteria.andResidEqualTo(new BigDecimal(Integer.parseInt(resourceId)));
		criteria.andOrganizationIdEqualTo(new BigDecimal(Integer.parseInt(orgStrId)));

		boolean re = rolesResourcesMapper.deleteByExample(example) == 1 ? true
				: false;
		if (re) {
			// 同步系统常量
			init_ROLE_RESOURCE();
		}
		return re;
	}

	@Override
	public void init_ROLE_RESOURCE() {
		SysRolesResourcesExample example = new SysRolesResourcesExample();
		Criteria criteria = example.createCriteria();
		criteria.andStatusIsNull();

		List<SysRolesResources> listRolesResources = rolesResourcesMapper
				.selectByExample(example);

		SysConst.ROLE_RESOURCE = new RoleResourceOrganization();
		SysConst.ROLE_RESOURCE.updateRRO(listRolesResources);
	}

	@Override
	public boolean delete(Integer roleId) {
		// TODO Auto-generated method stub

		SysRolesResourcesExample example = new SysRolesResourcesExample();
		example.or().andRidEqualTo(new BigDecimal(roleId));

		rolesResourcesMapper.deleteByExample(example);

		init_ROLE_RESOURCE();

		return true;
	}

	@Override
	public String getResourcesIds(Integer userId) {

		List<Integer> resIdList = this.getResourcesIdList(userId);

		String resourceIds = "";
		// 将List 转为String
		for (Integer rId : resIdList) {

			resourceIds += "RESOURCE_" + rId + "||";
		}

		return resourceIds;
	}

	@Override
	public List<Integer> getResourcesIdList(Integer userId) {

		List<SysUsersRoles> urList = usersRolesService.getUserRoles(userId);

		List<BigDecimal> roleIdList = new ArrayList<BigDecimal>();

		for (SysUsersRoles ur : urList) {
			roleIdList.add(ur.getRid());

		}
		
		SysRolesResourcesExample example = new SysRolesResourcesExample();
		
		example.setDistinct(true);
		example.or().andRidIn(roleIdList);

		List<Integer> resIdList = new ArrayList<Integer>();

		List<SysRolesResources> rsList = rolesResourcesMapper
				.selectByExample(example);

		for (SysRolesResources rs : rsList) {

			if (!resIdList.contains(rs.getResid()))
				resIdList.add(rs.getResid().intValue());
		}

		return resIdList;
	}

}
