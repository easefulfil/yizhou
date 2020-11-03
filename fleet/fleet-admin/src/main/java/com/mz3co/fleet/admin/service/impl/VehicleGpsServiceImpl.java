package com.mz3co.fleet.admin.service.impl;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.httpModel.HttpVehicle;
import com.mz3co.fleet.admin.service.VehicleGpsService;
import com.mz3co.fleet.dataaccess.dao.VehicleGpsMapper;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.dataaccess.model.VehicleExample;
import com.mz3co.fleet.dataaccess.model.VehicleGps;
import com.mz3co.fleet.dataaccess.model.VehicleGpsExample;
import com.mz3co.fleet.dataaccess.model.VehicleGpsExample.Criteria;
import com.mz3co.fleet.util.DateUtils;

@Service
public class VehicleGpsServiceImpl implements VehicleGpsService {
	@Autowired
	private VehicleGpsMapper vehicleGpsMapper;
	@Autowired
	private VehicleMapper vehicleMapper;
	
	
	@Autowired
    private DataSource dataSource;

	String[] provinces = { "北京", "天津", "上海", "重庆", "河北", "河南", "云南", "辽宁",
			"黑龙江", "湖南", "安徽", "山东", "新疆", "江苏", "浙江", "江西", "湖北", "广西", "甘肃",
			"山西", "内蒙古", "陕西", "吉林", "福建", "贵州", "广东", "青海", "西藏", "四川", "宁夏",
			"海南", "台湾", "香港", "澳门" };
	String[] cities = { "东城区", "西城区", "崇文区", "宣武区", "海淀区", "朝阳区", "丰台区",
			"石景山区通州区", "顺义区", "房山区", "大兴区,", "昌平区", "怀柔区", "平谷区", "门头沟区,",
			"密云县", "延庆县", "和平区", "南开区", "河西区", "河东区", "河北区", "红桥区", "东丽区",
			"西青区", "津南区", "北辰区", "武清区", "宝坻区", "静海县", "宁河县", "蓟县", "大港区",
			"塘沽区", "红桥区", "黄浦区", "卢湾区", "徐汇区", "长宁区", "静安区", "普陀区", "闸北区",
			"虹口区", "杨浦区", "宝山区", "闵行区", "嘉定区,", "浦东新区", "松江区", "金山区", "青浦区",
			"南汇区", "奉贤区", "崇明县", "渝中区", "大渡口区", "江北区", "沙坪坝区", "九龙坡区", "南岸区",
			"北碚区", "渝北区", "巴南区", "涪陵区", "綦江区", "大足区", "长寿区", "江津区", "合川区",
			"永川区", "南川区", "璧山区", "铜梁区", "潼南区", "荣昌区", "万州区", "开州区", "黔江区",
			"梁平县", "城口县", "丰都县", "垫江县", "忠县", "云阳县", "奉节县", "巫山县", "巫溪县",
			"武隆县", "石柱土家族自治县", "秀山土家族苗族自治县", "酉阳土家族苗族自治县", "彭水苗族土家族自治县",
			"巴音郭楞蒙古自治州", "和田地区", "哈密地区", "阿克苏地区", "阿勒泰地区", "喀什地区", "塔城地区",
			"昌吉回族自治州", "克孜勒苏柯尔克孜自治州", "吐鲁番地区", "伊犁哈萨克自治州", "博尔塔拉蒙古自治州",
			"乌鲁木齐市", "克拉玛依市", "阿拉尔市", "图木舒克市", "五家渠市", "石河子市", "那曲地区", "阿里地区",
			"日喀则地区", "林芝地区", "昌都地区", "山南地区", "拉萨市", "呼伦贝尔市", "阿拉善盟", "锡林郭勒盟",
			"鄂尔多斯市", "赤峰市", "巴彦淖尔市", "通辽市", "乌兰察布市", "兴安盟", "包头市", "呼和浩特市",
			"乌海市", "海西蒙古族藏族自治州", "玉树藏族自治州", "果洛藏族自治州", "海南藏族自治州", "海北藏族自治州",
			"黄南藏族自治州", "海东地区", "西宁市", "甘孜藏族自治州", "阿坝藏族羌族自治州", "凉山彝族自治州", "绵阳市",
			"达州市", "广元市", "雅安市", "宜宾市", "乐山市", "南充市", "巴中市", "泸州市", "成都市",
			"资阳市", "攀枝花市", "眉山市", "广安市", "德阳市", "内江市", "遂宁市", "自贡市", "黑河市",
			"大兴安岭地区", "哈尔滨市", "齐齐哈尔市", "牡丹江市", "绥化市", "伊春市", "佳木斯市", "鸡西市",
			"双鸭山市", "大庆市", "鹤岗市", "七台河市", "酒泉市", "张掖市", "甘南藏族自治州", "武威市",
			"陇南市", "庆阳市", "白银市", "定西市", "天水市", "兰州市", "平凉市", "临夏回族自治州", "金昌市",
			"嘉峪关市", "普洱市", "红河哈尼族彝族自治州", "文山壮族苗族自治州", "曲靖市", "楚雄彝族自治州",
			"大理白族自治州", "临沧市", "迪庆藏族自治州", "昭通市", "昆明市", "丽江市", "西双版纳傣族自治州",
			"保山市", "玉溪市", "怒江傈僳族自治州", "德宏傣族景颇族自治州", "百色市", "河池市", "桂林市", "南宁市",
			"柳州市", "崇左市", "来宾市", "玉林市", "梧州市", "贺州市", "钦州市", "贵港市", "防城港市",
			"北海市", "怀化市", "永州市", "邵阳市", "郴州市", "常德市", "湘西土家族苗族自治州", "衡阳市",
			"岳阳市", "益阳市", "长沙市", "株洲市", "张家界市", "娄底市", "湘潭市", "榆林市", "延安市",
			"汉中市", "安康市", "商洛市", "宝鸡市", "渭南市", "咸阳市", "西安市", "铜川市", "清远市",
			"韶关市", "湛江市", "梅州市", "河源市", "肇庆市", "惠州市", "茂名市", "江门市", "阳江市",
			"云浮市", "广州市", "汕尾市", "揭阳市", "珠海市", "佛山市", "潮州市", "汕头市", "深圳市",
			"东莞市", "中山市", "延边朝鲜族自治州", "吉林市", "白城市", "松原市", "长春市", "白山市", "通化市",
			"四平市", "辽源市", "承德市", "张家口市", "保定市", "唐山市", "沧州市", "石家庄市", "邢台市",
			"邯郸市", "秦皇岛市", "衡水市", "廊坊市", "恩施土家族苗族自治州", "十堰市", "宜昌市", "襄樊市",
			"黄冈市", "荆州市", "荆门市", "咸宁市", "随州市", "孝感市", "武汉市", "黄石市", "神农架林区",
			"天门市", "仙桃市", "潜江市", "鄂州市", "遵义市", "黔东南苗族侗族自治州", "毕节地区",
			"黔南布依族苗族自治州", "铜仁地区", "黔西南布依族苗族自治州", "六盘水市", "安顺市", "贵阳市", "烟台市",
			"临沂市", "潍坊市", "青岛市", "菏泽市", "济宁市", "德州市", "滨州市", "聊城市", "东营市",
			"济南市", "泰安市", "威海市", "日照市", "淄博市", "枣庄市", "莱芜市", "赣州市", "吉安市",
			"上饶市", "九江市", "抚州市", "宜春市", "南昌市", "景德镇市", "萍乡市", "鹰潭市", "新余市",
			"南阳市", "信阳市", "洛阳市", "驻马店市", "周口市", "商丘市", "三门峡市", "新乡市", "平顶山市",
			"郑州市", "安阳市", "开封市", "焦作市", "许昌市", "濮阳市", "漯河市", "鹤壁市", "大连市",
			"朝阳市", "丹东市", "铁岭市", "沈阳市", "抚顺市", "葫芦岛市", "阜新市", "锦州市", "鞍山市",
			"本溪市", "营口市", "辽阳市", "盘锦市", "忻州市", "吕梁市", "临汾市", "晋中市", "运城市",
			"大同市", "长治市", "朔州市", "晋城市", "太原市", "阳泉市", "六安市", "安庆市", "滁州市",
			"宣城市", "阜阳市", "宿州市", "黄山市", "巢湖市", "亳州市", "池州市", "合肥市", "蚌埠市",
			"芜湖市", "淮北市", "淮南市", "马鞍山市", "铜陵市", "南平市", "三明市", "龙岩市", "宁德市",
			"福州市", "漳州市", "泉州市", "莆田市", "厦门市", "丽水市", "杭州市", "温州市", "宁波市",
			"舟山市", "台州市", "金华市", "衢州市", "绍兴市", "嘉兴市", "湖州市", "盐城市", "徐州市",
			"南通市", "淮安市", "苏州市", "宿迁市", "连云港市", "扬州市", "南京市", "泰州市", "无锡市",
			"常州市", "镇江市", "吴忠市", "中卫市", "固原市", "银川市", "石嘴山市", "儋州市", "文昌市",
			"乐东黎族自治县", "三亚市", "琼中黎族苗族自治县", "东方市", "海口市", "万宁市", "澄迈县",
			"白沙黎族自治县", "琼海市", "昌江黎族自治县", "临高县", "陵水黎族自治县", "屯昌县", "定安县",
			"保亭黎族苗族自治县", "五指山市" };

