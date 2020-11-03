package com.mz3co.fleet.admin.controller;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.httpModel.HttpClientCombox;
import com.mz3co.fleet.admin.service.ClientService;
import com.mz3co.fleet.admin.util.MyUtil;
import com.mz3co.fleet.dataaccess.model.Client;
import com.mz3co.fleet.dataaccess.model.Driver;

@Controller
@RequestMapping(value = "/client")
public class ClientController {

	@Autowired
	private ClientService clientService;

	@RequestMapping(value = "/list.do")
	public @ResponseBody
	Object list(HttpServletRequest req, Client client) {

		Integer pageSize = Integer.parseInt(req.getParameter("rows"));
		Integer pageNow = Integer.parseInt(req.getParameter("page"));
		Map<String, Object> map = clientService.getClientByPage(client,
				pageSize, pageNow);
		return JSONObject.fromObject(map);
	}

	
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save.do")
	public @ResponseBody
	String save(HttpServletRequest req) {
		// String deleted = req.getParameter("deleted");
		String inserted = req.getParameter("inserted");
		String updated = req.getParameter("updated");

//		JSONUtils.getMorpherRegistry().registerMorpher(
//				new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
		
		boolean returnFlag = false;
		if (inserted != null) {
			JSONArray jsonArray = JSONArray.fromObject(inserted);
			List<Client> listInserted = (List<Client>) JSONArray.toCollection(
					jsonArray, Client.class);
			returnFlag = clientService.insert(listInserted);

		}
		if (updated != null) {
			JSONArray jsonArray = JSONArray.fromObject(updated);
			List<Client> listUpdated = (List<Client>) JSONArray.toCollection(
					jsonArray, Client.class);
			returnFlag = clientService.update(listUpdated);
		}
		return returnFlag == true?"success":"error";
	}

	@RequestMapping(value = "/add.do")
	public @ResponseBody
	String addd(HttpServletRequest req) {

		return "success";
	}

	@RequestMapping(value = "/delete.do")
	public @ResponseBody
	String delete(HttpServletRequest req) {
		String ids = req.getParameter("ids");
		String[] cIds= ids.split(",");
		return clientService.delete(cIds) == true?"success":"error";
	}


	@RequestMapping(value = "/getClientCombox.do")
	public @ResponseBody
	Object getClientCombox(@RequestParam(value = "type", required = false) String type) {
		//type = MyUtil.toUTF8(type);
		String[] types=type.split(",");
		if(types.length==1){
		    List<HttpClientCombox> list = clientService.getClientCombox(type);
		    return JSONArray.fromObject(list);
		}
		else{
		    List<HttpClientCombox>list= clientService.getClientCombox(types[0]);
		    List<HttpClientCombox>list2= clientService.getClientCombox(types[1]);
            list.addAll(list2);
            return JSONArray.fromObject(list);
        }
		
	}
	
	@RequestMapping(value = "/getClientEmailCombox.do")
	public  @ResponseBody
	Object getClientEmail(@RequestParam(value = "clientId", required = false) Long clientId) {
		  Client client= clientService.getByPrimaryKey(clientId);
		  String clientemail="[{clientEmail:'" + client.getRemark()+"'}]";
		  JSONArray jsonArray=JSONArray.fromObject(clientemail);
		  return jsonArray;
	}
	
	@RequestMapping(value = "/getChargeNameCombox.do")
	public  @ResponseBody
	Object getChargeName(@RequestParam(value = "clientId", required = false) Long clientId) {
		  Client client= clientService.getByPrimaryKey(clientId);
		  String chargename="[{chargeName:'" + client.getEmpName()+"'}]";
		  JSONArray jsonArray=JSONArray.fromObject(chargename);
		  return jsonArray;
	}

}