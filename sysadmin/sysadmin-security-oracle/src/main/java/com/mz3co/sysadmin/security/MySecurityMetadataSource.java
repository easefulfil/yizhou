package com.mz3co.sysadmin.security;
/**
 * 
 * @author M
 *
 */
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.access.SecurityConfig;
import org.springframework.security.web.FilterInvocation;
import org.springframework.security.web.access.intercept.FilterInvocationSecurityMetadataSource;

import com.mz3co.sysadmin.service.utils.SysConst;
import com.mz3co.sysadmin.service.utils.SysResourcesTreeNode;

public class MySecurityMetadataSource implements FilterInvocationSecurityMetadataSource {
	

	public synchronized Collection<ConfigAttribute> getAttributes(Object object)	throws IllegalArgumentException {
		String requestUrl= ((FilterInvocation) object).getRequestUrl();
		if(requestUrl.contains("?"))
			requestUrl=requestUrl.substring(0, requestUrl.indexOf("?"));
		List<Integer> resourceId=SysConst.RESOURCESTREE.resourceMatching(requestUrl);
		Collection<ConfigAttribute> configAttributes = getConfigAttributes(resourceId);
		return configAttributes;
	}
	
	/**
	 * 获取当前访问的资源所需要的权限集合(-->角色集合)
	 * @param resourceIdList
	 * @return
	 */
	private Collection<ConfigAttribute>  getConfigAttributes(List<Integer> resourceIdList){
		Collection<ConfigAttribute> configAttributes =new ArrayList<ConfigAttribute>();
		if(resourceIdList.size()==0)
			configAttributes.add(new SecurityConfig("-1"));//�?��权限
		else{
			for(Integer resourceId: resourceIdList){
				Map<Integer, SysResourcesTreeNode> resTree=SysConst.RESOURCESTREE.getTree();
				Integer currentId=resourceId;
				do{
					Set<Integer> roles=SysConst.ROLE_RESOURCE.getRoles(new BigDecimal(currentId));
					if(roles!=null){
						for(Integer role:roles){
							configAttributes.add(new SecurityConfig(role.toString()));
						}
					}
				currentId=resTree.get(currentId).getParentid().intValue();
				}while(!currentId.equals(new Integer(0)));
			}
			configAttributes.add(new SecurityConfig("-999888"));//超级管理�?
		}
		return configAttributes;
	}
	

	
	
	

	public Collection<ConfigAttribute> getAllConfigAttributes() {
		return null;
	}

	public boolean supports(Class<?> clazz) {
		return true;
	}

}
