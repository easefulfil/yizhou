package com.mz3co.fleet.admin.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.sysadmin.model.SysUsers;
import com.mz3co.sysadmin.service.SysRolesResourcesService;
import com.mz3co.sysadmin.service.utils.SysConst;

/**
 * 负责处理登录菜单功能
 * @author huangxin
 *
 */
@Controller
@RequestMapping(value = "/loginMenu")
public class LoginMenuController {
	@Autowired
	private SysRolesResourcesService rolesResourcesService;
	
	/**
	 * 构建菜单JSON串
	 * 包括menu和resourceIds两个部分
	 * menu:所有的2级菜单
	 * resourceIds:所有的3级及以上菜单id
	 * @param resourceIds 角色对应的所有资源id
	 * @return 菜单JSON串
	 */
	private JSONObject constructMenuJson(List<Integer> resourceIds) {
		JSONObject resultJson = new JSONObject();
		JSONObject menuJSON = SysConst.RESOURCESTREE
				.bulidMenuResourceTree(resourceIds);
		resultJson.put("menu", menuJSON);
		JSONArray resourceIdsJson = new JSONArray();
		for (Integer rid : resourceIds) {
			JSONObject ridObj = new JSONObject();
			ridObj.put("id", rid);
			resourceIdsJson.add(ridObj);
		}
		resultJson.put("resourceIds", resourceIdsJson);
		return resultJson;
	}

	@RequestMapping(value = "/getMenus.do")
	public @ResponseBody String getMenu(HttpServletRequest req){
		SysUsers login_user = (SysUsers)req.getSession().getAttribute("user_login");
		//返回可以获得的菜单列表(资源ID)
		List<Integer> resourceIds = rolesResourcesService.getResourcesIdList(login_user.getId().intValue());
		return constructMenuJson(resourceIds).toString();
	}
}
