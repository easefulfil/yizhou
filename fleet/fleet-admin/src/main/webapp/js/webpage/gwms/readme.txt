

派车单字段\
transportInvId
tmsInvSid	TMS派车单号
dlvCorpSid	运输单位标识
dlvCorpName	运输单位名称
vehicleMark	车牌号
vehicleType	车型
driverName	送货司机
mobileNo	联系电话
createDate	创建日期
deliverDate	发货日期
calArriveDate	预计送达日期
tonnage	吨位数
remark1	备用字段
remark2	备用字段
remark3	备用字段

confirmType	确认类型
confirmDate
invPhotoData	回单图片Url
invPhotoDataDate


派车单明细

	transportInvItemId
	tansportInvId	派出单ID
	transportTaskDetailId	任务单明细ID
	taskInvSid	任务单号	string
	fromCorpSid	发货单位标识	string
	fromCorpName	发货单位名称	string
	toCorpSid	收货单位标识	string
	toCorpName	收货单位名称	string
	fromStorSid	库区标识	string
	fromStorName	库区名称	string
	fromBuildingSid	楼幢标识	string
	fromBuildingName	楼幢名称	string
	materialCode	物料编码	string
	materialName	物料名称	string
	materialBatch	生产批次	string
	supplierSid	供应商标识	string
	quantity	数量	double
	quantityUnit	数量计量单位	string
	quantity2	辅助数量	double
	quantityUnit2	辅助数量单位	string
	remark11	备用字段	string
	remark12	备用字段	string

	confirmType	确认类型	string	运单确认
	confirmDate	确认时间	Date	确认时间

任务单字段：
taskInvSid	运输任务单号
isCancel	是否取消
fromCorpSid	发货单位标识
fromCorpName	发货单位名称
toCorpSid	收货单位标识
toCorpName	收货单位名称
remark1	备用字段
remark2	备用字段
remark3	备用字段



任务单明细字段
MateralDtl	物料明细
fromStorSid	库区标识
fromStorName	库区名称
fromBuildingSid	楼幢标识
fromBuildingName	楼幢名称
dlvCorpSid	运输单位标识
dlvCorpName	运输单位名称
createDate	创建日期
materialCode	物料编码
materialName	物料名称
materialBatch	物料批次
supplierSid	物料供应商标识
deliverDate	发货日期
quantity	数量
quantityUnit	数量单位
quantity2	辅助数量
quantityUnit2	辅助数量单位
remark11	备用字段
remark12	备用字段
remark13	备用字段