	@Override
	public List<Map> mapProvinceAndCity() {
		Map<String, Map> mapProvince = new HashMap<String, Map>();
		Map<String, Map> mapCity = new HashMap<String, Map>();
		// mapstatus1-6 Province five Vehicle states
		Map<String, Integer> mapstatus1 = new HashMap<String, Integer>();
		Map<String, Integer> mapstatus2 = new HashMap<String, Integer>();
		Map<String, Integer> mapstatus3 = new HashMap<String, Integer>();
		Map<String, Integer> mapstatus4 = new HashMap<String, Integer>();
		Map<String, Integer> mapstatus5 = new HashMap<String, Integer>();
		Map<String, Integer> mapstatus6 = new HashMap<String, Integer>();

		// mapstatus7-12 Province five Vehicle states
		Map<String, Integer> mapstatus7 = new HashMap<String, Integer>();
		Map<String, Integer> mapstatus8 = new HashMap<String, Integer>();
		Map<String, Integer> mapstatus9 = new HashMap<String, Integer>();
		Map<String, Integer> mapstatus10 = new HashMap<String, Integer>();
		Map<String, Integer> mapstatus11 = new HashMap<String, Integer>();
		Map<String, Integer> mapstatus12 = new HashMap<String, Integer>();

		VehicleExample example = new VehicleExample();
		com.mz3co.fleet.dataaccess.model.VehicleExample.Criteria criteria = example
				.createCriteria();
		// criteria.andStatusIsNotNull();
		criteria.andPositionIsNotNull();
		List<Vehicle> list = vehicleMapper.selectByExample(example);
		for (int i = 0; i < list.size(); i++) {

			String position = list.get(i).getPosition();

			if (StringUtils.isEmpty(position))
				continue;

			String type = list.get(i).getStatus();
			String[] s2 = PositionSplit(position);

			if (StringUtils.isEmpty(type)) {

				mapProvince.put("无状态",
						processProvince(provinces, s2, mapstatus6));
				continue;

			}
			// s2 = {北京市朝阳区 ; 朝阳街-海河西路交叉路口; 中国烟草,鲲鹏饲料,沧兴集团附近; 北京市; 朝阳区}

			// key:type,value: [name:provice,value:count]
			switch (type) {
			case "空车":
				mapProvince.put("空车",
						processProvince(provinces, s2, mapstatus1));
				break;

			case "装货中":
				mapProvince.put("装货中",
						processProvince(provinces, s2, mapstatus2));
				break;

			case "运输中":
				mapProvince.put("运输中",
						processProvince(provinces, s2, mapstatus3));
				break;

			case "卸货中":
				mapProvince.put("卸货中",
						processProvince(provinces, s2, mapstatus4));
				break;

			case "返程":
				mapProvince.put("返程",
						processProvince(provinces, s2, mapstatus5));
				break;

			default:
				mapProvince.put("无状态",
						processProvince(provinces, s2, mapstatus6));
				break;
			}

		}
		System.out.println(mapProvince.toString());

		for (int i = 0; i < list.size(); i++) {
			// if(list.get(i).getPosition() != null &&
			// !"".equals(list.get(i).getPosition())){

			String position = list.get(i).getPosition();

			if (StringUtils.isEmpty(position))
				continue;

			String type = list.get(i).getStatus();
			// s2 = {北京市朝阳区 ; 朝阳街-海河西路交叉路口; 中国烟草,鲲鹏饲料,沧兴集团附近; 北京市; 朝阳区}
			String[] s2 = PositionSplit(position);
			// key:type,value: [name:provice,value:count]

			if (StringUtils.isEmpty(type)) {

				mapCity.put("无状态", processCity(cities, s2, mapstatus12));
				continue;

			}

			switch (type) {
			case "空车":
				mapCity.put("空车", processCity(cities, s2, mapstatus7));
				break;

			case "装货中":
				mapCity.put("装货中", processCity(cities, s2, mapstatus8));
				break;

			case "运输中":
				mapCity.put("运输中", processCity(cities, s2, mapstatus9));
				break;

			case "卸货中":
				mapCity.put("卸货中", processCity(cities, s2, mapstatus10));
				break;

			case "返程":
				mapCity.put("返程", processCity(cities, s2, mapstatus11));
				break;
			default:
				// mapCity.put("无状态", processCity(cities, s2, mapstatus12));
			}
			;

		}
		System.out.println(mapCity.toString());
		List<Map> mapProvinceAndCity = new ArrayList<>();
		mapProvinceAndCity.add(mapProvince);
		mapProvinceAndCity.add(mapCity);
		// JSONArray json1 = JSONArray.fromObject(mapProvince);
		// JSONArray json2 = JSONArray.fromObject(mapCity);
		// System.out.println(json1);
		// System.out.println(json2);
		System.out.println(mapProvinceAndCity.toString());
		return mapProvinceAndCity;

	}

	/**
	 * 将省数据插入到map中
	 * 
	 * @param data
	 *            province or city
	 * @param s2
	 *            {s,road,name,province,city}
	 * @param mapstatus
	 *            which you want to put to the map
	 * @return
	 */
	private Map<String, Integer> processProvince(String[] data, String[] s2,
			Map<String, Integer> mapstatus) {
		if (s2 == null) {
			return mapstatus;
		} else {
			for (int i = 0; i < data.length; i++)
				if (s2[3].contains(data[i])) {
					if (!mapstatus.containsKey(data[i])) {
						mapstatus.put(data[i], 1);
					} else {
						mapstatus.put(data[i], mapstatus.get(data[i]) + 1);
					}
				}
			return mapstatus;
		}
	}

	/**
	 * 将市数据插入到map中
	 * 
	 * @param data
	 *            province or city
	 * @param s2
	 *            {s,road,name,province,city}
	 * @param mapstatus
	 *            which you want to put to the map
	 * @return
	 */
	private Map<String, Integer> processCity(String[] data, String[] s2,
			Map<String, Integer> mapstatus) {
		if (s2 == null) {
			return mapstatus;
		} else {
			for (int i = 0; i < data.length; i++)
				if (s2[4].contains(data[i])) {
					if (!mapstatus.containsKey(data[i])) {
						mapstatus.put(data[i], 1);
					} else {
						mapstatus.put(data[i], mapstatus.get(data[i]) + 1);
					}
				}
			return mapstatus;
		}
	}

	/**
	 * 解析position
	 * 
	 * @param data
	 *            is Vehicle.getPosition
	 * @return {s,road,name,province,city}
	 */
	private String[] PositionSplit(String data) {
		// 标准格式是三段类型由两个分号分割，但是要以防是脏数据导致的数组越界
		String[] sourceStrArray = data.split(";");
		if (sourceStrArray.length == 3) {
			String s = sourceStrArray[0];
			String road = sourceStrArray[1];
			String name = sourceStrArray[2];
			// 直辖市 北京市 上海市 天津市 重庆市; 省; 可能之后有台湾香港澳门再做改动;
			if (s.contains("北京市") || s.contains("上海市") || s.contains("天津市")
					|| s.contains("重庆市")) {
				String[] StrArray = s.split("市");
				String province = StrArray[0];
				String city = StrArray[1];
				String[] s2 = { s, road, name, province, city };
				return s2;
			} else if (s.contains("广西")) {
				String province = "广西";
				String city = s.substring(7);
				String[] s2 = { s, road, name, province, city };
				return s2;
			} else if (s.contains("宁夏")) {
				String province = "宁夏";
				String city = s.substring(7);
				String[] s2 = { s, road, name, province, city };
				return s2;
			} else if (s.contains("内蒙古")) {
				String province = "内蒙古";
				String city = s.substring(9);
				String[] s2 = { s, road, name, province, city };
				return s2;
			} else if (s.contains("新疆")) {
				String province = "新疆";
				String city = s.substring(9);
				String[] s2 = { s, road, name, province, city };
				return s2;
			} else if (s.contains("西藏")) {
				String province = "西藏";
				String city = s.substring(7);
				String[] s2 = { s, road, name, province, city };
				return s2;
			} else {
				String[] StrArray = s.split("省");
				String province = StrArray[0];
				String city = StrArray[1];
				String[] s2 = { s, road, name, province, city };
				return s2;
			}
		}
		return null;
	}

	@Override
	public List<VehicleGps> list(String timeStart, String timeEnd) {
		VehicleGpsExample example = new VehicleGpsExample();
		if (!StringUtils.isEmpty(timeStart) && !StringUtils.isEmpty(timeEnd)) {
			Criteria criteria = example.createCriteria();
			criteria.andGpstimeBetween(DateUtils.parse2(timeStart),
					DateUtils.parse2(timeEnd));
			return vehicleGpsMapper.selectByExample(example);
		}
		return null;
	}

//	public List<Vehicle> list_will_del(String businessType, String vehicleNo,
//			String status) {
//		VehicleExample example2 = new VehicleExample();
//		
//		com.mz3co.fleet.dataaccess.model.VehicleExample.Criteria criteria = example2.createCriteria();
//		
//		
//		VehicleExample example = new VehicleExample();
//		com.mz3co.fleet.dataaccess.model.VehicleExample.Criteria c1 = example
//				.createCriteria();
//		com.mz3co.fleet.dataaccess.model.VehicleExample.Criteria c2 = example
//				.createCriteria();
//		com.mz3co.fleet.dataaccess.model.VehicleExample.Criteria c3 = example
//				.createCriteria();
//		com.mz3co.fleet.dataaccess.model.VehicleExample.Criteria c4 = example
//				.createCriteria();
//		com.mz3co.fleet.dataaccess.model.VehicleExample.Criteria c5 = example
//				.createCriteria();
//
//		c1.andPositionIsNotNull();
//		c1.andDelStatusEqualTo((short) 0);
//
//		c2.andPositionIsNotNull();
//		c2.andDelStatusEqualTo((short) 0);
//
//		c3.andPositionIsNotNull();
//		c3.andDelStatusEqualTo((short) 0);
//
//		c4.andPositionIsNotNull();
//		c4.andDelStatusEqualTo((short) 0);
//
//		c5.andPositionIsNotNull();
//		c5.andDelStatusEqualTo((short) 0);
//		
//		if (!StringUtils.isEmpty(vehicleNo)) {
//			criteria.andVehicleNoLike("%" + vehicleNo + "%");
////			c1.andVehicleNoLike("%" + vehicleNo + "%");
////			c2.andVehicleNoLike("%" + vehicleNo + "%");
////			c3.andVehicleNoLike("%" + vehicleNo + "%");
////			c4.andVehicleNoLike("%" + vehicleNo + "%");
////			c5.andVehicleNoLike("%" + vehicleNo + "%");
//		}
//		if (!StringUtils.isEmpty(status)) {
//			criteria.andStatusEqualTo(status);
////			c1.andStatusEqualTo(status);
////			c2.andStatusEqualTo(status);
////			c3.andStatusEqualTo(status);
////			c4.andStatusEqualTo(status);
////			c5.andStatusEqualTo(status);
//		}
//
//		if (!StringUtils.isEmpty(businessType)) {
//			if (businessType.contains("container")) {
////				criteria.andIsjkEqualTo("是");
//				
//				c1.andIsjkEqualTo("是");
//				example2.or(c1);
//
//			}
//			if (businessType.contains("van")) {
//				c1.andIsxcEqualTo("是");
//				example2.or(c2);
//
//			}
//			if (businessType.contains("bulkvehicle")) {
//				c1.andIsshEqualTo("是");
//				example2.or(c3);
//
//			}
//			if (businessType.contains("frozenvehicle")) {
//				c1.andIslcEqualTo("是");
//				example2.or(c4);
//
//			}
//			if (businessType.contains("danvehicle")) {
//				c1.andIswhpEqualTo("是");
//				example2.or(c5);
//
//			}
//		} 
//		else {
//			example2 = example;
//		}
//
//		List<Vehicle> list = vehicleMapper.selectByExample(example2);
//		return list;
//	}
	
	@Override
	public List<Vehicle> list(String businessType, String vehicleNo,
			String status) {


		
		String sql = "select  VEHICLE_NO,own_Company,driver,STATUS,to_char(GPS_TIME,'yyyy-MM-dd HH:mm:ss') gpsTime,to_char(STATUS_EDITTIME,'yyyy-MM-dd HH:mm:ss') statusTime,LNG,LAT from vehicle where DEL_STATUS = 0 and POSITION is not null  ";
		
		if (!StringUtils.isEmpty(vehicleNo)) {
			sql +=  "and VEHICLE_NO like '%"+vehicleNo +"%'";
		}
		
		if (!StringUtils.isEmpty(status)) {
			
			sql +=  "and status = '"+status +"'"; 
		
		}
		
		String vehicleTtype =" and ( ";
		if (!StringUtils.isEmpty(businessType)) {
			
			if (businessType.contains("container")) {
//				criteria.andIsjkEqualTo("是");
				
				vehicleTtype += "or ISJK ='是'";
				
				

			}
			if (businessType.contains("van")) {
				
				vehicleTtype += "or ISXC ='是'";
		

			}
			if (businessType.contains("bulkvehicle")) {
				
				vehicleTtype += "or ISSH ='是'"; 
				
			}
			if (businessType.contains("frozenvehicle")) {
				vehicleTtype += "or ISLC ='是'"; 
				

			}
			if (businessType.contains("danvehicle")) {
				vehicleTtype += "or ISWHP ='是'"; 
			}
		} 
		if(" and ( ".equals(vehicleTtype))
			sql += " order by VEHICLE_NO asc"; 
		
		else  //sql中的 (中的第一个 or条件
			sql += vehicleTtype.replace(" and ( or", " and (")+ ") order by VEHICLE_NO asc";
		

		Connection conn = null;;
		Statement stmt = null;;
		ResultSet rs = null;
		
		List<Vehicle> list = new ArrayList<Vehicle>();
		
		try {
			conn = dataSource.getConnection();
			
			 stmt = conn.createStatement();
			
			  rs = stmt.executeQuery(sql);
			  
			  while(rs.next()){
				  
				  HttpVehicle hv = new HttpVehicle();
				  hv.setVehicleNo(rs.getString("VEHICLE_NO"));
				  hv.setOwnCompany(rs.getString("own_Company"));
				  hv.setDriver(rs.getString("driver"));
				  hv.setStatus(rs.getString("status"));
				  hv.setStrGPSTime(rs.getString("gpsTime"));
				  hv.setStrStatusEditTime(rs.getString("statusTime"));
				  hv.setLat(rs.getBigDecimal("lat"));

				  hv.setLng(rs.getBigDecimal("lng"));
				  list.add(hv);
				  
			  }
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			
				try {
					if(rs != null)
						rs.close();
					
					if(stmt != null)
						stmt.close();
					
					if(conn != null)
						conn.close();
					
					
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
		}
		
	
		
		
		return list;
	}

}
