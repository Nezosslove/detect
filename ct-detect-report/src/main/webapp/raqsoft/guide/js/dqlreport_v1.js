//srcDs:{fields:[{name:'f1',type:1}...],resource:{rqAnalyse:null,type:1父rqAnalyse/2dataSource及ql/3dfxFile及dfxParams/4dfxScript及dfxParams/5inputFiles|currTable|tableNames/6（dql查询方式，无dataId，dataSource）,dataId:'数据来源ID，后台根据这个ID提供数据',dataSource:'',ql:'',dqlConf:'',dfxFile:'',dfxParams:'',dfxScript:'',inputFiles:'',currTable:'',tableNames:''}}
//items:[{id:1,type:1原始字段/2计算字段/3聚合字段/4条件/5切片条件/6复杂条件,dataType:'',datas:[示例数据，用于切片],parentId:0表示根,name:'',edit:'editStyleName',content:1原始字段/2计算字段表达式/3{field:原始或计算字段,aggr:sum/count/countd...}/4{whereConf}/5{field:原始或计算字段,disp:'中国、美国',code:'1,2'}/6复杂条件表达式}...]
//confs:[{_hasAggr:'0/1',_status:'为空表示正确，不为空是失效的具体信息',type:1自定义分析报表/2模板报表,name:'报表名称',dialog:{open:0/1,top:100,left:100,width:500,height:400},reportId:'',structType:1:单条记录，全是统计字段/2:明细报表/3:分组及交叉报表,template:'',autoCalc:0/1,isRowData:1,
//	lefts:[{name:'',macroName:'',srcItems:[itemId0,itemId1],exp:'itemId0/itemId1',aggrExp:'sum(itemId0)/sum(itemId1)',use:1,order:0无序/1升序/2降序,groups:[lefts,tops里的分组，空分组表示整体聚合]/null表示随分组自动聚合,analyse:{analyseName:'占比/排名/比上期/比同期',field:'被分析的测度字段',scopeGroups:[空则表示针对全部]},format:'',dataType:'',_parentType:'top/left/field',_fieldType:'group/detail/aggr/analyse',_status:'为空表示正确，不为空是失效的具体信息'}]
//	,tops:[],fields:[],wheres:[{item:itemId}]}...] 调序、排序、改名
//editStyles:[{name:'ed1',type:1inputbox/2passwordbox/3checkbox/4calendar/5radio/6whereedit/7select/8tree,content:{}}]
//var rqAnalyse = {srcDs:null,items:[],confs:[],editStyles:[],maxId:0,currRpx:"",currAggr:''};
var dialogCount = 1;
var oldConfig = "";


/*

rqAnalyse = {
	currRpx:''
	,dataSets:[
		{
			name:'',
			,type:1父rqAnalyse/2（dataSource及ql）/3（dfxFile及dfxParams）/4（dfxScript及dfxParams）/5（inputFiles|currTable|tableNames）/6（dql类型dataSource、tableName）
			,parent:null
			,fields:[// type!=6时，可用的字段列表
				{
					name:''
					,dataType:2
					,edit:''
				}
			]
			,dataSource:''
			,ql:''
			,dfxFile:''
			,dfxScript:''
			,dfxParams:''
			,inputFiles:''
			,currTable:''
			,tableNames:''
			,tableName:''
			,dqlConf:{}
			,dataId:''//缓存的数据ID
		}
	],rpxs:[
		{
			name:'报表名称'
			,dataSet:''
			//,dataSetLevel:'none/calc/where/group/having/order'
			,_hasAggr:'0/1'
			,_status:'为空表示正确，不为空是失效的具体信息'
			,type:1自定义分析报表/2模板报表
			,dialog:{
				open:0/1
				,top:100
				,left:100
				,width:500
				,height:400
			}
			,reportId:''
			,structType:1:单条记录，全是统计字段/2:明细报表/3:分组及交叉报表
			,template:''
			,autoCalc:0/1
			,isRowData:0/1
			,lefts:[
				name:''
				,src:'字段信息'
				,dataType:''//原始字段数据类型
				,srcName:''//原始字段名称
				,srcEdit:''//编辑风格
				,aggr:''
				,use:1
				,order:0无序/1升序/2降序
				,groups:[lefts,tops里的分组，空分组表示整体聚合]/null表示随分组自动聚合
				,analyse:{//指标字段
					analyseName:'占比/排名/比上期/比同期'
					,field:'被分析的测度字段'
					,scopeGroups:[空则表示针对全部]
				}
				,where:{conf:[],exp:"",disp:""}
				,having:{conf:[],exp:"",disp:""}
				,format:''
				,_finalType:''//加上聚合后的最终数据类型
  				,_parentType:'top/left/field'
				,_fieldType:'group/detail/aggr/analyse'
				,_status:'为空表示正确，不为空是失效的具体信息'
			]
			,tops:[]
			,fields:[]
			,where:{conf:[],exp:"F1=3 AND F2=@{param1}",disp:""}
			,calcs:[]
		}
	]
}

*/

var rqAnalyse = {
	currRpx:'报表名称'
	,dataSets:[
		{
			name:'dqlTable'
			,type:6//2（dataSource及ql）/3（dfxFile及dfxParams）/4（dfxScript及dfxParams）/5（inputFiles|currTable|tableNames）/6（dql类型dataSource、tableName）
			,dataSource:'DataLogic'
			,parent:null
			,fields:[]
			,ql:''
			,dfxFile:''
			,dfxScript:''
			,dfxParams:''
			,inputFiles:''
			,currTable:''
			,tableNames:''
			,tableName:'雇员'
			,dqlConf:{}
			,dataId:''//缓存的数据ID
		}
		,{
			name:'订单明细'
			,type:6//2（dataSource及ql）/3（dfxFile及dfxParams）/4（dfxScript及dfxParams）/5（inputFiles|currTable|tableNames）/6（dql类型dataSource、tableName）
			,dataSource:'DataLogic'
			,parent:null
			,fields:[]
			,ql:''
			,dfxFile:''
			,dfxScript:''
			,dfxParams:''
			,inputFiles:''
			,currTable:''
			,tableNames:''
			,tableName:'订单明细'
			,dqlConf:{}
			,dataId:''//缓存的数据ID
		}
		,{
			name:'订单'
			,type:6//2（dataSource及ql）/3（dfxFile及dfxParams）/4（dfxScript及dfxParams）/5（inputFiles|currTable|tableNames）/6（dql类型dataSource、tableName）
			,dataSource:'DataLogic'
			,parent:null
			,fields:[]
			,ql:''
			,dfxFile:''
			,dfxScript:''
			,dfxParams:''
			,inputFiles:''
			,currTable:''
			,tableNames:''
			,tableName:'订单'
			,dqlConf:{}
			,dataId:''//缓存的数据ID
		}

	],rpxs:[
		{
			name:'报表名称'
			,dataSet:'dqlTable'
			//,dataSetLevel:'none/calc/where/group/having/order'
			,_hasAggr:0//'0/1'
			,_status:''//'为空表示正确，不为空是失效的具体信息'
			,type:1//1自定义分析报表/2模板报表
			,dialog:{
				open:1//0/1
				,top:100
				,left:100
				,width:500
				,height:400
			}
			,reportId:new Date().getTime()
			,structType:1//:单条记录，全是统计字段/2:明细报表/3:分组及交叉报表
			,template:''
			,autoCalc:1//0/1
			,isRowData:1//0/1
			,lefts:[
				/*
				name:''
				,src:'字段信息'
				,dataType:''//原始字段数据类型
				,srcName:''//原始字段名称
				,srcEdit:''//编辑风格
				,aggr:''
				,use:1
				,order:0无序/1升序/2降序
				,groups:[lefts,tops里的分组，空分组表示整体聚合]/null表示随分组自动聚合
				,analyse:{//指标字段
					analyseName:'占比/排名/比上期/比同期'
					,field:'被分析的测度字段'
					,scopeGroups:[空则表示针对全部]
				}
				,where:{conf:[],exp:"",disp:""}
				,having:{conf:[],exp:"",disp:""}
				,format:''
				,_finalType:''
  				,_parentType:'top/left/field'
				,_fieldType:'group/detail/aggr/analyse'
				,_status:'为空表示正确，不为空是失效的具体信息'
				*/
			]
			,tops:[]
			,fields:[]
			,where:{conf:[],exp:"",disp:""}
			,calcs:[]
		}	
	]};
/*
function refreshData() {
	var topRpxData = aly.getTopRpxData();
	var topResource = topRpxData.srcDs.resource;
	var filter = "";
	for (var i=0; i<topRpxData.items.length; i++) {
		if (topRpxData.items[i].type == 4) {
			var wItem = topRpxData.items[i];
			filter = whereUtils.getExp(wItem.content,"",3,2);
			break;
		}
	}
	if (topResource.currTable != '') guideConf.currTable = topResource.currTable;

	queryData(1,topResource.dataId,topResource.type,topResource.dataSource,topResource.ql,topResource.dfxFile,topResource.dfxScript,topResource.dfxParams,topResource.inputFiles, function(data){
		//if (filter != '' || guideConf.currTable != '') changeFilter(filter,function(){});
		refreshStatus(function(){},function(){
			//aly.refresh();
			for (var i=0; i<rqAnalyse.rpxs.length; i++) {
				if (!rqAnalyse.rpxs[i].dialog){
					rqAnalyse.rpxs[i].dialog = {open:1,top:100,left:100+100*i,width:500,height:300};
				}
				if (!rqAnalyse.rpxs[i].autoCalc) rqAnalyse.rpxs[i].autoCalc = 1;
				if (rqAnalyse.rpxs[i].dialog.open == 1) aly.refreshReport(rqAnalyse.rpxs[i].name, false, false);
			}
		});
	},filter,guideConf.currTable);
}

function queryData(reQuery,dataId,type,dataSource,ql,dfxFile,dfxScript,dfxParams,inputFiles,callback,filter,currTable) {
	$.ajax({
		type: 'POST',
		async : false,
		url: contextPath + "/DLServletAjax?d="+new Date().getTime(),
		data: {action:2,oper:'query',reQuery:reQuery,dataId:dataId,type:type,dataSource:dataSource,ql:ql,dfxFile:dfxFile,dfxScript:dfxScript,dfxParams:dfxParams,inputFiles:inputFiles,cursorSize:guideConf.cursorSize,filter:filter,currTable:currTable},
		success: function(data){
			if (data.indexOf('error:')==0) {
				alert(data.substring(6));
				return;
			}
			callback(data);
		}
	});
}
*/
var aly = {
	cache : {
		reports : []
	}
	,toString : function(rqa) {
		if (!rqa) rqa = rqAnalyse;
		return JSON.stringify(rqa).replaceAll('"','<d_q>');
	}
	//,rpxBak : null
	,before : function(obj) {
		aly.rpxBak = rqAnalyse;
		rqAnalyse = obj;
	}
	,after : function() {
		rqAnalyse = aly.rpxBak;
	}
	/*
	,load : function(str) {
		if (str) {
			rqAnalyse = JSON.parse(str.replaceAll('<d_q>','"'));
			for (var i=0; i<rqAnalyse.rpxs.length; i++) {
				if (rqAnalyse.rpxs[i].dialog.open == 1) aly.refreshReport(rqAnalyse.rpxs[i].name, false, false);
			}
		} else rqAnalyse = {srcDs:null,items:[],confs:[],editStyles:[],maxId:0};
		aly.refresh();
	}
	,init : function(dataId,str) {
		var src = JSON.parse(str.replaceAll('<d_q>','"'));
		rqAnalyse.srcDs = {fields:[],resource:{rqAnalyse:src,type:1,id:dataId}};
		aly.generateReportConf();
		aly.refresh();
	}
	var guideConf = {};
	var lmdStr = "({tables:[{name:'客户',dispName:'客户',type:0,desc:'',fields:[{name:'客户',type:2,desc:'',dispName:'客户',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'客户'},{name:'名称',type:2,desc:'',dispName:'名称',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'联系人姓名',type:2,desc:'',dispName:'联系人姓名',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'联系人职务',type:2,desc:'',dispName:'联系人职务',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'市',type:1,desc:'',dispName:'市',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'市',destTable:'市',destLevels:[{name:'省',dest:'省.省'},{name:'大区',dest:'大区.大区'}]}],fks:[{name:'fk_城市',hide:0,destTable:'市',desc:'',dispName:'fk_城市',aliases:'',aggrs:[],format:'',fields:['市']}]},{name:'VIP客户',dispName:'VIP客户',type:0,desc:'',fields:[{name:'VIP客户',type:2,desc:'',dispName:'VIP客户',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'客户'},{name:'VIP级别',type:2,desc:'',dispName:'VIP级别',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'VIP折扣率',type:1,desc:'',dispName:'VIP折扣率',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'VIP起始时间',type:5,desc:'',dispName:'VIP起始时间',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'VIP结束时间',type:5,desc:'',dispName:'VIP结束时间',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[]},{name:'雇员',dispName:'雇员',type:0,desc:'',fields:[{name:'雇员',type:1,desc:'',dispName:'雇员',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'雇员'},{name:'姓名',type:2,desc:'',dispName:'姓名',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'职务',type:2,desc:'',dispName:'职务',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'出生日期',type:3,desc:'',dispName:'出生日期',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'日期',destLevels:[{name:'年月',dest:'年月.年月'},{name:'年',dest:'年.年'}]},{name:'雇佣日期',type:3,desc:'',dispName:'雇佣日期',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'日期',destLevels:[{name:'年月',dest:'年月.年月'},{name:'年',dest:'年.年'}]},{name:'市',type:1,desc:'',dispName:'市',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'市',destTable:'市',destLevels:[{name:'省',dest:'省.省'},{name:'大区',dest:'大区.大区'}]},{name:'上级',type:1,desc:'',dispName:'上级',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'雇员',destTable:'雇员'}],fks:[{name:'fk2',hide:0,destTable:'雇员',desc:'',dispName:'fk2',aliases:'',aggrs:[],format:'',fields:['上级']},{name:'fk3',hide:1,destTable:'日期',desc:'',dispName:'fk3',aliases:'',aggrs:[],format:'',fields:['雇佣日期']},{name:'fk4',hide:1,destTable:'日期',desc:'',dispName:'fk4',aliases:'',aggrs:[],format:'',fields:['出生日期']},{name:'fk_城市',hide:0,destTable:'市',desc:'',dispName:'fk_城市',aliases:'',aggrs:[],format:'',fields:['市']}]},{name:'客户经理',dispName:'客户经理',type:0,desc:'',fields:[{name:'客户经理',type:1,desc:'',dispName:'客户经理',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:''},{name:'责任大区',type:1,desc:'',dispName:'责任大区',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'大区',destTable:'大区'}],fks:[{name:'fk_地区',hide:0,destTable:'大区',desc:'',dispName:'fk_地区',aliases:'',aggrs:[],format:'',fields:['责任大区']}]},{name:'供应商',dispName:'供应商',type:0,desc:'',fields:[{name:'供应商',type:1,desc:'',dispName:'供应商',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'供应商'},{name:'名称',type:2,desc:'',dispName:'名称',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'联系人姓名',type:2,desc:'',dispName:'联系人姓名',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'联系人职务',type:2,desc:'',dispName:'联系人职务',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'市',type:2,desc:'',dispName:'市',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'市',destTable:'市',destLevels:[{name:'省',dest:'省.省'},{name:'大区',dest:'大区.大区'}]}],fks:[{name:'fk_城市',hide:0,destTable:'市',desc:'',dispName:'fk_城市',aliases:'',aggrs:[],format:'',fields:['市']}]},{name:'产品',dispName:'产品',type:0,desc:'',fields:[{name:'产品',type:1,desc:'',dispName:'产品',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'产品'},{name:'名称',type:2,desc:'',dispName:'名称',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'供应商',type:1,desc:'',dispName:'供应商',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'供应商',destTable:'供应商'},{name:'产品类别',type:1,desc:'',dispName:'产品类别',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'产品类别',destTable:'产品类别'},{name:'单价',type:1,desc:'',dispName:'单价',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'库存量',type:1,desc:'',dispName:'库存量',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[{name:'fk1',hide:0,destTable:'供应商',desc:'',dispName:'fk1',aliases:'',aggrs:[],format:'',fields:['供应商']},{name:'fk2',hide:0,destTable:'产品类别',desc:'',dispName:'fk2',aliases:'',aggrs:[],format:'',fields:['产品类别']}]},{name:'产品类别',dispName:'产品类别',type:0,desc:'',fields:[{name:'产品类别',type:1,desc:'',dispName:'产品类别',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'产品类别'},{name:'名称',type:2,desc:'',dispName:'名称',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'说明',type:2,desc:'',dispName:'说明',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[]},{name:'订单明细',dispName:'订单明细',type:0,desc:'',fields:[{name:'编号',type:1,desc:'',dispName:'编号',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'订单',destTable:'订单'},{name:'产品',type:1,desc:'',dispName:'产品',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'产品',destTable:'产品'},{name:'数量',type:1,desc:'',dispName:'数量',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'折扣',type:1,desc:'',dispName:'折扣',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'金额',type:1,desc:'',dispName:'金额',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[{name:'fk1',hide:0,destTable:'订单',desc:'',dispName:'fk1',aliases:'',aggrs:[],format:'',fields:['编号']},{name:'fk2',hide:0,destTable:'产品',desc:'',dispName:'fk2',aliases:'',aggrs:[],format:'',fields:['产品']}]},{name:'订单',dispName:'订单',type:0,desc:'',fields:[{name:'编号',type:1,desc:'',dispName:'编号',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'订单'},{name:'客户',type:2,desc:'',dispName:'客户',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'客户',destTable:'客户'},{name:'雇员',type:1,desc:'',dispName:'雇员',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'签单日期',type:3,desc:'',dispName:'签单日期',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'日期',destLevels:[{name:'年月',dest:'年月.年月'},{name:'年',dest:'年.年'}]},{name:'发货日期',type:3,desc:'',dispName:'发货日期',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'日期',destLevels:[{name:'年月',dest:'年月.年月'},{name:'年',dest:'年.年'}]}],fks:[{name:'fk3',hide:1,destTable:'日期',desc:'',dispName:'fk3',aliases:'',aggrs:[],format:'',fields:['签单日期']},{name:'fk4',hide:1,destTable:'日期',desc:'',dispName:'fk4',aliases:'',aggrs:[],format:'',fields:['发货日期']},{name:'fk1',hide:0,destTable:'客户',desc:'',dispName:'fk1',aliases:'',aggrs:[],format:'',fields:['客户']}]},{name:'入库单',dispName:'入库单',type:0,desc:'',fields:[{name:'编号',type:1,desc:'',dispName:'编号',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:''},{name:'入库日期',type:3,desc:'',dispName:'入库日期',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'日期',destLevels:[{name:'年月',dest:'年月.年月'},{name:'年',dest:'年.年'}]},{name:'产品',type:1,desc:'',dispName:'产品',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'产品',destTable:'产品'},{name:'入库数量',type:1,desc:'',dispName:'入库数量',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'经办人',type:1,desc:'',dispName:'经办人',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'雇员',destTable:'雇员'},{name:'入库金额',type:1,desc:'',dispName:'入库金额',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[{name:'fk1',hide:1,destTable:'日期',desc:'',dispName:'fk1',aliases:'',aggrs:[],format:'',fields:['入库日期']},{name:'fk2',hide:0,destTable:'产品',desc:'',dispName:'fk2',aliases:'',aggrs:[],format:'',fields:['产品']},{name:'fk3',hide:0,destTable:'雇员',desc:'',dispName:'fk3',aliases:'',aggrs:[],format:'',fields:['经办人']}]},{name:'回款单',dispName:'回款单',type:0,desc:'',fields:[{name:'编号',type:1,desc:'',dispName:'编号',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:''},{name:'回款日期',type:3,desc:'',dispName:'回款日期',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'日期',destLevels:[{name:'年月',dest:'年月.年月'},{name:'年',dest:'年.年'}]},{name:'客户',type:2,desc:'',dispName:'客户',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'客户',destTable:'客户'},{name:'金额',type:1,desc:'',dispName:'金额',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'销售',type:1,desc:'',dispName:'销售',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'客户VIP结束年月',desc:'',dispName:'客户VIP结束年月',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[{name:'fk1',hide:0,destTable:'客户',desc:'',dispName:'fk1',aliases:'',aggrs:[],format:'',fields:['客户']},{name:'fk3',hide:1,destTable:'日期',desc:'',dispName:'fk3',aliases:'',aggrs:[],format:'',fields:['回款日期']}]},{name:'支付单',dispName:'支付单',type:0,desc:'',fields:[{name:'编号',type:1,desc:'',dispName:'编号',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:''},{name:'支付日期',type:3,desc:'',dispName:'支付日期',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'日期',destLevels:[{name:'年月',dest:'年月.年月'},{name:'年',dest:'年.年'}]},{name:'支付金额',type:1,desc:'',dispName:'支付金额',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'供应商',type:1,desc:'',dispName:'供应商',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'供应商',destTable:'供应商'},{name:'经办人',type:1,desc:'',dispName:'经办人',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'雇员',destTable:'雇员'},{name:'审核人',type:1,desc:'',dispName:'审核人',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'雇员',destTable:'雇员'},{name:'手续费',type:1,desc:'',dispName:'手续费',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[{name:'fk1',hide:1,destTable:'日期',desc:'',dispName:'fk1',aliases:'',aggrs:[],format:'',fields:['支付日期']},{name:'fk2',hide:0,destTable:'供应商',desc:'',dispName:'fk2',aliases:'',aggrs:[],format:'',fields:['供应商']},{name:'fk3',hide:0,destTable:'雇员',desc:'',dispName:'fk3',aliases:'',aggrs:[],format:'',fields:['审核人']},{name:'fk4',hide:0,destTable:'雇员',desc:'',dispName:'fk4',aliases:'',aggrs:[],format:'',fields:['经办人']}]},{name:'支付月汇总',dispName:'支付月汇总',type:0,desc:'',hide:1,fields:[{name:'年月',type:1,desc:'',dispName:'年月',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'年月',destLevels:[{name:'年',dest:'年.年'}]},{name:'支付总额',type:1,desc:'',dispName:'支付总额',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[]},{name:'支付供应商汇总',dispName:'支付供应商汇总',type:0,desc:'',hide:1,fields:[{name:'供应商',type:1,desc:'',dispName:'供应商',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'供应商'},{name:'支付总额',type:1,desc:'',dispName:'支付总额',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[]},{name:'支付供应商月汇总',dispName:'支付供应商月汇总',type:0,desc:'',hide:1,fields:[{name:'年月',type:1,desc:'',dispName:'年月',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'年月',destTable:'支付月汇总',destLevels:[{name:'年',dest:'年.年'}]},{name:'供应商',type:1,desc:'',dispName:'供应商',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'供应商',destTable:'供应商'},{name:'支付总额',type:1,desc:'',dispName:'支付总额',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[{name:'fk1',hide:0,destTable:'支付月汇总',desc:'',dispName:'fk1',aliases:'',aggrs:[],format:'',fields:['年月']},{name:'fk2',hide:0,destTable:'供应商',desc:'',dispName:'fk2',aliases:'',aggrs:[],format:'',fields:['供应商']}]},{name:'入库单汇总',dispName:'入库单汇总',type:0,desc:'',hide:1,fields:[{name:'年月',type:1,desc:'',dispName:'年月',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'年月',destTable:'支付月汇总',destLevels:[{name:'年',dest:'年.年'}]},{name:'供应商',type:1,desc:'',dispName:'供应商',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:''},{name:'类别',type:1,desc:'',dispName:'类别',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:''},{name:'产品',type:1,desc:'',dispName:'产品',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:''},{name:'总数量',type:1,desc:'',dispName:'总数量',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'总金额',type:1,desc:'',dispName:'总金额',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[{name:'fk1',hide:0,destTable:'支付月汇总',desc:'',dispName:'fk1',aliases:'',aggrs:[],format:'',fields:['年月']},{name:'fk2',hide:0,destTable:'供应商',desc:'',dispName:'fk2',aliases:'',aggrs:[],format:'',fields:['供应商']},{name:'fk4',hide:0,destTable:'产品',desc:'',dispName:'fk4',aliases:'',aggrs:[],format:'',fields:['产品']}]},{name:'日期',dispName:'日期',type:2,desc:'',fields:[{name:'日期',type:3,desc:'',dispName:'日期',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'日期',destLevels:[{name:'年月',dest:'年月.年月'},{name:'年',dest:'年.年'}]}],fks:[]},{name:'年月',dispName:'年月',type:2,desc:'',fields:[{name:'年月',type:1,desc:'',dispName:'年月',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'年月',destLevels:[{name:'年',dest:'年.年'}]}],fks:[]},{name:'年',dispName:'年',type:2,desc:'',fields:[{name:'年',type:1,desc:'',dispName:'年',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'年'}],fks:[]},{name:'大区',dispName:'大区',type:0,desc:'',fields:[{name:'大区',type:1,desc:'',dispName:'大区',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'大区'},{name:'名称',type:2,desc:'',dispName:'名称',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[]},{name:'省',dispName:'省',type:0,desc:'',fields:[{name:'省',type:1,desc:'',dispName:'省',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'省',destLevels:[{name:'大区',dest:'大区.大区'}]},{name:'名称',type:2,desc:'',dispName:'名称',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[]},{name:'市',dispName:'市',type:0,desc:'',fields:[{name:'市',type:1,desc:'',dispName:'市',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'市',destLevels:[{name:'省',dest:'省.省'},{name:'大区',dest:'大区.大区'}]},{name:'名称',type:2,desc:'',dispName:'名称',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'人口',type:1,desc:'',dispName:'人口',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[]},{name:'订单总表',dispName:'订单总表',type:3,desc:'',fields:[{name:'订单编号',type:1,desc:'',dispName:'订单编号',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:''}],fks:[]},{name:'员工',dispName:'员工',type:0,desc:'',fields:[{name:'编号',type:1,desc:'',dispName:'编号',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'员工'},{name:'姓名',type:2,desc:'',dispName:'姓名',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'部门',type:1,desc:'',dispName:'部门',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'部门',destTable:'部门'},{name:'国籍',type:2,desc:'',dispName:'国籍',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''}],fks:[{name:'fk1',hide:0,destTable:'部门',desc:'',dispName:'fk1',aliases:'',aggrs:[],format:'',fields:['部门']}]},{name:'部门',dispName:'部门',type:0,desc:'',fields:[{name:'编号',type:1,desc:'',dispName:'编号',aliases:'',aggrs:[],edit:'',format:'',pk:1,dim:'部门'},{name:'名称',type:2,desc:'',dispName:'名称',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:''},{name:'经理',type:1,desc:'',dispName:'经理',aliases:'',aggrs:[],edit:'',format:'',pk:0,dim:'员工',destTable:'员工'}],fks:[{name:'fk1',hide:0,destTable:'员工',desc:'',dispName:'fk1',aliases:'',aggrs:[],format:'',fields:['经理']}]}],dims:[{name:'客户',dispName:'客户',sql:'SELECT t1.客户 AS 客户, t1.名称 AS 名称 FROM 客户 t1 ORDER BY t1.客户 ASC',code:'客户',table:'客户',field:'客户'},{name:'雇员',dispName:'雇员',sql:'SELECT t1.雇员 AS 雇员, t1.姓名 AS 姓名 FROM 雇员 t1 ORDER BY t1.雇员 ASC',code:'雇员',table:'雇员',field:'雇员'},{name:'客户经理',dispName:'客户经理',sql:'SELECT t1.客户经理 AS 客户经理, t1.姓名 AS 姓名 FROM 客户经理 t1 ORDER BY t1.客户经理 ASC',code:'客户经理',table:'客户经理',field:'客户经理'},{name:'供应商',dispName:'供应商',sql:'SELECT t1.供应商 AS 供应商, t1.名称 AS 名称 FROM 供应商 t1 ORDER BY t1.供应商 ASC',code:'供应商',table:'供应商',field:'供应商'},{name:'产品',dispName:'产品',sql:'SELECT t1.产品 AS 产品, t1.名称 AS 名称 FROM 产品 t1 ORDER BY t1.产品 ASC',code:'产品',table:'产品',field:'产品'},{name:'产品类别',dispName:'产品类别',sql:'SELECT t1.产品类别 AS 产品类别, t1.名称 AS 名称 FROM 产品类别 t1 ORDER BY t1.产品类别 ASC',code:'产品类别',table:'产品类别',field:'产品类别'},{name:'订单',dispName:'订单',table:'订单',field:'编号'},{name:'入库单',dispName:'入库单',table:'入库单',field:'编号'},{name:'回款单',dispName:'回款单',table:'回款单',field:'编号'},{name:'支付单',dispName:'支付单',table:'支付单',field:'编号'},{name:'日期',dt:5,exp:'date(\\'?1-?2-?3\\')',dispName:'日期',table:'日期',field:'日期',destLevels:[{name:'年月',dest:'年月.年月',formula:'year(?)*100+month(?)'},{name:'年',dest:'年.年',formula:'year(?)'}]},{name:'年月',dt:4,exp:'?1*100+?2',dispName:'年月',table:'年月',field:'年月',destLevels:[{name:'年',dest:'年.年',formula:'int(?/100)'}]},{name:'年',dispName:'年',table:'年',field:'年'},{name:'订单2011',dispName:'订单2011',table:'订单2011',field:'订单编号'},{name:'订单2012',dispName:'订单2012',table:'订单2012',field:'订单编号'},{name:'大区',dispName:'大区',sql:'SELECT t1.大区 AS 大区, t1.名称 AS 名称 FROM 大区 t1 ORDER BY t1.大区 ASC',code:'大区',table:'大区',field:'大区'},{name:'省',dispName:'省',sql:'SELECT t1.省 AS 省, t1.名称 AS 名称 FROM 省 t1 ORDER BY t1.省 ASC',code:'省',table:'省',field:'省',destLevels:[{name:'大区',dest:'大区.大区',formula:'int(?/100)'}]},{name:'市',dispName:'市',sql:'SELECT t1.市 AS 市, t1.名称 AS 名称 FROM 市 t1 ORDER BY t1.市 ASC',code:'市',table:'市',field:'市',destLevels:[{name:'省',dest:'省.省',formula:'int(?/100)'},{name:'大区',dest:'大区.大区',formula:'int(?/10000)'}]},{name:'订单总表',dispName:'订单总表',table:'订单总表',field:'订单编号'},{name:'员工',dispName:'员工',table:'员工',field:'编号'},{name:'部门',dispName:'部门',table:'部门',field:'编号'}],levels:[],annexTables:[[{name:'客户',pks:['客户']},{name:'VIP客户',pks:['VIP客户']}],[{name:'供应商',pks:['供应商']},{name:'支付供应商汇总',pks:['供应商']}],[{name:'支付月汇总',pks:['年月']},{name:'年月',pks:['年月']}]],classTables:[{name:'国内公司',tables:[{name:'客户',fields:[],locators:[]},{name:'VIP客户',fields:['VIP级别','折扣率','起始时间','结束时间','fk1','fk2','fk3','客户'],locators:[]},{name:'雇员',fields:['姓名','职务','出生日期','雇佣日期','上级','fk2','fk3','fk4','fk_城市','雇员','市'],locators:[]},{name:'供应商',fields:['联系人姓名','联系人职务','fk_城市','名称','供应商','市'],locators:[]},{name:'产品',fields:['单价','库存量','fk1','fk2','名称','产品','供应商','产品类别'],locators:[]},{name:'订单明细',fields:['数量','折扣','fk1','fk2','产品','编号'],locators:[]},{name:'订单',fields:['签单日期','发货日期','fk1','fk2','fk3','fk4','普通签单金额','VIP签单金额','编号','客户','雇员'],locators:[]},{name:'入库单',fields:['入库日期','入库数量','经办人','fk1','fk2','fk3','入库金额','入库单','产品'],locators:[]},{name:'回款单',fields:['ID','回款日期','客户','金额','fk1','fk2','fk3','客户VIP结束年月','销售'],locators:[]},{name:'支付单',fields:['ID','支付日期','支付金额','供应商','经办人','审核人','fk1','fk2','fk3','fk4','手续费'],locators:[]},{name:'日期',fields:['日期'],locators:[]},{name:'年月',fields:['年月'],locators:[]},{name:'年',fields:['年'],locators:[]},{name:'大区',fields:['名称','大区'],locators:[]},{name:'省',fields:['名称','省'],locators:[]},{name:'市',fields:['名称','人口','市'],locators:[]},{name:'产品类别',fields:['产品类别','说明','名称'],locators:[]},{name:'客户经理',fields:['客户经理','责任大区','fk1','fk_地区'],locators:[]}],dims:[]},{name:'海外公司',tables:[{name:'订单总表',fields:['订单'],locators:[]},{name:'员工',fields:['部门','国籍','fk1','编号','姓名'],locators:[]},{name:'部门',fields:['fk1','编号','名称','经理'],locators:[]}],dims:[]}],editStyles:[]})"
	var grpxStr = '';
	guideConf.view = 'source';
	out.println("guideConf.dataSource = '"+dataSource+"';");
	out.println("guideConf.dataSources = '"+DataSphereServlet.DATASOURCES+"';");
	out.println("guideConf.dqlDataSources = '"+DataSphereServlet.DQLDATASOURCES+"';");
	out.println("guideConf.dataId = '"+dataId+"';");
	out.println("guideConf.ql = \""+guideEncode(ql)+"\";");
	out.println("guideConf.dfxFile = \""+guideEncode(dfxFile)+"\";");
	out.println("guideConf.dfxScript = \""+guideEncode(dfxScript)+"\";");
	out.println("guideConf.dfxParams = \""+guideEncode(dfxParams)+"\";");
	out.println("guideConf.inputFiles = \""+guideEncode(inputFiles)+"\";");
	out.println("guideConf.currTable = '"+currTable+"';");
	out.println("guideConf.tableNames = ["+tableNames+"];");
	out.println("guideConf.reportPage = '"+reportPage+"';");
	
	var existGrpx = '';
	var existDfx = ['dataSource.dfx'];
	var existInputFiles = ['/artDialog/_doc/ajaxContent/content.json','/bak/escalc_demo/artDialog/_doc/ajaxContent/content.json','/dl/js/artDialog/_doc/ajaxContent/content.json','/dl/js/chosen_v1.5.1/bower.json','/dl/js/jquery-dropdown/component.json','/dl/js/jquery-ui-1.10.3/package.json','/dl/js/jquery-ui-1.10.3/ui.accordion.jquery.json','/dl/js/jquery-ui-1.10.3/ui.autocomplete.jquery.json','/dl/js/jquery-ui-1.10.3/ui.button.jquery.json','/dl/js/jquery-ui-1.10.3/ui.core.jquery.json','/dl/js/jquery-ui-1.10.3/ui.datepicker.jquery.json','/dl/js/jquery-ui-1.10.3/ui.dialog.jquery.json','/dl/js/jquery-ui-1.10.3/ui.draggable.jquery.json','/dl/js/jquery-ui-1.10.3/ui.droppable.jquery.json','/dl/js/jquery-ui-1.10.3/ui.effect-blind.jquery.json','/dl/js/jquery-ui-1.10.3/ui.effect-bounce.jquery.json','/dl/js/jquery-ui-1.10.3/ui.effect-clip.jquery.json','/dl/js/jquery-ui-1.10.3/ui.effect-drop.jquery.json','/dl/js/jquery-ui-1.10.3/ui.effect-explode.jquery.json','/dl/js/jquery-ui-1.10.3/ui.effect-fade.jquery.json','/dl/js/jquery-ui-1.10.3/ui.effect-fold.jquery.json','/dl/js/jquery-ui-1.10.3/ui.effect-highlight.jquery.json','/dl/js/jquery-ui-1.10.3/ui.effect-pulsate.jquery.json','/dl/js/jquery-ui-1.10.3/ui.effect-scale.jquery.json','/dl/js/jquery-ui-1.10.3/ui.effect-shake.jquery.json','/dl/js/jquery-ui-1.10.3/ui.effect-slide.jquery.json','/dl/js/jquery-ui-1.10.3/ui.effect-transfer.jquery.json','/dl/js/jquery-ui-1.10.3/ui.effect.jquery.json','/dl/js/jquery-ui-1.10.3/ui.menu.jquery.json','/dl/js/jquery-ui-1.10.3/ui.mouse.jquery.json','/dl/js/jquery-ui-1.10.3/ui.position.jquery.json','/dl/js/jquery-ui-1.10.3/ui.progressbar.jquery.json','/dl/js/jquery-ui-1.10.3/ui.resizable.jquery.json','/dl/js/jquery-ui-1.10.3/ui.selectable.jquery.json','/dl/js/jquery-ui-1.10.3/ui.slider.jquery.json','/dl/js/jquery-ui-1.10.3/ui.sortable.jquery.json','/dl/js/jquery-ui-1.10.3/ui.spinner.jquery.json','/dl/js/jquery-ui-1.10.3/ui.tabs.jquery.json','/dl/js/jquery-ui-1.10.3/ui.tooltip.jquery.json','/dl/js/jquery-ui-1.10.3/ui.widget.jquery.json','/dl/js/selectBoxIt/bower.json','/dl/js/selectBoxIt/package.json','/dl/js/selectric/package.json','/dl/js/selectric/selectric.jquery.json','/dl/js/treetable/treetable.jquery.json','/dl/js/ztree/zTree.v3.jquery.json','/guide20160815/artDialog/_doc/ajaxContent/content.json','/guide20160815/dl/js/artDialog/_doc/ajaxContent/content.json','/guide20160815/dl/js/chosen_v1.5.1/bower.json','/guide20160815/dl/js/jquery-dropdown/component.json','/guide20160815/dl/js/jquery-ui-1.10.3/package.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.accordion.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.autocomplete.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.button.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.core.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.datepicker.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.dialog.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.draggable.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.droppable.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.effect-blind.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.effect-bounce.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.effect-clip.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.effect-drop.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.effect-explode.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.effect-fade.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.effect-fold.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.effect-highlight.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.effect-pulsate.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.effect-scale.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.effect-shake.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.effect-slide.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.effect-transfer.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.effect.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.menu.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.mouse.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.position.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.progressbar.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.resizable.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.selectable.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.slider.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.sortable.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.spinner.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.tabs.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.tooltip.jquery.json','/guide20160815/dl/js/jquery-ui-1.10.3/ui.widget.jquery.json','/guide20160815/dl/js/selectBoxIt/bower.json','/guide20160815/dl/js/selectBoxIt/package.json','/guide20160815/dl/js/selectric/package.json','/guide20160815/dl/js/selectric/selectric.jquery.json','/guide20160815/dl/js/treetable/treetable.jquery.json','/guide20160815/dl/js/ztree/zTree.v3.jquery.json','/guideWeb160423/dl/js/chosen_v1.5.1/bower.json','/WEB-INF/inputDatas/7.1.3.b','/WEB-INF/inputDatas/7.1.4.b'];
	*/
	,prepare : function() {		
		var topRpxData = null;
		if (grpxStr != '') {
			rqAnalyse = JSON.parse(charUtils.decode(grpxStr));
			topRpxData = aly.getTopRpxData();
			var fileExist = "";
			$.ajax({
				type: 'POST',
				async : false,
				url: contextPath + "/DLServletAjax?d="+new Date().getTime(),
				data: {action:2,oper:'fileExist',file:topRpxData.srcDs.resource.dataId},
				success: function(data){
					if (data.indexOf('error:')==0) {
						alert(data.substring(6));
						return;
					}
					fileExist = data;
				}
			});
			if (fileExist != 1 || guideConf.view!='report') topRpxData.srcDs.resource.dataId = guideConf.dataFolderOnServer+"/temp/q"+new Date().getTime()+(guideConf.dataFileType.toLowerCase()=="binary"?".bin":".txt");
		} else {
			//rqAnalyse.srcDs = {fields:[],resource:{rqAnalyse:src,type:1,id:dataId}};
			//rqAnalyse:null,type:1父rqAnalyse/2dataSource|ql|dqlConf/3dfxFile及dfxParams/4dfxScript及dfxParams/5inputFiles|currTable|tableNames,id:'数据来源ID，后台根据这个ID提供数据',dataSource:'',ql:'',dqlConf:'',dfxFile:'',dfxParams:'',dfxScript:'',inputFiles:'',currTable:'',tableNames:''			
			var type = 1;
			var dqlConf = null;
			if (guideConf.dataSource.length>0) {
				 type = 2;
				 if (guideConf.ql.length==0) dqlConf = {relas:[],wheres:[],srcs:[],dataSource:"_db_pre_" + guideConf.dataSource + "_db_end_"};
			} else if (guideConf.dfxFile.length>0) type = 3;
			else if (guideConf.dfxScript.length>0) type = 4;
			else if (guideConf.inputFiles.length>0) type = 5;
			rqAnalyse = {srcDs:{fields:[],resource:{type:type,dataId:guideConf.dataFolderOnServer+"/temp/q"+new Date().getTime()+(guideConf.dataFileType.toLowerCase()=="binary"?".bin":".txt"),rqAnalyse:null,dataSource:guideConf.dataSource,dqlConf:dqlConf,ql:charUtils.decode(guideConf.ql),dfxFile:charUtils.decode(guideConf.dfxFile),dfxScript:charUtils.decode(guideConf.dfxScript),dfxParams:charUtils.decode(guideConf.dfxParams),inputFiles:charUtils.decode(guideConf.inputFiles),currTable:charUtils.decode(guideConf.currTable),tableNames:guideConf.tableNames}},items:[],confs:[],editStyles:[],maxId:0};
			topRpxData = rqAnalyse;
		}
		

		var isTop = topRpxData == rqAnalyse;
		var topResource = topRpxData.srcDs.resource;
		//editStyles = topRpxData.editStyles;
		domInfos = topResource.dqlConf;
		if (topResource.currTable != '') guideConf.currTable = topResource.currTable;
		var filter = "";
		for (var i=0; i<topRpxData.items.length; i++) {
			if (topRpxData.items[i].type == 4) {
				var wItem = topRpxData.items[i];
				filter = whereUtils.getExp(wItem.content,"",3,2);
				break;
			}
		}
		
		viewPage.filter = filter;
		oldConf = domUtils.toString();
		if (guideConf.view=='source') {
			//oldConf = domUtils.toString();
			domUtils.refresh();
		} else if (guideConf.view=='data') {
			//aly.generateReportConf();
			rqAnalyse = topRpxData;
			oldConf = aly.toString();
			if (topResource.dataId.indexOf('temp')>=0) {
				queryData(0,topResource.dataId,topResource.type,topResource.dataSource,topResource.ql,topResource.dfxFile,topResource.dfxScript,topResource.dfxParams,topResource.inputFiles, function(data){
					//if (filter != '' || guideConf.currTable != '') changeFilter(filter);
					refreshStatus(function(){getPageRows(1);},function(){if (!viewPage.loadFirstRow) getPageRows(1);});
				},filter,guideConf.currTable);
			} else {
				//aly.refreshView();
				//viewPage = {
				//	currPage : 1
				//	,pageRow : 20
				//	,over : true
				//	,loadedRow : 10
				//	,loadFirstRow : false
				//	,filter : filter
				//	,pause : false
				//}
				//getPageRows(0);
			}
			if (topResource.type == 5) {
				var data1 = null;
				$.ajax({
					type: 'POST',
					async : false,
					url: contextPath + "/DLServletAjax?d="+new Date().getTime(),
					data: {action:2,oper:'getInputTables',dataId:topResource.dataId},
					success: function(data){
						if (data.indexOf('error:')==0) {
							alert(data.substring(6));
							return;
						}
						data1 = data;
					}
				});
				if (data1 != null) {
					data1 = data1.split("<|>");
					guideConf.tableNames = eval(data1[0]);
					guideConf.currTable = data1[1];
					topResource.currTable = data1[1];
				}
			}
		} else if (guideConf.view=='report' && topResource.type==2 && topResource.ql == '') {
			if (lmd == null){
				//alert();
			} else {
				dqlQueryInReport();
			}
		} else if (guideConf.view=='report') {
			//for (var i=0; i<rqAnalyse.rpxs.length; i++) {
			//	if (rqAnalyse.rpxs[i].dialog.open == 1) aly.refreshReport(rqAnalyse.rpxs[i].name, false, false);
			//}
			//aly.generateReportConf();
			if (isTop) {
				if (rqAnalyse.srcDs.fields.length > 0){
					if (rqAnalyse.items.length == 0) aly.generateReportConf(rqAnalyse.srcDs.fields,rqAnalyse);
					var rd = {srcDs:{fields:[],resource:{type:1,dataId:guideConf.dataFolderOnServer+"/temp/q"+new Date().getTime()+(guideConf.dataFileType.toLowerCase()=="binary"?".bin":".txt"),rqAnalyse:rqAnalyse,dataSource:'',dqlConf:'',ql:'',dfxFile:'',dfxScript:'',dfxParams:'',inputFiles:'',currTable:'',tableNames:''}},items:[],confs:[],editStyles:[],maxId:0};
					aly.generateReportConf(null,rd);
					rqAnalyse = rd;
				}
			}
			if (topResource.dataId.indexOf('temp')>=0) {
				queryData(0,topResource.dataId,topResource.type,topResource.dataSource,topResource.ql,topResource.dfxFile,topResource.dfxScript,topResource.dfxParams,topResource.inputFiles, function(data){
					//if (filter != '' || guideConf.currTable != '') changeFilter(filter,function(){});
					refreshStatus(function(){},function(){
						if (topRpxData.items.length == 0){
							rqAnalyse = topRpxData;
							$.ajax({
								type: 'POST',
								async : false,
								url: contextPath + "/DLServletAjax?d="+new Date().getTime(),
								data: {action:2,oper:'getRows',dataId:topResource.dataId,begin:1,end:2,calcFields:""},
								success: function(data){
									if (viewPage.pause) return;
									if (data.indexOf('error:')==0) {
										viewPage.loadedRow = 0;
										alert(data.substring(6));
										return;
									}
									var data = eval("("+data+")");
									var d = data.rows;
									if (d.length == 0) return;
									if (rqAnalyse.srcDs == null || rqAnalyse.srcDs.fields == null || rqAnalyse.srcDs.fields.length==0 || rqAnalyse.rpxs.length == 0) {
										var srcDs = data.struct.replaceAll("<d_q>", "\"");
										srcDs = JSON.parse(srcDs);
										aly.generateReportConf(srcDs.fields,rqAnalyse);
										var rd = {srcDs:{fields:[],resource:{type:1,dataId:guideConf.dataFolderOnServer+"/temp/q"+new Date().getTime()+(guideConf.dataFileType.toLowerCase()=="binary"?".bin":".txt"),rqAnalyse:rqAnalyse,dataSource:'',dqlConf:'',ql:'',dfxFile:'',dfxScript:'',dfxParams:'',inputFiles:'',currTable:'',tableNames:''}},items:[],confs:[],editStyles:[],maxId:0};
										aly.generateReportConf(null,rd);
										rqAnalyse = rd;
									}
								}
							});	
						}
						for (var i=0; i<rqAnalyse.rpxs.length; i++) {
							if (!rqAnalyse.rpxs[i].dialog){
								rqAnalyse.rpxs[i].dialog = {open:1,top:100,left:100+100*i,width:500,height:300};
							}
							if (!rqAnalyse.rpxs[i].autoCalc) rqAnalyse.rpxs[i].autoCalc = 1;
							if (rqAnalyse.rpxs[i].dialog.open == 1) aly.refreshReport(rqAnalyse.rpxs[i].name, false, false);
						}
						aly.refresh(true,true);
					});
				},filter,guideConf.currTable);
			} else {
				for (var i=0; i<rqAnalyse.rpxs.length; i++) {
					if (!rqAnalyse.rpxs[i].dialog){
						rqAnalyse.rpxs[i].dialog = {open:1,top:100,left:100+100*i,width:500,height:300};
					}
					if (!rqAnalyse.rpxs[i].autoCalc) rqAnalyse.rpxs[i].autoCalc = 1;
					if (rqAnalyse.rpxs[i].dialog.open == 1) aly.refreshReport(rqAnalyse.rpxs[i].name, false, false);
				}
				aly.refresh(true,true);
			}
			
		}
	}
	,getTopRpxData : function(rd){
		if (!rd) rd = rqAnalyse;
		var rd2 = rd;
		while (rd2.srcDs.resource.rqAnalyse != null) {
			rd2 = rd2.srcDs.resource.rqAnalyse;
		}
		return rd2;
	}
	,generateReportConf : function(fields,rd) {
		if (!rd) rd = rqAnalyse;
		//if (srcDs.resource.type == 1 && srcDs.resource.rqAnalyse != '' && (srcDs.fields == null || srcDs.fields.length == 0)) {
		var srcDs = rd.srcDs;
		if (fields) {
			if (srcDs.fields.length == 0) srcDs.fields = fields;
			else {}//TODO，merge 字段的属性？
		} else {
			var obj = srcDs.resource.rqAnalyse;
			aly.before(obj);
			var conf = aly.getCurrRpx();
			var fs = [];
			for (var i=0; i<conf.tops.length; i++) {
				var itemi = aly.getItem(conf.tops[i].srcItems[0]);
				var edit = conf.tops[i].srcItems.length==1?itemi.edit:'';
				fs[fs.length] = {name:conf.tops[i].name,type:itemi.dataType,edit:edit};
			}
			for (var i=0; i<conf.lefts.length; i++) {
				var itemi = aly.getItem(conf.lefts[i].srcItems[0]);
				var edit = conf.lefts[i].srcItems.length==1?itemi.edit:'';
				fs[fs.length] = {name:conf.lefts[i].name,type:itemi.dataType,edit:edit};
			}
			for (var i=0; i<conf.fields.length; i++) {
				var itemi = aly.getItem(conf.fields[i].srcItems[0]);
				if (conf.fields[i].use != 1) continue;
				var edit = conf.fields[i].srcItems.length==1?itemi.edit:'';
				fs[fs.length] = {name:conf.fields[i].name,type:itemi.dataType,edit:edit};
			}
			aly.after();
			srcDs.fields = fs;
		//} else if (srcDs.resource.type == 2) {
		//	srcDs.resource.dql = srcDs.resource.dql.replaceAll('"',"<dq>").replaceAll("<sq>","'");
		}
		rd.rpxs[0] = {type:1,name:'报表名称',reportId:'r'+new Date().getTime(),template:'',show:1,lefts:[],tops:[],fields:[],wheres:[],isRowData:1};
		for (var i=0; i<srcDs.fields.length; i++) {
			var id = rd.maxId++;
			var dataType = srcDs.fields[i].type;
			//if (!dataType) dataType = 2;
			var edit = srcDs.fields[i].edit;
			rd.items[i] = {id:id,type:1,parentId:0,name:srcDs.fields[i].name,content:srcDs.fields[i].name,dataType:dataType,datas:[],edit:edit};
			//if (guideConf.view == 'data') 
			//rd.rpxs[0].fields[i] = {name:srcDs.fields[i].name,use:1,order:0,srcItems:[id],exp:'itemId0',aggrExp:''}; 
			rd.rpxs[0].fields[i] = aly.newConfItem(id, '', rd.rpxs[0], rd);
			//alert(11);
		}
		var id2 = rd.maxId++;
		rd.items[rd.items.length] = {id:id2,type:4,parentId:0,name:'',content:[]};
		rd.rpxs[0].wheres[0] = {item:id2};
	}
/*
		{
			name:'报表名称'
			,dataSet:''
			//,dataSetLevel:'none/calc/where/group/having/order'
			,_hasAggr:'0/1'
			,_status:'为空表示正确，不为空是失效的具体信息'
			,type:1自定义分析报表/2模板报表
			,dialog:{
				open:0/1
				,top:100
				,left:100
				,width:500
				,height:400
			}
			,reportId:''
			,structType:1:单条记录，全是统计字段/2:明细报表/3:分组及交叉报表
			,template:''
			,autoCalc:0/1
			,isRowData:0/1
			,lefts:[
				name:''
				,src:'字段信息'
				,dataType:''//原始字段数据类型
				,srcName:''//原始字段名称
				,aggr:''
				,use:1
				,order:0无序/1升序/2降序
				,groups:[lefts,tops里的分组，空分组表示整体聚合]/null表示随分组自动聚合
				,analyse:{//指标字段
					analyseName:'占比/排名/比上期/比同期'
					,field:'被分析的测度字段'
					,scopeGroups:[空则表示针对全部]
				}
				,where:{conf:[],exp:"",disp:""}
				,having:{conf:[],exp:"",disp:""}
				,format:''
				,_finalType:''//加上聚合后的最终数据类型
  				,_parentType:'top/left/field'
				,_fieldType:'group/detail/aggr/analyse'
				,_status:'为空表示正确，不为空是失效的具体信息'
			]
			,tops:[]
			,fields:[]
			,where:{conf:[],exp:"F1=3 AND F2=@{param1}",disp:""}
			,calcs:[]
*/
	,getDql : function(conf, rd) {
		if (!rd) rd = rqAnalyse;
		if (!conf) conf = aly.getCurrRpx();
		var dims = [];
		var dimNames = [];
		var bys = [];
		var dimWhere = '';
		var tableWhere = '';
		var fields = [];
		var fieldNames = [];
		for (var i=0; i<conf.tops.length; i++)
		{
			var topi = conf.tops[i];
			var iObj = getInfosObj(topi.src);
			dims.push(iObj.dim);
			dimNames.push(topi.name);
			bys.push("T1."+iObj.expNoTableNoAggr);
			if (topi.where.exp != '')
			{
				if (tableWhere != '') tableWhere += " AND "
				tableWhere += "("+topi.where.exp+")"
			}
		}
		for (var i=0; i<conf.lefts.length; i++)
		{
			var lefti = conf.lefts[i];
			var iObj = getInfosObj(lefti.src);
			dims.push(iObj.dim);
			dimNames.push(lefti.name);
			bys.push("T1."+iObj.expNoTableNoAggr);
			if (lefti.where.exp != '')
			{
				if (tableWhere != '') tableWhere += " AND "
				tableWhere += "("+lefti.where.exp+")"
			}
		}
		for (var i=0; i<conf.fields.length; i++)
		{
			var fieldi = conf.fields[i];
			if (fieldi._fieldType == 'analyse') continue;
			var iObj = getInfosObj(fieldi.src);
			if (fieldi._fieldType == 'aggr') fields.push("T1."+fieldi.aggr+"("+iObj.expNoTableNoAggr+")");
			else fields.push("T1."+iObj.expNoTableNoAggr);
			fieldNames.push(fieldi.name);
			if (fieldi.where.exp != '')
			{
				if (tableWhere != '') tableWhere += " AND "
				tableWhere += "("+fieldi.where.exp+")"
			}
		}
		if (conf.where.exp != '')
		{
			if (tableWhere != '') tableWhere += " AND "
			tableWhere += "("+conf.where.exp+")"
		}
		var dql = "SELECT ";
		for (var i=0; i<fields.length; i++)
		{
			if (i>0) dql += ",";
			dql += fields[i]+" " + fieldNames[i];
		}
		if (dims.length>0)
		{
			dql += " ON ";
			for (var i=0; i<dims.length; i++)
			{
				if (i>0) dql += ",";
				{
					dql += dims[i]+" "+dimNames[i];
				}
			}
		}
		dql += " FROM " + aly.getDataSet(conf.dataSet).tableName + " T1";
		if (tableWhere != '') dql += " WHERE " + tableWhere;
		if (dims.length>0)
		{
			dql += " BY ";
			for (var i=0; i<dims.length; i++)
			{
				if (i>0) dql += ",";
				{
					dql += bys[i];
				}
			}
		}
		return dql;
	}
	
	,getDfxExps : function(exceptWhereItem, confObj, rd) {
		if (!rd) rd = rqAnalyse;
		//var dataId = "data"+new Date().getTime();
		//var calcs = "\"aa\"+说明:a1<;>\"bb\"+a1:a2";
		//var filters = "!like(a1,\"*软*\")<;>!like(a2,\"*软*\")";
		//var fields = "说明,a1<;>说明,a2";
		//var resultExp = "groups(说明:A;count(a2):B;1)";
		//var resultExp = "id("+item.name+";100)";
		var dataId = null;
		var resultExp = "";
		if (exceptWhereItem) resultExp = "id("+exceptWhereItem.name+";100)";
		var datas = [];
		datas[0] = rd;
		var di = rd.srcDs.resource.rqAnalyse;
		while (di != null && di != '') {
			datas[datas.length] = di;
			di = di.srcDs.resource.rqAnalyse;
		}
		var calcs = null;
		var filters = null;
		var fields = null;
		if (!confObj) confObj = aly.getCurrRpx();
		var types = '';
		for (var i=datas.length-1; i>=0; i--) {
			var di = datas[i];
			aly.before(di);
			var conf = aly.getCurrRpx(di);
			if (dataId == null) dataId = di.srcDs.resource.dataId;
			var calc = "";
			var filter = "";
			for (var j=0; j<di.items.length; j++) {
				var itemj = di.items[j];
				if (itemj.type == 2) {
					if (calc != "") calc += ",";
					calc += itemj.content + ":" + itemj.name;
				}
			}
			for (var j=0; j<conf.wheres.length; j++) {
				var itemj = aly.getItem(conf.wheres[j].item);
				var parentItem = aly.getItem(itemj.parentId);;
				var code = itemj.content.code;
				if (itemj.type == 5) {
					if (code.length>0 && exceptWhereItem != parentItem) {
						code = JSON.stringify(code);
						if (filter != "") filter += " && ";
						if (code.indexOf('"')>=0) filter += "("+code+".pos(string("+parentItem.name+"))>0)";
						else filter += "("+code+".pos("+parentItem.name+")>0)";
					}
				} else if (itemj.type == 4) {
					var flt = whereUtils.getExp(itemj.content,"",3,2);
					if (flt != ''){
						if (filter != "") filter += " && ";
						filter += "("+flt+")";
					}
					//TODO
				}
			}
			if (calc == '') calc = 'no';
			if (filter == '') filter = 'no';
			if (calcs == null) {
				calcs = calc;
				filters = filter;
				fields = "no";
			} else {
				calcs += "<;>" + calc;
				filters += "<;>" + filter;
				fields += "<;>" + "no";
			}
			
			if (i == 0 && !exceptWhereItem) {
				//var resultExp = "groups(说明:A;count(a2):B;1)";
				if (confObj.tops.length==0 && confObj.lefts.length==0 && confObj.fields.length==0) return null;
				if (confObj.type == 1 || confObj.type == 2) {
					//var existAggr = false;
					//var existNoAggr = false;
					var groups = '';
					var aggrs = '';
					var existItems = [];
					for (var j=0; j<confObj.fields.length; j++) {
						for (var z=0; z<confObj.fields[j].srcItems.length; z++) {
							var itemz = aly.getItem(confObj.fields[j].srcItems[z]);
							if (existItems.indexOf(itemz.id)>=0) continue;
							existItems[existItems.length] = itemz.id;
							if (itemz.type == 3) {
								if (aggrs != '') aggrs += ',';
								aggrs += itemz.content.aggr + "(" + itemz.content.field + "):" + itemz.name;
							} else {
								if (groups != '') groups += ',';
								groups += itemz.name;
							}
							types += "," + itemz.name + ":" + itemz.dataType;
						}
					}
					var isGroup = false;
					for (var j=0; j<confObj.tops.length; j++) {
						for (var z=0; z<confObj.tops[j].srcItems.length; z++) {
							var itemz = aly.getItem(confObj.tops[j].srcItems[z]);
							if (existItems.indexOf(itemz.id)>=0) continue;
							existItems[existItems.length] = itemz.id;
							if (itemz.type == 3) {
								alert("分组分析时，分组不能是聚合数据");
								return;
							} else {
								if (groups != '') groups += ',';
								groups += itemz.name;
							}
							types += "," + itemz.name + ":" + itemz.dataType;
						}
						isGroup = true;
					}
					for (var j=0; j<confObj.lefts.length; j++) {
						for (var z=0; z<confObj.lefts[j].srcItems.length; z++) {
							var itemz = aly.getItem(confObj.lefts[j].srcItems[z]);
							if (existItems.indexOf(itemz.id)>=0) continue;
							existItems[existItems.length] = itemz.id;
							if (itemz.type == 3) {
								alert("分组分析时，分组不能是聚合数据");
								return;
							} else {
								if (groups != '') groups += ',';
								groups += itemz.name;
							}
							types += "," + itemz.name + ":" + itemz.dataType;
						}
						isGroup = true;
					}
					//查询数据时
					//if (existNoAggr && existAggr) {
						//alert("聚合、非聚合的数据不能同时计算");
						//return null;
					//}
					if (aggrs=='' && !isGroup) {
						resultExp = "new("+groups+").fetch("+guideConf.maxDataSize+")";
					} else {
						var scope = groups.split(',').length;
						resultExp = "groups("+groups+";"+aggrs+";"+guideConf.maxDataSize+")";
					}
				} else {
					//TODO 自定义rpx
					//return null;
				}
			}
			
			aly.after();
		}
		if (types.length>0) types = types.substring(1);
		return {calcs:calcs,filters:filters,fields:fields,resultExp:resultExp,dataId:dataId,types:types};
	}
	,getSrc : function(name, rd) {
		if (!rd) rd = rqAnalyse;
		for (var i=0; i<rd.srcDs.fields.length; i++) {
			var f = rd.srcDs.fields[i];
			if (f.name == name) return f;
		}
	}
	,getItem : function(id, rd) {
		if (!rd) rd = rqAnalyse;
		for (var i=0; i<rd.items.length; i++) {
			if (rd.items[i].id == id) return rd.items[i];
		}
	}
	,getItemByName : function(name, rd) {
		if (!rd) rd = rqAnalyse;
		for (var i=0; i<rd.items.length; i++) {
			if (rd.items[i].name == name) return rd.items[i];
		}
	}
	,getItemByParentId : function(parentId, type, rd) {
		if (!rd) rd = rqAnalyse;
		for (var i=0; i<rd.items.length; i++) {
			if (rd.items[i].parentId == parentId && rd.items[i].type == type) return rd.items[i];
		}
		return null;
	}
	,getAggrItem : function(aggrigate,parentId,rd) {
		if (!rd) rd = rqAnalyse;
		var aggrs = [];
		if (aggrigate == 'avg') {
			aggrs = ["sum","count"];
		//} else if (aggr == 'count' || aggr == 'countd') {
		//	aggrs = ['sum'];
		} else aggrs = [aggrigate];

		var p = aly.getItem(parentId, rd);
		var items = [];
		for (var j=0; j<aggrs.length; j++) {
			var exist = false;
			for (var i=0; i<rd.items.length; i++) {
				var ii = rd.items[i];
				if (ii.type == 3 && ii.parentId == parentId && ii.content.aggr == aggrs[j]) {
					exist = true;
					items[j] = ii.id; 
					break;
				}
			}
			if (exist) continue;
			
			var id = rd.maxId++;
			var dataType = p.dataType;
			var aggr = aggrs[j];
			if (aggr == 'count' || aggr == 'countd' || aggr == 'sum') dataType = 1;
			var name = raqDt.getAggrName(aggrs[j]);
			if (["sum","count","countd"].indexOf(aggr)>=0) name = p.name+name;
			else name = name + p.name;
			var ii = {id:id,type:3,parentId:parentId,name:name,content:{field:p.name,aggr:aggr},dataType:dataType,datas:[]};
			rd.items[rd.items.length] = ii;
			items[j] = ii.id; 
		}
		return items;
	}
	,removeItem : function(id, rd){
		if (!rd) rd = rqAnalyse;
		for (var i=0; i<rd.rpxs.length; i++) {
			var conf = rd.rpxs[i];
			for (var j=conf.tops.length-1; j>=0; j--) {
				if (!conf.tops[j].srcItems) continue;
				for (var z=0; z<conf.tops[j].srcItems.length; z++) {
					if (conf.tops[j].srcItems[z] == id) conf.tops.remove(conf.tops[j]);
					break;
				}
			}
			for (var j=conf.lefts.length-1; j>=0; j--) {
				if (!conf.lefts[j].srcItems) continue;
				for (var z=0; z<conf.lefts[j].srcItems.length; z++) {
					if (conf.lefts[j].srcItems[z] == id) conf.lefts.remove(conf.lefts[j]);
					break;
				}
			}
			for (var j=conf.fields.length-1; j>=0; j--) {
				if (!conf.fields[j].srcItems) continue;
				for (var z=0; z<conf.fields[j].srcItems.length; z++) {
					if (conf.fields[j].srcItems[z] == id) conf.fields.remove(conf.fields[j]);
					break;
				}
			}
			for (var j=conf.wheres.length-1; j>=0; j--) {
				if (conf.wheres[j].item == id) conf.wheres.remove(conf.wheres[j]);
			}
		}
		rd.items.remove(aly.getItem(id));
	}
	,editItem : function(id, rd){
		if (!rd) rd = rqAnalyse;
		//
		for (var i=0; i<rd.rpxs.length; i++) {
			var conf = rd.rpxs[i];
			for (var j=conf.tops.length-1; j>=0; j--) {
				if (!conf.tops[j].srcItems) continue;
				for (var z=0; z<conf.tops[j].srcItems.length; z++) {
					if (conf.tops[j].srcItems[z] == id) conf.tops.remove(conf.tops[j]);
					break;
				}
			}
			for (var j=conf.lefts.length-1; j>=0; j--) {
				if (!conf.lefts[j].srcItems) continue;
				for (var z=0; z<conf.lefts[j].srcItems.length; z++) {
					if (conf.lefts[j].srcItems[z] == id) conf.lefts.remove(conf.lefts[j]);
					break;
				}
			}
			for (var j=conf.fields.length-1; j>=0; j--) {
				if (!conf.fields[j].srcItems) continue;
				for (var z=0; z<conf.fields[j].srcItems.length; z++) {
					if (conf.fields[j].srcItems[z] == id) conf.fields.remove(conf.fields[j]);
					break;
				}
			}
			for (var j=conf.wheres.length-1; j>=0; j--) {
				if (conf.wheres[j].item == id) conf.wheres.remove(conf.wheres[j]);
			}
		}
		rd.items.remove(aly.getItem(id));
	}
	,getRpx : function(name, rd) {
		if (!rd) rd = rqAnalyse;
		for (var i=0; i<rd.rpxs.length; i++) {
			if (rd.rpxs[i].name == name) return rd.rpxs[i];
		}
	}
	,getDataSet : function(name, rd) {
		if (!rd) rd = rqAnalyse;
		for (var i=0; i<rd.dataSets.length; i++) {
			if (rd.dataSets[i].name == name) return rd.dataSets[i];
		}
	}
	,isGroupConf : function(conf,rd) {
		if (conf.tops.length>0||conf.lefts.length>0) return true;
		else return false;
		/*
		if (!rd) rd = rqAnalyse;
		if (conf.tops.length>0||conf.lefts.length>0) return true;
		for (var i=0;i<conf.fields.length; i++) {
			if (aly.getItem(conf.fields[i].srcItems[0], rd).type==3) return true;
		}
		return false;
		*/
	}
	,getCurrRpx : function(rd) {
		if (!rd) rd = rqAnalyse;
		if (rd.rpxs.length == 0) return null;
		if (rd.currRpx === undefined || rd.currRpx == "") {
			rd.currRpx = rd.rpxs[0].name;
			return rd.rpxs[0];
		}
		return aly.getRpx(rd.currRpx, rd);
	}
	,getRpxField : function(conf, itemId) {
		for (var i=0; i<conf.fields.length; i++) {
			for (var z=0; z<conf.fields[i].srcItems.length; z++) {
				if (conf.fields[i].srcItems[z] == itemId) return conf.fields[i];
			}
		}
	}
/*
	,getRpxItemName : function(confItem) {
		if (confItem.name === undefined || confItem.name == "") {
			var item = aly.getItem(confItem.item);
			confItem.name = item.name;
		}
		return confItem.name;
	}
*/
	,getNewConfFieldName : function(conf, name) {
		var names = [];
		for (var i=0; i<conf.fields.length; i++) {
			if (conf.fields[i] == null) continue;
			names[names.length] = conf.fields[i].name;
		}
		for (var i=0; i<conf.tops.length; i++) {
			names[names.length] = conf.tops[i].name;
		}
		for (var i=0; i<conf.lefts.length; i++) {
			names[names.length] = conf.lefts[i].name;
		}
		var count = 1;
		if (names.indexOf(name) == -1) return name;
		while (names.indexOf(name+count)>=0) {
			count++;
		}
		return name+count;
	}
	,getRpxFieldByName : function(conf, name) {
		for (var i=0; i<conf.fields.length; i++) {
			if (conf.fields[i] == null) continue;
			if (conf.fields[i].name == name) return conf.fields[i];
		}
		for (var i=0; i<conf.tops.length; i++) {
			if (conf.tops[i].name == name) return conf.tops[i];
		}
		for (var i=0; i<conf.lefts.length; i++) {
			if (conf.lefts[i].name == name) return conf.lefts[i];
		}
	}
	,modifyConfFieldName : function(conf, field, name) {
		var old = field.name;
		field.name = name;
		for (var i=0; i<conf.fields.length; i++) {
			var fi = conf.fields[i];
			if (fi == null) continue;
			if (fi._fieldType == 'aggr' && fi.groups != null) {
				for (var j=0; j<fi.groups.length; j++) {
					if (fi.groups[j] == old) fi.groups[j] = name;
				}
			} else if (fi._fieldType == 'analyse') {
				for (var j=0; j<fi.analyse.scopeGroups.length; j++) {
					if (fi.analyse.scopeGroups[j] == old) fi.analyse.scopeGroups[j] = name;
				}
				if (fi.analyse.field == old) fi.analyse.field = name;
			}
		}
	}
	,isItemUsed : function(itemId,rd) {
		if (!rd) rd = rqAnalyse;
		var used = 0;
		for (var i=0; i<rd.rpxs.length; i++) {
			for (var j=0; j<rd.rpxs[i].lefts.length; j++) {
				for (var z=0; z<rd.rpxs[i].lefts[j].srcItems.length; z++) {
					if (rd.rpxs[i].lefts[j].srcItems[z] == itemId) used++;
				}
			}
			for (var j=0; j<rd.rpxs[i].tops.length; j++) {
				for (var z=0; z<rd.rpxs[i].tops[j].srcItems.length; z++) {
					if (rd.rpxs[i].tops[j].srcItems[z] == itemId) used++;
				}
			}
			for (var j=0; j<rd.rpxs[i].fields.length; j++) {
				for (var z=0; z<rd.rpxs[i].fields[j].srcItems.length; z++) {
					if (rd.rpxs[i].fields[j].srcItems[z] == itemId) used++;
				}
			}
			for (var j=0; j<rd.rpxs[i].wheres.length; j++) {
				if (rd.rpxs[i].wheres[j].item == itemId) used++;
			}
		}
		return used;
	}
	,getSameSlice : function(parentId, code, rd) {
		if (!rd) rd = rqAnalyse;
		for (var i=0; i<rd.items.length; i++) {
			var ii = rd.items[i];
			var code2 = ii.content.code;
			if (ii.type != 5 || code.length !=code2.length) continue;
			var same = true;
			for (var j=0; j<code.length; j++) {
				if (code2.indexOf(code[j])==-1) {
					same = false;
					break;
				}
			}
			if (same) return ii;
		}
		return null;
	}
	,setSlice : function(parentId, selectDatas,sliceItem, conf, refresh, rd){
		if (!rd) rd = rqAnalyse;
		if (sliceItem == null) {
			if (selectDatas.length == 0) return;
			if (aly.getSameSlice(parentId, selectDatas, rd) != null) return;
		} else {
			var used = aly.isItemUsed(sliceItem.id ,rd);
			if (used<=1) {
				aly.removeItem(sliceItem.id, rd);
				for (var z=0; z<conf.wheres.length; z++) {
					if (conf.wheres[z].item == sliceItem.id) conf.wheres.remove(conf.wheres[z]);
				} 
			}
			if (selectDatas.length == 0) {
				setTimeout(function(){aly.refresh()},100);
				return;
			}
		}
		var id = rd.maxId++;
		var si = {id:id,type:5,parentId:parentId,name:"",content:{field:"",disp:[],code:[]}};
		rd.items[rd.items.length] = si;
		si.content.code = selectDatas;
		si.content.disp = selectDatas; //TODO
		conf.wheres.push({item:id});
		if (refresh) setTimeout(function(){aly.refresh()},100);
	}
	//TODO 完善删除left、top、where等
	,getCalcFields : function(conf, rd) {
		if (!rd) rd = rqAnalyse;
		var exp = "";
		for(var i=0; i<conf.fields.length; i++) {
			var confi = conf.fields[i];
			var item = aly.getItem(confi.srcItems[0], rd);
			if (item.type == 2) {
				if (exp!="") exp += ",";
				exp += item.content + ":" + item.name;
			}
		}
		return exp;
	}
	,getConfFieldByName : function(conf, name) {
		for (var i=0; i<conf.fields.length; i++) {
			if (conf.fields[i] == null) continue;
			if (conf.fields[i].name == name) return conf.fields[i];
		}
		for (var i=0; i<conf.tops.length; i++) {
			if (conf.tops[i].name == name) return conf.tops[i];
		}
		for (var i=0; i<conf.lefts.length; i++) {
			if (conf.lefts[i].name == name) return conf.lefts[i];
		}
	}
	,checkFieldName : function(conf, f, rd){
		if (!rd) rd = rqAnalyse;
		var name = f.name;
		if (f._fieldType == 'analyse')
		{
			return;
		}
		if (name == '')
		{
			if (f._fieldType == 'aggr')
			{
				name = f.srcName + getAggrName(f.aggr);
			} else {
				name = f.srcName;
			}
		} else {
			for (var i=aggrNames.length-1; i>=0; i--)
			{
				if (!(f._fieldType == 'aggr' && aggrs[i] == f.aggr))
				{
					name = name.replaceAll(aggrNames[i],'');
				}
			}
			if (f._fieldType == 'aggr' && name.indexOf(aggrNames[aggrs.indexOf(f.aggr)]) == -1)
			{
				name += getAggrName(f.aggr);
			}
		}
		var names = [];
		for (var i=0; i<conf.fields.length; i++) {
			if (conf.fields[i] == null || f == conf.fields[i]) continue;
			names[names.length] = conf.fields[i].name;
		}
		for (var i=0; i<conf.tops.length; i++) {
			if (f == conf.tops[i]) continue;
			names[names.length] = conf.tops[i].name;
		}
		for (var i=0; i<conf.lefts.length; i++) {
			if (f == conf.lefts[i]) continue;
			names[names.length] = conf.lefts[i].name;
		}
		if (names.indexOf(name) == -1) {
			f.name = name;
		} else {
			var count = 1;
			while (names.indexOf(name+count)>=0) {
				count++;
			}
			f.name = name+count;
		}
	}
	,checkConf : function(conf) {
		//_parentType:'top/left/field',_fieldType:'group/detail/aggr/analyse',_status:'为空表示正确，不为空是失效的具体信息'		
//		lefts:[{name:'',macroName:'',srcItems:[itemId0,itemId1],exp:'itemId0/itemId1',aggrExp:'sum(itemId0)/sum(itemId1)',use:1,order:0无序/1升序/2降序,groups:[lefts,tops里的分组，空分组表示整体聚合]/null表示随分组自动聚合,analyse:{analyseName:'占比/排名/比上期/比同期',field:'被分析的测度字段',scopeGroups:[空则表示针对全部]},format:'',dataType:'',_parentType:'top/left/field',_fieldType:'group/detail/aggr/analyse',_status:'为空表示正确，不为空是失效的具体信息'}]
		//var conf = aly.getCurrRpx();
		if (conf.type == 2) return;
		conf._status = '';
		for (var i=0; i<conf.tops.length; i++) {
			conf.tops[i]._parentType = 'top';
			conf.tops[i]._fieldType = 'group';
			aly.checkFieldName(conf,conf.tops[i]);
		}
		for (var i=0; i<conf.lefts.length; i++) {
			conf.lefts[i]._parentType = 'left';
			conf.lefts[i]._fieldType = 'group';
			aly.checkFieldName(conf,conf.lefts[i]);
		}
		var hasGroup = conf.tops.length+conf.lefts.length>0;
		var hasAggr = false;
		for (var i=0; i<conf.fields.length; i++) {
			var fi = conf.fields[i];
			fi._parentType = 'field';
			
			if (fi.analyse != null && fi.analyse.analyseName != '') fi._fieldType = 'analyse';
			else {
				if (hasGroup) {
					fi._fieldType = 'aggr';
					hasAggr = true;
				} else fi._fieldType = 'detail';
			}
			aly.checkFieldName(conf,fi);
			//if (fi._fieldType != '') hasAggr = true;
			//if (fi._fieldType == '') fi._fieldType = 'detail';
		}
		conf._hasAggr = hasAggr;
		conf.structType = hasGroup?3:2;
		for (var i=0; i<conf.fields.length; i++) {
			var fi = conf.fields[i];
			var status = "";
			if (fi._fieldType == 'aggr') {
				if (fi.groups != null && fi.groups.length>0) {
					var lefts=[],tops=[];
					for (var j=0; j<fi.groups.length; j++) {
						var fj = aly.getRpxFieldByName(conf,fi.groups[j]);
						if (fj == null) {
							status = "本聚合指标指定的维度【"+fi.groups[j]+"】已被删除，导致本聚合指标失效，请重新“编辑”维度";
						} else if (fj._parentType == 'field') {
							status = "本聚合指标指定的维度【"+fi.groups[j]+"】不在表头，导致本聚合指标无法展示";
						} else if (fj._parentType == 'top') {
							tops[tops.length] = [conf.tops.indexOf(fj),j];
						} else if (fj._parentType == 'left') {
							lefts[lefts.length] = [conf.lefts.indexOf(fj),j];
						}
						if (status != '') break;
					}
					if (status == '') {
						for (var j=0; j<lefts.length; j++) {
							if (lefts[j][0]>=lefts.length) {
								status = "本聚合指标指定的维度【"+fi.groups[lefts[j][1]]+"】在左表头太靠后，导致本聚合指标无法展示，请前移";
								break;
							}
						}						
					}
					if (status == '') {
						for (var j=0; j<tops.length; j++) {
							if (tops[j][0]>=tops.length) {
								status = "本聚合指标指定的维度【"+fi.groups[tops[j][1]]+"】在上表头太靠下，导致本聚合指标无法展示，请上移";
								break;
							}
						}
					}
					if (status == '') {
						if (lefts.length==0&&tops.length==0) {
							status = "没有表头分组，无法显示指定分组的聚合指标";
						}
					}
				}
			} else if (fi._fieldType == 'analyse') {
				//analyse:{analyseName:'占比/排名/比上期/比同期',field:'被分析的测度字段',scopeGroups:[空则表示针对全部]},format:'',dataType:'',_parentType:'top/left/field',_fieldType:'group/detail/aggr/analyse',_status:'为空表示正确，不为空是失效的具体信息'
				var fa = aly.getRpxFieldByName(conf,fi.analyse.field);
				if (!fa) {
					status = "本分析指标依赖的聚合指标已删除，导致分析指标失效";	
				} else {
					if (fa.groups != null && fa.groups.length == 0) {
						status = "本分析指标依赖的聚合指标是最终汇总的一个值，无法再分析";
					} else {
						var groups = fa.groups;
						if (fa.groups == null) {
							groups = [];
							for (var z=0; z<conf.lefts.length; z++) {
								groups[groups.length] = conf.lefts[z].name;
							}
							for (var z=0; z<conf.tops.length; z++) {
								groups[groups.length] = conf.tops[z].name;
							}
						}
						if (fi.analyse.scopeGroups == null) fi.analyse.scopeGroups = []; 
						var topGroups = fi.analyse.scopeGroups;
						if (topGroups.length>=groups.length) {
							status = "本“分析指标”的分析范围未覆盖依赖的“聚合指标”的范围";
						} else {
							for (var z=0; z<topGroups.length; z++) {
								if (groups.indexOf(topGroups[z]) == -1) {
									status = "本“分析指标”的分析范围未覆盖依赖的“聚合指标”的范围！";
									break;
								} 
							}
							if (status == '') {
								var lefts=[],tops=[];
								for (var j=0; j<topGroups.length; j++) {
									var fj = aly.getRpxFieldByName(conf,topGroups[j]);
									if (fj == null) {
										status = "本分析指标指定的维度【"+topGroups[j]+"】已被删除，导致本分析指标失效，请重新“编辑”维度";
									} else if (fj._parentType == 'field') {
										status = "本分析指标指定的维度【"+topGroups[j]+"】不在表头，导致本分析指标无法展示";
									} else if (fj._parentType == 'top') {
										tops[tops.length] = [conf.tops.indexOf(fj),j];
									} else if (fj._parentType == 'left') {
										lefts[lefts.length] = [conf.lefts.indexOf(fj),j];
									}
									if (status != '') break;
								}
								if (status == '') {
									for (var j=0; j<lefts.length; j++) {
										if (lefts[j][0]>=lefts.length) {
											status = "本分析指标指定的维度【"+topGroups[lefts[j][1]]+"】在左表头太靠后，导致本分析指标无法展示，请前移";
											break;
										}
									}						
								}
								if (status == '') {
									for (var j=0; j<tops.length; j++) {
										if (tops[j][0]>=tops.length) {
											status = "本聚合指标指定的维度【"+topGroups[tops[j][1]]+"】在上表头太靠下，导致本聚合指标无法展示，请上移";
											break;
										}
									}
								}
							}
						}
					}
				}
			}
			fi._status = status;
		}
	}
	,refresh : function(noCalc, noRefreshDialog) {
		
		//alert(1);
		//items/reports/reportConf/reportDiv
//		if (areas == "" || !areas) areas = "items;reports;reportConf";
		
		var conf = aly.getCurrRpx();
		aly.checkConf(conf);
		var reportConf = $("#analyseConf");
		//reportConf.css("visibility","hidden").css("opacity",0);
		var t2 = $('<table border=0 style="border:0;border-collapse:collapse;border:0px;margin:0px 0 10px 10px;" cellspacing=0 cellpadding=0></table>');
		var t3 = $('<table id="reportConfTable" border=0 style="border:0;border-collapse:collapse;border:0px;" cellspacing=0 cellpadding=0></table>');
		reportConf.html("").append(t3);
		t3.append('<tr style="border:1px solid lightgray;"><td style="width:180px;"></td><td style=""></td><td></td></tr>');
		var t3tds = t3.find('td');
		t3tds.css({"vertical-align":"top",'background-color':'#FFFFFF'});
		var confsDiv = $("<div style='margin-left: 10px;'></div>");
		var confsTitle = $("<div style='border-right:1px solid #E4E4E4;padding:5px;'><div style='font-weight:bold;color:#333333;float:left;padding:5px 20px 5px 0;'>报表列表</div></div>");
		confsDiv.append(confsTitle);
		for (var i=rqAnalyse.rpxs.length-1; i>=0; i--) {
			var confi = rqAnalyse.rpxs[i];
			if (confi.autoCalc != 0) confi.autoCalc = 1;
			var sty = "border-right:1px solid #E4E4E4;";
			if (rqAnalyse.currRpx == confi.name) sty = "border-top:1px solid #E4E4E4;border-bottom:1px solid #E4E4E4;border-left:1px solid #E4E4E4;";
			confsDiv.append("<div style='padding:5px;cursor:pointer;"+sty+"' confName='"+confi.name+"'><img style='vertical-align:-2px;cursor: pointer;' lock=1 src='"+contextPath+(guideConf.guideDir+(confi.autoCalc==1?"/img/guide/17.png":"/img/guide/18.png"))+"'><span style='padding:0 20px 0 5px;vertical-align:1px;'>"+confi.name+"</span><img modify=1 style='vertical-align:-2px;cursor:pointer;margin:0 5px;' src='"+contextPath+guideConf.guideDir+"/img/guide/31.png'><img style='vertical-align:-2px;cursor:pointer;margin:0 5px;' del=1 src='"+contextPath+guideConf.guideDir+"/img/guide/13.png'></div>")
		}
		if (rqAnalyse.rpxs.length == 0) {
			confsDiv.append("<div style='font-size:14px;padding:5px;border-right:1px solid #E4E4E4;'>请创建新的报表</div>");
		}
		confsDiv.find('img[lock=1]').click(function(){
			var cn = $(this).parent().attr('confName');
			var thisConf = aly.getRpx(cn);
			thisConf.autoCalc = thisConf.autoCalc==1?0:1;
			//$(this).attr('src',contextPath+(thisConf.autoCalc==1?"/dl/img/guide/17.png":"/dl/img/guide/18.png"));
			//if (thisConf.autoCalc == 1) {
		    	rqAnalyse.currRpx = cn;
				aly.refresh();
			//}
		});
		confsDiv.find('span').click(function(){
			var cn = $(this).parent().attr('confName');
			//var conf = aly.getRpx(cn);
	    	rqAnalyse.currRpx = cn;
			aly.refresh(true);
		});
		confsDiv.find('img[del=1]').click(function(){
			var cn = $(this).parent().attr('confName');
			rqAnalyse.rpxs.remove(aly.getRpx(cn));
			if (rqAnalyse.currRpx == cn) {
				rqAnalyse.currRpx = '';
			}		
			var reports = aly.cache.reports;
			for (var i=0; i<reports.length; i++) {
				if (reports[i].name == cn) {
					reports[i].dlg.close();
					reports[i].dlg.DOM.wrap.remove();
					reports.remove(reports[i]);
					break;
				}
			}
			aly.refresh();
		});
		confsDiv.find('img[modify=1]').click(function(){
			var cn = $(this).parent().attr('confName');
			zIndexBak = artDialog.defaults.zIndex;
			var dlg = art.dialog({
				id : dialogCount++,
				title : '修改报表名称',
			    content: '<div style="margin:30px;"><input type="text" id="modifyNameTxt" value="'+cn+'"></div>'
			    ,ok : function() {
					var n = $.trim($('#modifyNameTxt').val());
			    	if (n == '') {
			    		alert("名称不能为空");
			    		return false;
			    	}
			    	//$(t2tds[0]).find('div[confName="'+cn+'"]').html(n);
			    	if (cn == n) return true;
			    	if (aly.getRpx(n)) {
			    		alert("报表名称已存在");
			    		return false;
			    	}
			    	aly.getRpx(cn).name = n;
			    	rqAnalyse.currRpx = n;
					var reports = aly.cache.reports;
					for (var i=0; i<reports.length; i++) {
						if (reports[i].name == cn) {
							//reports[i].dlg.title(n);
							//reports[i].name = n;
							reports[i].dlg.close();
							reports[i].dlg.DOM.wrap.remove();
							reports.remove(reports[i]);
							break;
						}
					}
					artDialog.defaults.zIndex = zIndexBak;
			    	setTimeout('aly.refresh()',1);
			    	return true;
			    }
	 		    ,cancel : function() {
			    	artDialog.defaults.zIndex = zIndexBak;
			    	return true;
			    }
			    ,okVal : '确定'
			    ,cancelVal : '取消'
			    ,lock : true
			    ,duration : 0
			    ,width : '200px'
				,height : '80px'
				,opacity : 0.1
				,padding : '2px 2px'
				,zIndex : 41000
			});
		});
		$(t3tds[0]).append(confsDiv);
		var addReport = $('<div style="margin-right:10px;color:#FFFFFF;background-color:#64CE67;padding:5px;float:right;cursor:pointer;">添加报表</div>');
		addReport.click(function(){
			var cn = "报表名称";
			var count = 1;
			while (aly.getRpx(cn) != null) {
				cn = "报表名称"+count;
				count++;
			}
			cn = '';
			zIndexBak = artDialog.defaults.zIndex;
			var dlg = art.dialog({
				id : dialogCount++,
				title : '添加报表',
			    content: '<div style="margin:0 0 0 30px;"><span id="addReportDs"></span></div>'
					+'<div style="margin:10px;"><input type="text" id="addConfName" placeholder="报表名称" style="width:260px;margin:10px 0 0 20px;height:30px;" value="'+cn+'"></div>'
			    	+'<div style="margin:0 10px;display:none;"><input type="checkbox" id="addReportChk" style="vertical-align:-2px;">使用报表模板</div>'
			    	+'<div style="margin:0 0 0 30px;display:none;"><span id="addReportSpan"></span></div>'
			    	
			    ,ok : function() {
					var dataSet = selDom2.val();

					var n = $.trim($('#addConfName').val());
			    	if (n == '') {
			    		alert("名称不能为空");
			    		return false;
			    	}
			    	
			    	if (aly.getRpx(n)) {
			    		alert("报表名称已存在");
			    		return false;
			    	}
			    	
			    	var type = 1;
			    	
			    	if ($('#addReportChk')[0].checked && selDom1.val() != '') {
			    		type = 2;
			    	} 
			    	//var conff = {type:type,name:n,reportId:'r'+new Date().getTime(),show:1,template:selDom1.val(),lefts:[],tops:[],fields:[],wheres:[],isRowData:1};
					var conff = 		{
						name:n
						,dataSet:dataSet
						//,dataSetLevel:'none/calc/where/group/having/order'
						,_hasAggr:0//'0/1'
						,_status:''//'为空表示正确，不为空是失效的具体信息'
						,type:1//1自定义分析报表/2模板报表
						,dialog:{
							open:1//0/1
							,top:100+Math.random()*100
							,left:100+Math.random()*200
							,width:500
							,height:400
						}
						,reportId:"rid"+new Date().getTime()
						,structType:1//:单条记录，全是统计字段/2:明细报表/3:分组及交叉报表
						,template:''
						,autoCalc:1//0/1
						,isRowData:1//0/1
						,lefts:[
							/*
							name:''
							,src:'字段信息'
							,srcName:''//原始字段名称
							,dataType:''
							,aggr:''
							,use:1
							,order:0无序/1升序/2降序
							,groups:[lefts,tops里的分组，空分组表示整体聚合]/null表示随分组自动聚合
							,analyse:{//指标字段
								analyseName:'占比/排名/比上期/比同期'
								,field:'被分析的测度字段'
								,scopeGroups:[空则表示针对全部]
							}
							,where:{conf:{},exp:"",disp:""}
							,having:{conf:{},exp:"",disp:""}
							,format:''
							,_finalType:''
							,_parentType:'top/left/field'
							,_fieldType:'group/detail/aggr/analyse'
							,_status:'为空表示正确，不为空是失效的具体信息'
							*/
						]
						,tops:[]
						,fields:[]
						,where:{conf:[],exp:"",disp:""}
						,calcs:[]
					};

					if (type == 2) {
						var desc = existRpxDisc[existRpx.indexOf(selDom1.val())];
						for (var z=0; z<desc.split(";").length; z++) conff.fields[z] = null;
					}
					rqAnalyse.rpxs.push(conff);
					rqAnalyse.currRpx = n;
			    	artDialog.defaults.zIndex = zIndexBak;
			    	aly.refresh();
			    }
			    ,cancel : function() {
			    	artDialog.defaults.zIndex = zIndexBak;
			    	return true;
			    }
			    ,okVal : '确定'
			    ,cancelVal : '取消'
			    ,lock : true
			    ,duration : 0
			    ,width : '330px'
				,height : '150px'
				,opacity : 0.1
				,padding : '2px 2px'
				,zIndex : 41000
			});
			
			var selDom1 = getSelectDom(existRpx.length==0?[""]:existRpx, existRpx.length==0?["服务器没有报表模板"]:existRpx,"" );
			selDom1.attr('disabled',true).css({'background-color':'#41455A','border':'0','color':'#bbb','padding':'4px','margin-top':'4px','width':'260px','height':'28px'}).attr('title','').change(function(){
			});
			$('#addReportSpan').append(selDom1);
			$('#addReportChk').change(function(){
				selDom1.attr('disabled',(this.checked?false:true));
			});

			var ds = [];
			for (var i=0; i<rqAnalyse.dataSets.length; i++)
			{
				ds[i] = rqAnalyse.dataSets[i].name;
			}
			var selDom2 = getSelectDom(ds, ds,"");
			selDom2.css({'background-color':'#41455A','border':'0','color':'#bbb','padding':'4px','margin-top':'4px','width':'260px','height':'28px'}).attr('title','').change(function(){
			});
			$('#addReportDs').append(selDom2);
			
		});
			
		$(confsTitle).append(addReport).append('<div style="clear:both;"></div>');
		$(t3tds[2]).css('border-right','1px solid #E4E4E4').append(t2);
		if (conf == null) return; 
		
		t2.append('<tr><td style="padding:5px 10px 0;"></td></tr><tr><td style="padding-top:5px;"></td></tr><tr><td></td></tr>');
		var t2tds = t2.find('td');
		t2tds.css({"vertical-align":"top"});
		
		var aggrs = $("<div id='aggrs' style='padding: 2px 0 2px 5px;background-color:#F8F8F8;border:1px solid #E4E4E4;'></div>");
		var items = $("<div id='items' style='overflow:auto;'></div>");
		var contentDiv = "<div id='contentDiv' style='border:0;padding:0px;width:220px;height:150px;overflow:auto;' class='ztree'></div>";
		//$(t2tds[0]).append(aggrs);
		$(t2tds[0]).append(contentDiv);
		var dataSet = aly.getDataSet(conf.dataSet);
		var aggrsDef = [{name:'',title:'原始值'},{name:'sum',title:'求和'},{name:'count',title:'计数'},{name:'avg',title:'平均'},{name:'max',title:'最大'},{name:'min',title:'最小'},{name:'countd',title:'值计数'}];
		if (!rqAnalyse.currAggr) rqAnalyse.currAggr = '';
		for (var i=0; i<aggrsDef.length; i++) {
			var uis = rqAnalyse.currAggr==aggrsDef[i].name?" class='ui-selected'":"";
			aggrs.append("<div"+uis+" style='float:left;cursor:pointer;' aggr='"+aggrsDef[i].name+"'>"+aggrsDef[i].title+"</div>");
		}
		aggrs.find('div').css({"margin":"2px","padding":"3px"}).click(function(){
			aggrs.find('div').each(function(){
				$(this).removeClass('ui-selected');
			});
			
			var ts = $(this);
			ts.addClass('ui-selected');
			rqAnalyse.currAggr = $(this).attr('aggr');
		}).hover(function(){
			$(this).addClass('ui-selected');
		},function(){
			if (rqAnalyse.currAggr != $(this).attr('aggr'))
			{
				$(this).removeClass('ui-selected');
			}
		});
		
		aggrs.append('<div style="clear:both;"></div>');
		//aggrs.selectable();
		
		$(t2tds[0]).append(items);
		/*
		for (var i=0; i<rqAnalyse.items.length; i++) {
			var item = rqAnalyse.items[i];
			if (item.type > 2) continue;
			var itemDiv = $("<div style='padding:3px 5px;border:1px solid #E4E4E4;border-top:0;' id='"+item.id+"'></div>");
			items.append(itemDiv);
			var item0 = $("<div iType=1 itemId='"+item.id+"' style='margin:0 5px;width:80px;'>"+item.name+"</div>");
			itemDiv.append('<img src="'+contextPath+guideConf.guideDir+'/img/guide/27.png" style="float:left;">');
			itemDiv.append(item0);
			if (item.type == 2) {
				item0.css('width','64px');
				var orderImg = $('<img confItemId="'+item.id+'" style="float:left;vertical-align:-3px;cursor:pointer;margin:0px;" src="'+contextPath+guideConf.guideDir+'/img/guide/21.png">');
				itemDiv.append(orderImg);
				orderImg.click(function(){
					aly.calcField.init($(this).attr('confItemId'));
				}).powerFloat({
					target : $("#calcFieldFloat")
					,eventType:'click'
					,zIndex:50000
				});
			}
			item0.css({"float":"left"});
			//var aggrs = raqDt.getAggr(item.dataType);
			//for (var j=0; j<aggrs.length; j++) {
			//	var itemj = $("<div iType=2 style='' parentId='"+item.id+"' aggr='"+aggrs[j]+"'>"+raqDt.getAggrName(aggrs[j])+"</div>");
			//	itemDiv.append(itemj);
			//	itemj.css({"float":"left","margin":"2px","padding":"2px"});
			//}
			var item5 = null;
			for (var j=0; j<conf.wheres.length; j++) {
				var itemj = aly.getItem(conf.wheres[j].item);
				if (itemj.type == 5 && itemj.parentId == item.id) {
					item5 = itemj;
					break;
				}
			}
			if (item5 == null) {
				var str = "筛选数据";//JSON.stringify(item.datas);
				if (str) {
					if (str.length>20) str = str.substring(0,20)+"...";
					var itemiDiv = $("<div iType=4 parentId='"+item.id+"' style='margin:0px 5px;float:left;color:#666666;'>&nbsp;<span>"+str+"</span></div>");
					itemDiv.append(itemiDiv);
				}
			} else {
				if (itemj.parentId != item.id) continue;
				var str = JSON.stringify(itemj.content.disp);
				if (str.length>20) str = str.substring(0,20)+"...";
				var itemjDiv = $("<div iType=3 itemId='"+itemj.id+"' parentId='"+item.id+"' style='margin:2px 10px;float:left;'><span>数据范围&nbsp;:&nbsp;"+str+"</span></div>");
				itemDiv.append(itemjDiv);
			}
			itemDiv.append("<div style='clear:both'></div>");
		}
		var wid = -1;
		for (var j=0; j<conf.wheres.length; j++) {
			var itemj = aly.getItem(conf.wheres[j].item);
			if (itemj.type == 4){
				wid = itemj.id;
				break;
			}
		}
		var str = '<img src="'+contextPath+guideConf.guideDir+'/img/guide/9.png" style="vertical-align:-5px;margin:1px 4px 1px 0px;cursor:pointer;width:18px;height:18px;">';
		var addCalcDiv = $("<div style='padding:3px 5px;border:1px solid #E4E4E4;border-top:0;cursor:pointer;' id='addCalcBut'>"+str+"添加计算字段</div><div style='clear:both;'></div>");
		items.append(addCalcDiv);
		$('#addCalcBut').click(function(){
			aly.editCalcField(null, function(){
				aly.refresh();
			});
		});


		str = '<img src="'+contextPath+guideConf.guideDir+'/img/guide/7.png" style="vertical-align:-4px;margin:1px 5px 1px 1px;cursor:pointer;">';
		var wItem = aly.getItem(wid);	
		var whereDisp = whereUtils.getDisp(wItem.content);
		var clr = "color:#666666;";
		if (whereDisp != '') {
			str += whereDisp;
			clr = '';
		}
		else str += "复杂筛选条件";	
		var whereDiv = $("<div style='"+clr+"padding:3px 5px;border:1px solid #E4E4E4;border-top:0;cursor:pointer;' id='whereBut'>"+str+"</div><div style='clear:both;'></div>");
		items.append(whereDiv);
		$('#whereBut').click(function(){
			var filter1 = whereUtils.getExp(wItem.content,"",3,2);
			var saveFunc = function () {
				var disp = whereUtils.getDisp(cache.where.wheres);
				if (disp == '') return false;
				wItem.content = cache.where.wheres;
				var filter = whereUtils.getExp(wItem.content,"",3,2);
				if (filter != filter1) {
					setTimeout("aly.refresh();",1);
				}
				artDialog.defaults.zIndex = zIndexBak;
				return true;
			 };
			 var clearFunc = function () {
				wItem.content = [];
				var filter = whereUtils.getExp(wItem.content,"",3,2);
				if (filter != filter1) {
					setTimeout("aly.refresh();",1);
				}
				artDialog.defaults.zIndex = zIndexBak;
				return true;
			}
			editReportWhere(wItem,saveFunc,clearFunc);
		});
		*/
		items.css('height','');
		if (items.height()>350) items.css('height','350px');
		
		var div0 = null;
		var div1 = null;
		var div2 = null;
		var div3 = null;
		var divs = [];
		var table = null;
		if (conf.type == 1) { //自定义报表
			/*
			$(t2tds[1])
				.append("<div style='float:left;font-weight:bold;padding-top:5px;'>设计报表</div>")
				.append("<div isRowData=1 style='color:#FFFFFF;background-color:#64CE67;padding:5px;float:right;cursor:pointer;margin-left:30px;'>"+(conf.isRowData==0?"纵向显示数据":"横向显示数据")+"</div>")
				.append('<div style="clear:both;"></div>');
			$(t2tds[1]).find('div[isRowData]').click(function(){
				conf.isRowData = conf.isRowData==0?1:0;
				aly.refresh();
				$(t2tds[1]).find('div[isRowData]').html(conf.isRowData==0?"纵向显示数据":"横向显示数据");
			});
			*/

			var whereDisp = whereUtils.getDisp(conf.where.conf);
			if (whereDisp == '') whereDisp = "复杂条件";
			if (whereDisp.length>20) whereDisp = whereDisp.substring(0,20)+"...";
			var whereBut = $("<div style='cursor:pointer;padding-top:5px;'>"+whereDisp+"</div>");
			$(t2tds[1]).append(whereBut)
			whereBut.click(function(){
				var filter1 = conf.where.exp;
				var saveFunc = function () {
					var disp = whereUtils.getDisp(cache.where.wheres);
					if (disp == '') return false;
					conf.where.conf = cache.where.wheres;
					var filter = whereUtils.getExp(conf.where.conf, "T1.", 1);
					conf.where.exp = filter;
					conf.where.disp = disp;
					if (filter != filter1) {
						setTimeout("aly.refresh();",1);
					}
					artDialog.defaults.zIndex = zIndexBak;
					return true;
				 };
				 var clearFunc = function () {
					conf.where.conf = [];
					var filter = whereUtils.getExp(conf.where.conf, "T1.", 1);
					var disp = whereUtils.getDisp(conf.where.conf);
					conf.where.exp = filter;
					conf.where.disp = disp;
					if (filter != filter1) {
						setTimeout("aly.refresh();",1);
					}
					artDialog.defaults.zIndex = zIndexBak;
					return true;
				}

				var fields = [];
				byInfosUtil._getFields(aly.getDataSet(conf.dataSet).tableName, fields, 0, null, null,false);
				for (var i=0; i<fields.length; i++) fields[i] = transWhereInfo(fields[i],null,false);
				var initField = fields[0];

				whereUtils.openWhereDialog(saveFunc,clearFunc);
				whereUtils.refresh(fields, initField, JSON.parse(JSON.stringify(conf.where.conf)));
			});

			table = $('<table border=0 style="border:0;border-collapse:collapse;border:0px;width:100%;" cellspacing=0 cellpadding=0></table>');
			var tbody = $('<tbody>'
							+'<tr>'
								+'<td style="border:1px solid #E4E4E4;width:50%;" colspan=2 rowspan=2><div cType=1>&nbsp;</div></td>'
								+'<td style="border:1px solid #E4E4E4;border-bottom:0;"><div cType=2 style="width:100%;"></div></td>'
							+'</tr>'
							+'<tr>'
								+'<td style="border:1px solid #E4E4E4;border-top:0;height:20px;text-align: center;"></td>'
							+'</tr>'
							+'<tr>'
								+'<td style="border:1px solid #E4E4E4;border-right:0;"><div cType=3 style="width:100%;height:100%;"></div></td>'
								+'<td style="border:1px solid #E4E4E4;width:12px;border-left:0;text-align: center;vertical-align: middle;"></td>'
								+'<td style="border:1px solid #E4E4E4;"><div cType=4></div></td>'
							+'</tr>'
						+'</tbody>');
			table.append(tbody);
			$(t2tds[2]).css('padding','10px 10px 10px 0').append(table);
			
			var tds = tbody.find('td');
			div0 = $(tds[0]).find('div');
			div1 = $(tds[1]).find('div[cType]');
			div2 = $(tds[3]).find('div[cType]');
			div3 = $(tds[5]).find('div[cType]');
			var changeRowData = function() {
				//$(t2tds[1]).find('div[isRowData]').html(conf.isRowData==0?"纵向显示数据":"横向显示数据");
			}
			if (conf.fields.length>1){
				var rowDataBut = conf.isRowData==0?$(tds[4]):$(tds[2]);
				rowDataBut.css('background-color','#E0E0E0').css('cursor','pointer').html("指标标题").click(function(){
					conf.isRowData = conf.isRowData==0?1:0;
					aly.refresh();
				});
			}
			
			
			tbody.find("div").css({width:'100%',height:'100%'});
			for (var i=0; i<conf.tops.length; i++) {
				var topi = conf.tops[i];
				var divi = $("<div cfName='"+topi.name+"' iType=5 idx='"+i+"'>"+topi.name+"</div>");
				div1.append(divi);
				var orderImg = $('<img confItemName="'+topi.name+'" style="vertical-align:-3px;cursor:pointer;margin:0px;" src="'+contextPath+guideConf.guideDir+'/img/guide/21.png">');
				divi.append(orderImg);
			}
			//if (conf.tops.length == 0) 
				div1.append("<div id='confHints' style='height:18px;width:100%;margin:3px;padding:3px;color:lightgray'>上表头</div>");
				div1.append("<div id='placeHolders' style='height:18px;width:40px;margin:3px;padding:3px;border:1px solid lightgray;display:none;'></div>");
			div1.css({'min-height':'20px', 'min-width':'40px'}).find('#confHints').css('display',conf.tops.length == 0?'block':'none');
			for (var i=0; i<conf.lefts.length; i++) {
				var lefti = conf.lefts[i];
				var divi = $("<div cfName='"+lefti.name+"' iType=6 idx='"+i+"'>"+lefti.name+"</div>");
				div2.append(divi);
				var orderImg = $('<img confItemName="'+lefti.name+'" style="vertical-align:-3px;cursor:pointer;margin:0px;" src="'+contextPath+guideConf.guideDir+'/img/guide/21.png">');
				divi.append(orderImg);
			}
			//if (conf.lefts.length == 0) 
				div2.append("<div id='confHints' style='height:100%;width:40px;margin:3px;padding:3px;color:lightgray;'>左表头</div>");
				div2.append("<div id='placeHolders' style='height:18px;width:40px;margin:3px;padding:3px;border:1px solid lightgray;display:none;'></div>");
			div2.css({'min-height':'20px', 'min-width':'40px'}).find('#confHints').css('display',conf.lefts.length == 0?'block':'none');
			for (var i=0; i<conf.fields.length; i++) {
				var fieldi = conf.fields[i];
				if (!fieldi._status) fieldi._status = '';
				var bc = fieldi._fieldType=='aggr'?'#DDEBF9':(fieldi._fieldType=='analyse'?'#42B06A':'');
				var color = fieldi._status == ''?'':'gray';
				var divi = $("<div title='"+fieldi._status+"' style='color:"+color+";background-color:"+bc+";' cfName='"+fieldi.name+"' iType=7 idx='"+i+"'>"+fieldi.name+"</div>");
				div3.append(divi);
				var orderImg = $('<img confItemName="'+fieldi.name+'" style="vertical-align:-3px;cursor:pointer;margin:0px;" src="'+contextPath+guideConf.guideDir+'/img/guide/21.png">');
				divi.append(orderImg);
			}
			table.find('img[confItemName]').click(function(){
				aly.confField.init($(this).attr('confItemName'));
			}).powerFloat({
				target : $("#confFieldFloat")
				,eventType:'click'
				,zIndex:50000
			});
			//if (conf.fields.length == 0) 
				div3.append("<div id='confHints' style='margin:3px;padding:3px;color:lightgray'>指标数据区</div>");
				div3.append("<div id='placeHolders' style='height:18px;width:40px;margin:3px;padding:3px;border:1px solid lightgray;display:none;'></div>");
			div3.find('#confHints').css('display',conf.fields.length == 0?'block':'none');
			if (conf.isRowData === undefined) conf.isRowData = 1;
			var div567s = table.find('div[iType=5],div[iType=6],div[iType=7]');
			div567s.css({margin:"3px",padding:"3px",cursor:"move"}).click(function(){
				//var h = $(this).attr("cfName");
				//aly.editConfItem(h);
			});
			var div5s = table.find('div[iType=5]');
			var div6s = table.find('div[iType=6]');
			//div6s.css({float:'left'});
			//div2.css("clear","both");
			div2.append('<div style="clear:left;"></div>');
			var div7s = table.find('div[iType=7]');
			var addCalcBut = $('<img src="'+contextPath+guideConf.guideDir+'/img/guide/9.png" style="cursor:pointer;margin:4px 2px;" title="添加分析指标">');
			div3.append(addCalcBut);
			if (conf.isRowData == 1) {
				//div7s.css({float:'left'});
				//addCalcBut.css({float:'left'});
				//div3.find("#confHints").css({float:'left'});
				//div3.find("#placeHolders").css({float:'left'});
				//div3.append('<div style="clear:left;"></div>');
			}
			div3.css('width','100%');
			div3.css('height','100%');
			//if (div3.height()>80) div3.css('height','80px');
			if (div3.width()>400) div3.css('width','400px');

			addCalcBut.click(function(){
				aly.editConfItem();
			});
		} else {
			$(t2tds[1])
				.append("<div style='float:left;font-weight:bold;padding:5px 20px 5px 0;'>关联数据</div>")
				.append("<div isRowData=1 style='float:right;margin:3px 0 0 20px;cursor:pointer;' id='allReportStyles'></div>")
				.append('<div style="clear:both;"></div>');
			var styles = getSelectDom(existRpx.length==0?[""]:existRpx, existRpx.length==0?["服务器没有模板"]:existRpx,"" );
			styles.css({'background-color':'#41455A','border':'0','color':'#bbb','padding':'1px','margin-top':'0','height':'22px'}).attr('title','').change(function(){
				var ni = $(this).val();
				var desc1 = existRpxDisc[existRpx.indexOf(ni)];;
				conf.template = ni;
				conf.fields = [];
				for (var i=0; i<desc1.split(";").length; i++) conf.fields[i] = null;
				aly.refresh();
			});
			styles.val(conf.template);
			$('#allReportStyles').append(styles);
			var desc = existRpxDisc[existRpx.indexOf(conf.template)];
			currDesc = desc.split(";");	

			table = $('<table border=0 style="width:100%;border:0;border-collapse:collapse;border:0px;margin:10px 0;" cellspacing=0 cellpadding=0></table>');
			var tbody = $('<tbody></tbody>');
			table.append(tbody);
			$(t2tds[2]).append(table);
			for (var i=0; i<currDesc.length; i++) {
				var fi = "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
				if (conf.fields[i] != null) fi = conf.fields[i].name;
				var macroName = currDesc[i];
				if (macroName.indexOf("(")>=0) macroName = macroName.substring(0,macroName.indexOf("("));
				else if (macroName.indexOf(":")>=0) macroName = macroName.substring(0,macroName.indexOf(":"));
				//.replaceAll(":number","").replaceAll(":string","").replaceAll(":date","");
				var tri = $('<tr><td>'+macroName+'</td><td><div style="width:100%;height:100%;" cType=6 macroName="'+macroName+'" idx='+i+'>'+fi+'</div></td></tr>');
				tbody.append(tri);
				divs[i] = tri.find('div');
			}
			tbody.find("td").css('padding','3px').css('border','1px solid #E4E4E4');
		}

		var changeFunc = function( event, ui ) {
			var container = ui.placeholder.parent();
			var cType = container.attr('cType');
			div1.find('#confHints').css("display",div1.find("div[iType=5]").length-div1.find('.ui-sortable-helper').length>0?"none":"block");
			div2.find('#confHints').css("display",div2.find("div[iType=6]").length-div2.find('.ui-sortable-helper').length>0?"none":"block");
			div3.find('#confHints').css("display",div3.find("div[iType=7]").length-div3.find('.ui-sortable-helper').length>0?"none":"block");

			if (ui.item.attr("iType") == 7) {
				var fieldi = conf.fields[ui.item.attr("idx")];
				if (fieldi._fieldType == 'analyse' && cType != 4) {
					ui.placeholder.css('display',"none");
					return;
				}
			}
			
			if (conf.type == 1) {
				ui.helper.css('width','').css('height','17px');
				div1.parent().attr('sel',0).css("background-color","");
				div2.parent().attr('sel',0).css("background-color","");
				div3.parent().attr('sel',0).css("background-color","");
				//console.log("----1");
				
				ui.placeholder.html('&nbsp;').css("visibility","visible").css({'display':"block",height:'',padding:"2px",margin:"3px","background-color":"",border:'1px solid gray'});
				//alert (ui.helper.css('width'));
				ui.placeholder.css('width',ui.helper.width()+"px");
				if ((cType == 4 && conf.isRowData == 1) || cType == 3) ui.placeholder.css("float","left");
				else ui.placeholder.css("float","");
				container.find('#confHints').css('display','none');//.css("visibility","hidden");
				container.parent().attr('sel',1).css("background-color","#FFFF88");
			} else {
				for (var i=0; i<divs.length; i++) {
					divs[i].parent().attr('sel',0).css("background-color","");
				}
				
				ui.placeholder.html('&nbsp;').css("visibility","visible").css({'display':"block",height:'',padding:"2px",float:"",margin:"3px","background-color":"",border:'1px solid gray'});
				//alert (ui.helper.css('width'));
				ui.placeholder.css('width',ui.helper.width()+"px");
				//if ((cType == 4 && conf.isRowData == 1) || cType == 3) ui.placeholder.css("float","left");
				//ui.placeholder.css("float","");
				//div1.find('#confHints').css("visibility","visible");
				//div2.find('#confHints').css("visibility","visible");
				//div3.find('#confHints').css("visibility","visible");
				//container.find('#confHints').css("visibility","hidden");
				container.parent().attr('sel',1).css("background-color","#FFFF88");
			}
		}
		
		var confOverFunc = function(event, ui) {
			//alert(1);
			if (ui.placeholder.css('display') == 'none') {
				//alert(1);
				aly.refresh(true,true);
				return;
			}
			if (table == null) return;
			var confItems = table.find('div[iType]');
			var newTops = [];
			var newLefts = [];
			var newFields = [];
			//console.log("confOverFunc");
			for (var i=0; i<confItems.length; i++) {
				var ii = $(confItems[i]);
				var iType = ii.attr("iType");
				var idx = ii.attr("idx");
				var parentId = ii.attr("parentId");
				var aggr = ii.attr("aggr");
				var obj = null;
				if (iType == 5) obj = conf.tops[idx];
				else if (iType == 6) obj = conf.lefts[idx];
				else if (iType == 7) obj = conf.fields[idx];
				
				var p = null;
				if (ii.parent()[0] == div1[0]) {
					if (iType==1 || iType==5 || iType==6 || iType==7) p = newTops;
					else p = newFields;
				}
				if (ii.parent()[0] == div2[0]) {
					if (iType==1 || iType==5 || iType==6 || iType==7) p = newLefts;
					else p = newFields;
				}
				if (ii.parent()[0] == div3[0]) {
					p = newFields;
				}
				if (p != null) p.push(obj);
			}
			conf.tops = newTops;
			conf.lefts = newLefts;
			conf.fields = newFields;
			setTimeout("aly.refresh()",1);
		}
		
		items.find('div[iType=1]').css({"cursor":"move"}).draggable({
			//revert:true
			//items: '> tr',
			//forcePlaceholderSize: true,
			connectToSortable: "div[cType]",
			appendTo:'body',
			helper: function(e) {
				var div = $(this);
			    //var originals = tr.children();
				//alert(div.attr("iType"));
				var iType = div.attr("iType");
				var item = null;
				var str = "";
				if (iType == 1) {
					var item = aly.getItem(div.attr('itemId'));
					var aggr = '';
					$('#aggrs').find('div').each(function(){
						if($(this).hasClass('ui-selected')) aggr = $(this).attr('aggr');
					});
					var ts = $('#aggrs').find('.ui-selected');
					//alert(ts.length);
					ts.css({'background-color':'#64CE67'}).animate({'background-color':'#50A171'},300).animate({'background-color':'#64CE67'},300).animate({'background-color':'#50A171'},300).animate({'background-color':'#64CE67'},300,'',function(){
						ts.css({'background-color':''})
					});
					if (aggr != '') {
						str = raqDt.getAggrName(aggr);
						if (["sum","count","countd"].indexOf(aggr)>=0) str = item.name+str;
						else str = str + item.name;
					} else str = item.name;
				}
			    var helper = $("<div style='margin:3px;padding:3px;background-color:#F8F8F8;'>"+str+"</div>");
			    helper.css("z-index",55555).css("opacity","0.8");
			    //$('body').append(helper);
			    //helper.css("width",helper.width());
			    return helper;
			}
			//,axis:"y"  
			,drag:function(e, ui){
				var iType = $(this).attr("iType");
				ui.helper.css("z-index",55555);
				if (iType == 1 || iType == 2) {
					ui.helper.css("width",ui.helper.width()+"px");
					if (conf.type == 1) {
						if ((div1 != null && div1.parent().attr("sel")==1) || (div2 != null && div2.parent().attr("sel")==1)) return;
						div3.attr("sel",1).parent().css("background-color","#FFFF88");
					} else {
						
					}
				} else if (iType == 3) {
					//divWhere.attr("sel",1).parent().css("background-color","#FFFF88");
				}
			}
			,stop : function(event, ui) {
				var iType = $(this).attr("iType");
				if (div1 != null) div1.attr("sel",0).parent().css("background-color","");
				if (div2 != null) div2.attr("sel",0).parent().css("background-color","");
				if (div3 != null) div3.attr("sel",0).parent().css("background-color","");
				for (var i=0; i<divs.length; i++) {
					divs[i].attr("sel",0).parent().css("background-color","");
				}
				//confOverFunc(event, ui);
			}
			//,stop:confOverFunc
		});
		generateFields([dataSet.tableName],[]);

	    
		$( "div[cType=2],div[cType=3],div[cType=4]" ).sortable({
			connectWith: "div[cType=2],div[cType=3],div[cType=4]"
			,tolerance : "pointer"
			,items : "ul,div[iType]"
		    ,change:changeFunc
		    ,start:changeFunc
		    ,stop:confOverFunc
		});
		
		
	    $( "div[cType=5]" ).droppable({
	        accept: "div[iType=3]",
	        //activeClass: "ui-state-hover",
	        //hoverClass: "ui-state-active",
	        drop: function( event, ui ) {
	    		divWhere.attr("sel",0).parent().css("background-color","");
	    		var iType = ui.draggable.attr('iType');
	    		if (iType == 3) {
	    			var item = aly.getItem(ui.draggable.attr('itemId'));
	    			var p = aly.getItem(ui.draggable.attr('parentId'));
	    			for (var i=0; i<conf.wheres.length; i++) {
	    				var item2 = aly.getItem(conf.wheres[i].item);
	    				if (item2.type == 5) {
			    			var p2 = aly.getItem(item2.parentId);
			    			if (p2.id == p.id) conf.wheres.remove(conf.wheres[i]);
	    				}
	    			}
	    			conf.wheres[conf.wheres.length] = {item:item.id};
	    			setTimeout("aly.refresh()",1);
	    		}
	        }
	    });

	    if (conf.type == 2) {
		    table.find('div[cType=6]').droppable({
		        accept: "div[iType=1]",
		        //activeClass: "ui-state-hover",
		        //hoverClass: "ui-state-active",
		        drop: function(event,ui) {
		    		var itemId = ui.draggable.attr("itemId");
		    		var idx = $(this).attr("idx");
		    		var macroName = $(this).attr("macroName");
		    		//console.log(111);
		    		//console.log(idx);
		    		//console.log(333);
					var aggr = ui.draggable.attr("aggr");
		    		var obj = aly.newConfItem(itemId,aggr,conf);
		    		obj.macroName = macroName;
		    		conf.fields[idx] = obj;
		    		setTimeout("aly.refresh();",1);
		    	}
		    	,over: function(event, ui) {
		    		$( this ).css("background-color","#FFFF88");
		    		//console.log("1" + ui.droppable);
					//console.log("2" + ui.draggable);
		    		
		    	}	
		    	,out: function(event, ui) {
		    		$( this ).css("background-color","");
		    		//console.log("3" + ui.droppable);
					//console.log("4" + ui.draggable);
		        }
		    });

	    }
		
		aly.cache.doms = {div1:div1,div2:div2,div3:div3};
		//if (div1 != null) div1.droppable(bigDrop);

		confsDiv.append('<div style="border-right:1px solid #E4E4E4;height:'+(confsDiv.parent().height()-confsDiv.height())+'px;"></div>');
	    
	    //var ht = $(window).height()-reportConf.height();
	    //if (ht<80) ht = 80;
	    //reportConf.css("top",ht+"px");

		if ($.cookie('reportConfShow') == '0') {
			//reportConf.css({left:0-reportConf.width()+"px"});
		}

		aly.refreshReport(aly.getCurrRpx().name, noCalc, noRefreshDialog);
	    
	}
	,calcField : {
		currItem : null
		,init : function(f) {
			aly.calcField.currItem = f;
		}
		,edit : function() {//
			$.powerFloat.hide();
			aly.editCalcField(aly.calcField.currItem,function(itemId){
				for (var i=0; i<rqAnalyse.rpxs.length; i++) {
					if (!rqAnalyse.rpxs[i].dialog){
						rqAnalyse.rpxs[i].dialog = {open:1,top:100,left:100+100*i,width:500,height:300};
					}
					if (rqAnalyse.rpxs[i].dialog.open == 1) aly.refreshReport(rqAnalyse.rpxs[i].name, false, false);
				}
				aly.refresh(true,true);
			});
		}
		,del : function() {//
			$.powerFloat.hide();
			aly.removeItem(aly.calcField.currItem);
			for (var i=0; i<rqAnalyse.rpxs.length; i++) {
				if (!rqAnalyse.rpxs[i].dialog){
					rqAnalyse.rpxs[i].dialog = {open:1,top:100,left:100+100*i,width:500,height:300};
				}
				if (rqAnalyse.rpxs[i].dialog.open == 1) aly.refreshReport(rqAnalyse.rpxs[i].name, false, false);
			}
			aly.refresh(true,true);
		}
	}
	,confField : {
		currField : null
		,init : function(f) {
			//alert($('#confFieldFloat').find('[seq='+4+']').length);
			aly.confField.currField = f;
			var conf = aly.getCurrRpx();
			var field = aly.getRpxFieldByName(conf,f);
			var buts = $('#confFieldFloat');
			var sets = [[1,2,3,4,5,16,6,7,8],[9,10,11,12,13,14,15,5,16,6,7,8],[5,6,7,8]];
			var set = field._fieldType == 'aggr'?sets[1]:(field._fieldType == 'analyse'?sets[2]:sets[0]);
			for (var i=1; i<=16; i++)
			{
				buts.find('[seq='+i+']').css('display',set.indexOf(i)==-1?'none':'block');
			}
			buts.find('[aggr]').css('visibility','hidden');
			buts.find('[aggr="'+field.aggr+'"]').css('visibility','visible');
			buts.find('[order]').css('visibility','hidden');
			buts.find('[order="'+field.order+'"]').css('visibility','visible');
		}
		,order : function(o){
			var conf = aly.getCurrRpx();
			var field = aly.getRpxFieldByName(conf,aly.confField.currField)
			field.order = o;
			$.powerFloat.hide();
			aly.refresh();
		}
		,edit : function() {//
			$.powerFloat.hide();
			aly.editConfItem(aly.confField.currField);
		}
		,format : function() {
			$.powerFloat.hide();
			var conf = aly.getCurrRpx();
			var field = aly.getRpxFieldByName(conf,aly.confField.currField)
			setFormat(field.format,field.dataType,function(fmt){
				field.format = fmt;
				aly.refresh();
			})
		}
		,del : function() {//
			var confItemName = aly.confField.currField;
			var conf = aly.getCurrRpx();
			for (var i=0; i<conf.tops.length; i++) {
				if (conf.tops[i].name == confItemName) {
					conf.tops.remove(conf.tops[i]);
					$.powerFloat.hide();
					aly.refresh();
					return;
				}
			}
			for (var i=0; i<conf.lefts.length; i++) {
				if (conf.lefts[i].name == confItemName) {
					conf.lefts.remove(conf.lefts[i]);
					$.powerFloat.hide();
					aly.refresh();
					return;
				}
			}
			for (var i=0; i<conf.fields.length; i++) {
				if (conf.fields[i].name == confItemName) {
					conf.fields.remove(conf.fields[i]);
					$.powerFloat.hide();
					aly.refresh();
					return;
				}
			}
		}
		,where : function(){
			$.powerFloat.hide();
			var conf = aly.getCurrRpx();
			//alert(aly.confField.currField);
			var field = aly.getRpxFieldByName(conf,aly.confField.currField);
			//alert(field.name);
		
			var filter1 = field.where.exp;
			var saveFunc = function () {
				var disp = whereUtils.getDisp(cache.where.wheres);
				if (disp == '') return false;
				field.where.conf = cache.where.wheres;
				var filter = whereUtils.getExp(field.where.conf, "T1.", 1);
				field.where.exp = filter;
				field.where.disp = disp;
				if (filter != filter1) {
					setTimeout("aly.refresh();",1);
				}
				artDialog.defaults.zIndex = zIndexBak;
				return true;
			 };
			 var clearFunc = function () {
				field.where.conf = [];
				var filter = whereUtils.getExp(field.where.conf, "T1.", 1);
				var disp = whereUtils.getDisp(field.where.conf);
				field.where.exp = filter;
				field.where.disp = disp;
				if (filter != filter1) {
					setTimeout("aly.refresh();",1);
				}
				artDialog.defaults.zIndex = zIndexBak;
				return true;
			}

			var fields = [transWhereInfo(field.src,null,false)];
			var initField = fields[0];

			whereUtils.openWhereDialog(saveFunc,clearFunc);
			whereUtils.refresh(fields, initField, JSON.parse(JSON.stringify(field.where.conf)));

		}
		,aggr : function(aggr) {
			$.powerFloat.hide();
			var conf = aly.getCurrRpx();
			var field = aly.getRpxFieldByName(conf,aly.confField.currField);
			field.aggr = aggr;
			aly.refresh();
		}
	}
	,editConfItem : function(name){
		var conf = aly.getCurrRpx();
		if (!name) name = '';
		var confField = null;
		var isNew = true;
		//var 
		if (name != '') {
			confField = aly.getRpxFieldByName(conf,name);
			isNew = false;
		} else {
			//aly.getNewConfFieldName(conf,item.name,rd)
			//analyse:{analyseName:'占比/排名/比上期/比同期',field:'被分析的测度字段',scopeGroups:[空则表示针对全部]},format:'',dataType:'',_parentType:'top/left/field',_fieldType:'group/detail/aggr/analyse',_status:'为空表示正确，不为空是失效的具体信息'}
			confField = {name:'',srcItems:[],item:'',use:1,order:0,exp:"",aggrExp:"",macroName:'',groups:null,analyse:{analyseName:'排名',field:'',scopeGroups:[]},format:'',dataType:2,_fieldType:'analyse',_parentType:'field'};
		}

		var aggrs = [];
		for (var i=0; i<conf.fields.length; i++) {
			if (conf.fields[i]._fieldType == 'aggr') {
				aggrs[aggrs.length] = conf.fields[i].name;
			}
		}

		zIndexBak = artDialog.defaults.zIndex;
		var dlg = art.dialog({
			id : dialogCount++,
			title : isNew?'添加分析指标':'编辑',
		    content: '<div style="margin:10px;"><input type="text" id="confItemName" placeholder="指标名称" style="width:210px;height:30px;" value="'+name+'"></div>'
		    	+(confField._fieldType=='aggr'?'<div id="confItemAggrGroup" style="margin:10px;display:none;"></div>':'')
		    	+(confField._fieldType=='analyse'?'<div id="confItemAnalyse" style="margin:10px;display:none;"></div><div id="confItemAggrs" style="margin:10px;display:none;"></div><div id="confItemAnalyseGroups" style="margin:10px;display:none;"></div>':'')
		    ,ok : function() {
				var groups = null;
				var analyseName = '';
				var aggr = '';
				var scopeGroups = [];					
				if (confField._fieldType=='aggr') {
					if ($('#confItemAggrGroup1').val() == 2) {
						var divs = $('#confItemAggrGroup').find('div .ui-selected');
						groups = [];
						for (var i=0; i<divs.length; i++) groups[groups.length] = $(divs[i]).html();
					} 
				} else if (confField._fieldType=='analyse') {
					if (aggrs.length == 0) {
						return true;
					}
					analyseName = $('#confItemAggrs2').val();
					aggr = $('#confItemAggrs1').val();
					var divs = $('#confItemAnalyseGroups').find('div .ui-selected');
					for (var i=0; i<divs.length; i++) scopeGroups[scopeGroups.length] = $(divs[i]).html();
				}
				var n = $.trim($('#confItemName').val());
		    	if (n == '') {
		    		alert("名称不能为空");
		    		return false;
		    	}
		    	if (aly.getRpxFieldByName(conf,n)!=null && n!=confField.name) {
		    		alert("名称已存在");
		    		return false;
		    	}
		    	
				if (confField._fieldType=='aggr') {
					if (groups != null && groups.length>0) {
						var oldGroups = confField.groups;
						confField.groups = groups;
						aly.checkConf(conf);
						if (confField._status != '') {
							alert(confField._status);
							confField.groups = oldGroups;
							confField._status = '';
							return false;
						}
					} else confField.groups = groups;
				} else if (confField._fieldType=='analyse') {
					if (isNew) {
						confField.name = 'tempName';
						conf.fields[conf.fields.length] = confField;
			    	}
					var oldAggr = confField.analyse.field;
					var oldAnalyseName = confField.analyse.analyseName;
					var oldScopeGroups = confField.analyse.scopeGroups;
					confField.analyse.analyseName = analyseName;
					confField.analyse.field = aggr;
					confField.analyse.scopeGroups = scopeGroups;
					aly.checkConf(conf);
					if (confField._status != '') {
						alert(confField._status);
						if (isNew) {
							conf.fields.remove(confField);
						} else {
							confField.analyse.analyseName = oldAnalyseName;
							confField.analyse.field = oldAggr;
							confField.analyse.scopeGroups = oldScopeGroups;
						}
						confField._status = '';
						return false;
					}
				}
				aly.modifyConfFieldName(conf,confField,n);		    	
		    	
		    	artDialog.defaults.zIndex = zIndexBak;
		    	setTimeout(function(){aly.refresh();},1);
		    	return true;
		    }
		    ,cancel : function() {
		    	artDialog.defaults.zIndex = zIndexBak;
		    	return true;
		    }
		    ,okVal : '确定'
		    ,cancelVal : '取消'
		    ,lock : true
		    ,duration : 0
		    ,width : (confField._fieldType=='aggr'?'550px':(confField._fieldType=='analyse'?'550px':'240px'))
			,height : (confField._fieldType=='aggr'?'230px':(confField._fieldType=='analyse'?'300px':'63px'))
			,opacity : 0.1
			,padding : '2px 2px'
			,zIndex : 41000
		});
		if (confField._fieldType=='aggr') {
			var d1 = $('#confItemAggrGroup');
			//TODO 把聚合改为具体的求和、计数等
			var selDom4 = getSelectDom([1,2], ['跟随表头分组聚合','指定分组聚合'],confField.groups==null?1:2);
			selDom4.attr('id','confItemAggrGroup1').css('width','210px').css({'margin':'1px 0','color':'#333333','background-color': '#F8F8F8','border': '1px solid #E4E4E4','padding':'4px'}).attr('title','').change(function(){
				d2.css('display',$(this).val()==1?'none':'block');
			});
			var d2 = $('<div style="display:'+(confField.groups==null?'none':'block')+';margin:0 10px;"></div>');
			d2.append("<div style='color:gray;margin:10px 7px;'>不选择任何分组则全部聚合起来；要选择靠前的分组，这样表格展示的数据才整齐易看</div>");
			var lefts = [];
			//if (conf.lefts.length>0) d2.append("<div>左表头分组</div>"); 
			for (var i=0; i<conf.lefts.length; i++) {
				var ni = conf.lefts[i].name;
				if (confField.groups!=null&&confField.groups.indexOf(ni)>=0) d2.append("<div sel=1>"+ni+"</div>");
				else d2.append("<div seq='l"+i+"' sel=0>"+ni+"</div>");
			}
			var tops = [];
			if (conf.tops.length>0) {
				if (conf.lefts.length>0) d2.append("<div style='font-size:3px;clear:both;'>&nbsp;</div>");
				//d2.append("<div>上表头分组</div>");
			}
			for (var i=0; i<conf.tops.length; i++) {
				var ni = conf.tops[i].name;
				if (confField.groups!=null&&confField.groups.indexOf(ni)>=0) d2.append("<div sel=1>"+ni+"</div>");
				else d2.append("<div seq='t"+i+"' sel=0>"+ni+"</div>");
			}
			
			d2.find('div[sel=1]').addClass('ui-selected');
			d2.find('div[sel]').css('float','left').css('margin','2px').css('padding','5px').css('cursor','pointer');
			//p.append('<div'+((selectDatas.length>0&&selectDatas.indexOf(ss1[i])>=0)?' class="ui-selected"':"")+' style="padding:5px;margin:2px;float:left;" disp="'+(ss2==null?"":ss2[i])+'" value="' + ss1[i] + '">'+disp+'</div>');
			d2.bind("mousedown", function(e) {
				  e.metaKey = true;
			}).selectable({
				filter: "div[sel]"
				,stop: function() {
			    }
			});

			d1.append(selDom4).append(d2).css('display','none');//TODO 16/12/29隐藏掉这个汇总显示的功能
		} else if (confField._fieldType=='analyse') {
			$('#confItemName').css('width','270px');
			var d5 = $('#confItemAnalyse');
			var selDom3 = getSelectDom(['占比','排名','比上期','累积'], ['占比','排名','比上期','累积'], confField.analyse.analyseName);
			selDom3.attr('id','confItemAggrs2').css('width','198px').css({'margin':'1px 0','color':'#333333','background-color': '#F8F8F8','border': '1px solid #E4E4E4','padding':'4px'}).attr('title','').change(function(){
				//changeClassTable();
			});
			d5.css('display','block').append("<span style='font-weight:bold;'>分析方法　：</span>").append(selDom3);

			var d1 = $('#confItemAggrs');
			if (aggrs.length == 0) {
				d1.css('display','block').html("<span style=font-weight:bold;'>被分析数据：</span>没有可被分析的聚合指标");
				return;
			}
			var selDom4 = getSelectDom(aggrs, aggrs, confField.analyse.field);
			selDom4.attr('id','confItemAggrs1').css('width','198px').css({'margin':'1px 0','color':'#333333','background-color': '#F8F8F8','border': '1px solid #E4E4E4','padding':'4px'}).attr('title','').change(function(){
				//changeClassTable();
			});
			d1.css('display','block').append("<span style='font-weight:bold;'>被分析数据：</span>").append(selDom4);
			
			var d3 = $('#confItemAnalyseGroups');
			d3.append('<span style="font-weight:bold;">分析范围　：</span>');
			d3.append("<span style='color:gray;margin:10px 0px;'>选择下面分组作为分析范围，不选择任何分组则针对整体范围的数据进行分析；<span style='margin-left:71px;'>要选择靠前的分组，这样表格展示的数据才整齐易看</span></span>");
			d3.append('<div style="font-size:1px;">&nbsp;</div>');
			var d2 = $('<div style="margin-left:65px;"></div>');
			d3.append(d2);
			var lefts = [];
			//if (conf.lefts.length>0) d2.append("<div>左表头分组</div>"); 
			for (var i=0; i<conf.lefts.length; i++) {
				var ni = conf.lefts[i].name;
				if (confField.analyse.scopeGroups!=null&&confField.analyse.scopeGroups.indexOf(ni)>=0) d2.append("<div sel=1>"+ni+"</div>");
				else d2.append("<div seq='l"+i+"' sel=0>"+ni+"</div>");
			}
			var tops = [];
			if (conf.tops.length>0) {
				if (conf.lefts.length>0) d2.append("<div style='clear:both;'></div>");
				//d2.append("<div>上表头分组</div>");
			}
			for (var i=0; i<conf.tops.length; i++) {
				var ni = conf.tops[i].name;
				if (confField.analyse.scopeGroups!=null&&confField.analyse.scopeGroups.indexOf(ni)>=0) d2.append("<div sel=1>"+ni+"</div>");
				else d2.append("<div seq='t"+i+"' sel=0>"+ni+"</div>");
			}
			
			d2.find('div[sel=1]').addClass('ui-selected');
			d2.find('div[sel]').css('float','left').css('margin','2px').css('padding','5px').css('cursor','pointer');
			//p.append('<div'+((selectDatas.length>0&&selectDatas.indexOf(ss1[i])>=0)?' class="ui-selected"':"")+' style="padding:5px;margin:2px;float:left;" disp="'+(ss2==null?"":ss2[i])+'" value="' + ss1[i] + '">'+disp+'</div>');
			d2.bind("mousedown", function(e) {
				  e.metaKey = true;
			}).selectable({
				filter: "div[sel]"
				,stop: function() {
			    }
			});
			
			d3.css('display','block');
		}
		
	}
	,refreshReport : function(confName, noCalc, noRefreshDialog) {
		if (noRefreshDialog) return;
		var reports = aly.cache.reports;
		for (var i=0; i<rqAnalyse.rpxs.length; i++) {
			var confi = rqAnalyse.rpxs[i];
			if (confName && confi.name != confName) continue;
			var dlg = null;
			for (var j=0; j<reports.length; j++) {
				if (reports[j].name == confi.name) {
					dlg = reports[j].dlg;
				}
			}
			if (!confi.dialog) confi.dialog = {open:1,top:random(200,50),left:random(500,40),width:550,height:300};
			if (dlg == null) {
				dlg = art.dialog({
					id : dialogCount++,
					title : confi.name+"<img confNameLoading='"+confi.name+"' style='vertical-align:-3px;margin-left:4px;visibility:hidden;' src='"+contextPath+guideConf.guideDir+"/js/ztree/css/zTreeStyle/img/loading.gif'/>",
				    content: '<iframe name="'+confi.name+'" confName="'+confi.name+'" style="border:0;width:100%;height:100%;"></iframe>'
				    ,ok : null
				 	,close: function () {
				        this.hide();
				        for (var z=0; z<reports.length; z++) {
				        	if (reports[z].dlg == this) {
				        		var confz = aly.getRpx(reports[z].name);
				        		if (confz == null) break;
				        		confz.dialog.open = 0;
				        		break;
				        	} 
				        }
				        dialogs.remove(this);
				        return false;
				    }
					,button : []
				    ,okVal : ''
				    ,cancelVal : ''
				    ,lock : false
				    //,follow:'#reportDiv'
				    ,duration : 0
				    ,width : confi.dialog.width+'px'
					,height : confi.dialog.height+'px'
					,opacity : 0.1
					,padding : '0'
					,fixed : true
					,top:confi.dialog.top+'px'
					,left:confi.dialog.left+'px'
					//,drag: false
				});
				dlg.DOM.wrap.find('.aui_main').css('padding-top','0');
				dlg.DOM.wrap.find('.aui_content').css('width','100%').css('height','100%');
				
				//dlg.follow('#reportConfTable');
				reports[reports.length] = {dlg:dlg,name:confi.name};
			} else {
				artDialog.defaults.zIndex++;
				dlg.show();
				dlg.DOM.wrap.css('z-index',artDialog.defaults.zIndex);
        		confi.dialog.open = 1;
				
				//alert(wrap.css('z-index'));
			}
			if (dialogs.indexOf(dlg)==-1) dialogs[dialogs.length] = dlg;

			if (confi.autoCalc==1 && !noCalc) aly.queryData(confi);
		}
	}
	,initPage : function(srcDs) {
		rqAnalyse.srcDs = srcDs;
	}
	,editCalcField : function(itemId, callback) {
		var item = null;
		var conf = aly.getCurrRpx();
		if (itemId) item = aly.getItem(itemId);
		//if (itemId == null)
		zIndexBak = artDialog.defaults.zIndex;
		var fs = "";
		for (var i=0; i<rqAnalyse.items.length; i++) {
			var item2 = rqAnalyse.items[i];
			if (item2.type != 1) continue;
			fs += "<div style='float:left;cursor:pointer;padding:3px 10px 3px 0;'>"+item2.name+"</div>";
		}
		fs += "<div style='clear:both;'></div>";
		var dlg = art.dialog({
			id : dialogCount++,
			title : '编辑计算字段',
		    content: '<div style="margin:10px;">名　　称：<input type="text" id="calcFieldName" value="'+(item==null?"":item.name)+'" style="width:120px;"></div>'
		    	+'<div style="margin:10px;">数据类型：<select id="calcFieldType" style="width:120px;">'+raqDt.getDataTypeOptions(2)+'</select></div>'
		    	+'<div style="margin:10px;">表达式　：<input placeholder="集算器表达式，例：金额*(1-折扣)、year(now())-year(生日)" type="text" id="calcFieldExp" value="" style="width:370px;"></div>'
		    	+'<div style="margin:10px;" id="calcFieldSrcs">'+fs+'</div>'
		    ,ok : function() {
				var n = $.trim($('#calcFieldName').val());
		    	if (n == '') {
		    		alert("名称不能为空");
		    		return false;
		    	}
				var e = $.trim($('#calcFieldExp').val());
		    	if (e == '') {
		    		alert("表达式不能为空");
		    		return false;
		    	}
				var t = $.trim($('#calcFieldType').val());
				if (aly.getItemByName(n) && (item != null && item.name != n)) {
					alert("名称已存在");
					return false;
				}
		    	if (item == null) {
					itemId = rqAnalyse.maxId++;
					rqAnalyse.items[rqAnalyse.items.length] = {id:itemId,type:2,dataType:t,parentId:0,name:n,content:e};
		    	} else {
		    		item.name = n;
		    		item.dataType = t;
		    		item.content = e;
				}
		    	artDialog.defaults.zIndex = zIndexBak;
				if (callback) {
					callback(itemId);
					return;
				}
		    	if (item == null) {
					conf.fields.push({name:aly.getNewConfFieldName(conf,n),srcItems:[itemId],item:itemId,use:1,order:0,exp:"itemId0",aggrExp:""});
		    	} else {
		    		aly.getRpxField(conf,item.id).name = n;
		    	}
		    	aly.refreshView();
		    	getPageRows(0);
		    }
		    ,cancel : function() {
		    	artDialog.defaults.zIndex = zIndexBak;
		    	return true;
		    }
		    ,okVal : '确定'
		    ,cancelVal : '取消'
		    ,lock : true
		    ,duration : 0
		    ,width : '530px'
			,height : '200px'
			,opacity : 0.1
			,padding : '2px 2px'
			,zIndex : 41000
		});
		
		if (item != null) {
			$('#calcFieldType').val(item.dataType);
			$('#calcFieldExp').val(item.content);
		}
		$('#calcFieldSrcs').find('div').click(function(){
			$('#calcFieldExp').val($('#calcFieldExp').val()+" "+$(this).html());
		});
	}
	,generateReport : function(conf) {
		if (conf._status != '' && !conf._status){
			aly.checkConf(conf);
		}
		var success = function(data){
			if (data.indexOf('error:')==0) {
				if (data.indexOf('null')>=0) {
					alert('报表已超时失效，请访问查询页面重新查询！');
				} else {
					alert(data.substring(6));
				}
				$('img[confNameLoading="'+conf.name+'"]').css('visibility','hidden');
				$('iframe[confName="'+conf.name+'"]').attr('src', "");
				return;
			}
			
			//if ($('#showResultType').attr('v') == 'right') {
			
			
			$('iframe[confName="'+conf.name+'"]').attr('src', contextPath+guideConf.reportPage+"?reportId="+conf.reportId+"&guideDir="+guideConf.guideDir+"&isOlap=no"+"&confName="+encodeURIComponent(conf.name)+"&finish="+finish);
			return;
			//
			var form = $('#frameForm');
			if (form.length == 0) {
				form = $('<form id="frameForm" method="post" accept-charset="UTF-8"></form>');
				$('body').append(form);					
			}
			form.html('');
			///dl/jsp/showDfxReport.jsp
			var url = contextPath+guideConf.reportPage+"?reportId="+conf.reportId+"&guideDir="+guideConf.guideDir+"&isOlap=no";
			form.attr('action',url);
			//alert($("iframe[name='"+conf.name+"']").length);
			form.attr('target', conf.name);
			form.append('<input type="hidden" name="confName" value="'+conf.name+'">');
			form.append('<input type="hidden" name="finish" value="'+finish+'">');
			form[0].submit();

			//$('iframe[confName="'+conf.name+'"]').attr('src', &confName="+encodeURIComponent(conf.name));
				//currRightShow = 'report';
			//} else window.open(contextPath+showReportPage+"?rid=" + rid+"&isOlap="+isOlap);
		}
		var finish = conf._dataOver;
		
		//conf, field, type:1src/2group/3select/4aggr/5field/6detail, outerOrder 
		aly.exps = function(conf, field, type, outerOrder, aggrCell, leftMain, topMain, currCell) {
			
			if (type == 1 || type == 4 || type == 5) {
				return "ds1."+field.name;
			}
			if (type == 3) {
				return "ds1.select("+field.name+")";
			}
			if (type == 2) {
				var exp = field.name;
				var order = "";
				if (field.order != 0) order = (field.order==1?(";"+exp+":1"):(";"+exp+":-1"));
				else order = ";"+exp+":0";
				exp = "ds1.group(" + exp + order + ")";
				return exp;
			}
			if (type == 6) {
				//if(len(string(ds1.select(联系人姓名)))>20,left(string(ds1.select(联系人姓名)),20)+"...",string(ds1.select(联系人姓名)))
				var exp = field.name;
				return "if(len(string(ds1.select("+exp+")))>20,left(string(ds1.select("+exp+")),20)+\"...\",string(ds1.select("+exp+")))";
			} else if (type == 7) {
				//E4/sum(E4[`0;`0]{})
				if (field.analyse.analyseName == '占比') {
					return aggrCell+"/sum("+aggrCell+"["+leftMain+";"+topMain+"]{})";
				} else if (field.analyse.analyseName == '排名') {
					return "count("+aggrCell+"["+leftMain+";"+topMain+"]{"+aggrCell+">$"+aggrCell+"})+1";
				} else if (field.analyse.analyseName == '比上期') {
					return ""+aggrCell+"/"+aggrCell+"[-1]";
				} else if (field.analyse.analyseName == '累积') {
					return ""+aggrCell+"+"+currCell+"[-1]";
				} else if (field.analyse.analyseName == '同期比') {
					return "";
				} else if (field.analyse.analyseName == '排名') {
					return "";
				} else if (field.analyse.analyseName == '排名') {
					return "";
				}
				
			}
			return exp;
		}
		
		var cellCols = ["","A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z","AA","AB","AC","AD","AE","AF","AG","AH","AI","AJ","AK","AL"];
		var backColors = ['255,255,255','242,248,238','255,255,255','242,248,238','255,255,255','242,248,238','255,255,255','242,248,238','255,255,255','242,248,238','255,255,255','242,248,238','255,255,255','242,248,238','255,255,255','242,248,238','255,255,255','242,248,238'];
		var func3 = function() {
			if (conf._dataCount == 0) {
				$('iframe[confName="'+conf.name+'"]').attr('src', "");
				$('img[confNameLoading="'+conf.name+'"]').css('visibility','hidden');
				return;
			}
			finish = conf._dataOver;
			
			//{rowCount:1,colCount:1,rows:[{row:1,type:'IRowCell定义'}],cols:[{col:1,type:'IColCell定义'}],cells:[{row:1,col:1,row2:1,col2:1,format:'',valueExp:'',value:'',extend:'',leftMain:'左主格',topMain:'上主格'}]}
			var rpt = {rowCount:1,colCount:1,rows:[],cols:[],cells:[]};
			//1：单条记录，全是统计字段； 2：明细报表；3：分组及交叉报表
			var fields = [];
			for (var i=0; i<conf.fields.length; i++) {
				if (conf.fields[i]._status == '') fields[fields.length] = conf.fields[i];
			}
			var ts = "";
			var ls = "";
			if (conf.tops.length==0&&conf.lefts.length==0) {
				if (fields.length==0) {
					alert("没有可展示的维度和指标");
					$('img[confNameLoading="'+conf.name+'"]').css('visibility','hidden');
					return;
				}
				
				var orders = '';
				for (var j=0; j<conf.fields.length; j++) {
					var fieldj = conf.fields[j];
					var exp = aly.exps(conf,fieldj,1);
					if (fieldj.order != 0) {
						if (orders != '') orders += ",";
						orders += exp+":"+(fieldj.order==1?1:-1);
					}
				}

				//,adjustSizeMode:48,textWrap:1,hAlign:208/209/210,color:'',backColor:''
				//map(list(0,2),list("男","女"))
				if (conf.isRowData) {
					rpt.rows[0] = {row:1,type:161};
					for (var i=0; i<fields.length; i++) {
						rpt.cells.push({row:1,col:i+1,row2:1,col2:i+1,format:'',value:fields[i].name,valueExp:'',extend:16,leftMain:'',topMain:'',tip:5,adjustSizeMode:48,textWrap:1,hAlign:209,color:'',backColor:'230,244,255',dispExp:''});
						rpt.cells.push({row:2,col:i+1,row2:2,col2:i+1,format:fields[i].format,value:'',valueExp:aly.exps(conf,fields[i],i==0?3:5,i==0?orders:''),extend:16,leftMain:'',topMain:'',tip:4,adjustSizeMode:48,textWrap:1,hAlign:208,color:'',backColor:'',dispExp:mdUtils.getEditExp4Rpx(fields[i].srcEdit)});
					}
					rpt.rowCount = 2;
					rpt.colCount = fields.length;
				} else {
					rpt.cols[0] = {col:1,type:176};
					for (var i=0; i<fields.length; i++) {
						rpt.cells.push({row:i+1,col:1,row2:i+1,col2:1,format:'',value:fields[i].name,valueExp:'',extend:16,leftMain:'',topMain:'',tip:5,adjustSizeMode:48,textWrap:1,hAlign:209,color:'',backColor:'230,244,255',dispExp:''});
						rpt.cells.push({row:i+1,col:2,row2:i+1,col2:2,format:fields[i].format,value:'',valueExp:aly.exps(conf,fields[i],i==0?3:5,i==0?orders:''),extend:19,leftMain:'',topMain:'',tip:4,adjustSizeMode:48,textWrap:1,hAlign:208,color:'',backColor:'',dispExp:mdUtils.getEditExp4Rpx(fields[i].srcEdit)});
					}
					rpt.rowCount = fields.length;
					rpt.colCount = 2;
				}
			} else {
				var tops = [];
				var lefts = [];
				for (var i=0; i<conf.tops.length; i++) {
					tops.push(conf.tops[i].name);
				}
				for (var i=0; i<conf.lefts.length; i++) {
					lefts.push(conf.lefts[i].name);
				}
				
				//横向显示数据
				if (conf.isRowData) {
					//[top,left,scopeTop,scopeLeft]
					var levels = [];
					var maxTop = 0;
					var showAggrTitle = fields.length>1;
					if (fields.length == 0) maxTop = conf.tops.length;
					for (var i=0; i<fields.length; i++) {
						var level = [conf.tops.length,conf.lefts.length,conf.tops.length,conf.lefts.length];
						levels.push(level);
						if (fields[i]._fieldType == 'aggr' && fields[i].groups != null) {
							var max = 0;
							for (var j=0; j<fields[i].groups.length; j++) {
								var maxj = tops.indexOf(fields[i].groups[j]);
								if (maxj==-1) continue;
								if (maxj+1>max) max = maxj+1;
							}
							level[0] = max;
							if (max>maxTop) maxTop = max;
							max = 0;
							for (var j=0; j<fields[i].groups.length; j++) {
								var maxj = lefts.indexOf(fields[i].groups[j]);
								if (maxj==-1) continue;
								if (maxj+1>max) max = maxj+1;
							}
							level[1] = max;
						} else if (fields[i]._fieldType == 'analyse') {
							var fa = aly.getConfFieldByName(conf,fields[i].analyse.field);
							
							var max = 0;
							if (fa.groups != null) {
								for (var j=0; j<fa.groups.length; j++) {
									var maxj = tops.indexOf(fa.groups[j]);
									if (maxj==-1) continue;
									if (maxj+1>max) max = maxj+1;
								}
								level[0] = max;
								if (max>maxTop) maxTop = max;
								
								max = 0;
								for (var j=0; j<fa.groups.length; j++) {
									var maxj = lefts.indexOf(fa.groups[j]);
									if (maxj==-1) continue;
									if (maxj+1>max) max = maxj+1;
								}
								level[1] = max;
							}
							
							max = 0;
							for (var j=0; j<fields[i].analyse.scopeGroups.length; j++) {
								var maxj = tops.indexOf(fields[i].analyse.scopeGroups[j]);
								if (maxj==-1) continue;
								if (maxj+1>max) max = maxj+1;
							}
							level[2] = max;
							
							max = 0;
							for (var j=0; j<fields[i].analyse.scopeGroups.length; j++) {
								var maxj = lefts.indexOf(fields[i].analyse.scopeGroups[j]);
								if (maxj==-1) continue;
								if (maxj+1>max) max = maxj+1;
							}
							level[3] = max;
						} else maxTop = conf.tops.length;
					}
					
					rpt.rowCount = maxTop+(showAggrTitle?1:0)+(conf.lefts.length>0||fields.length>0?1:0);
					rpt.colCount = conf.lefts.length+(fields.length>0?fields.length:(conf.tops.length>0?1:0));

					for (var i=0; i<maxTop; i++) {
						if (ts != '') ts += ",";
						ts += tops[i];
						rpt.rows[rpt.rows.length] = {row:i+1,type:161};
					}
					for (var i=0; i<conf.lefts.length; i++) {
						if (ls != '') ls += ",";
						ls += lefts[i];
						rpt.cols[rpt.cols.length] = {col:i+1,type:177};
					}
					if (rpt.rowCount>1 && conf.lefts.length>0) {
						var topNames = ',';
						for (var i=0; i<maxTop; i++) {
							if (i>0) topNames += ";";
							topNames += conf.tops[i].name;
						}
						var leftNames = '';
						for (var i=0; i<conf.lefts.length; i++) {
							if (i>0) leftNames += ";";
							leftNames += conf.lefts[i].name;
						}
						var aggrNames = '';
						if (fields.length == 1) aggrNames = ","+fields[0].name;
						var value11 = leftNames + "" + topNames + "" + aggrNames;
						rpt.cells.push({row:1,col:1,row2:rpt.rowCount-1,col2:conf.lefts.length,format:'',value:value11,diagonal:36,valueExp:'',extend:16,leftMain:'',topMain:'',tip:6,adjustSizeMode:48,textWrap:1,hAlign:209,color:'',backColor:'230,244,255',dispExp:''});
					}
					for (var i=0; i<conf.lefts.length; i++) {
						rpt.cells.push({row:rpt.rowCount,col:i+1,row2:rpt.rowCount,col2:i+1,format:conf.lefts[i].format,value:'',valueExp:aly.exps(conf,conf.lefts[i],2),extend:18,leftMain:'',topMain:'',tip:1,adjustSizeMode:48,textWrap:1,hAlign:208,color:'',backColor:'230,244,255',dispExp:mdUtils.getEditExp4Rpx(conf.lefts[i].srcEdit)});
					}
					
					var currCol = conf.lefts.length;
					var finalFields = [];
					var finalCells = [];
					for (var i=maxTop; i>=0; i--) {
						var counti = 0;
						for (var j=0; j<fields.length; j++) {
							var level = levels[j];
							if (level[0]!=i) continue;
							currCol++;
							counti++;
							if (showAggrTitle) {
								rpt.cells.push({row:i+1,col:currCol,row2:rpt.rowCount-1,col2:currCol,format:'',value:fields[j].name,valueExp:'',extend:16,leftMain:'',topMain:'',tip:7,adjustSizeMode:48,textWrap:1,hAlign:209,color:'',backColor:'230,244,255',dispExp:''});
							}
							finalFields.push(fields[j]);
							var exp = "";
							var leftMain = level[1]>0?cellCols[level[1]]+rpt.rowCount:"`0";
							var topMain = level[0]>0?cellCols[conf.lefts.length+1]+level[0]:"`0";
							if (fields[j]._fieldType == 'detail') exp = aly.exps(conf,fields[j],6);
							else if (fields[j]._fieldType == 'aggr') exp = aly.exps(conf,fields[j],4);
							else if (fields[j]._fieldType == 'analyse') {
								//exp = aly.exps(conf,fields[i],7,);
							}
							var cell = {row:rpt.rowCount,col:currCol,row2:rpt.rowCount,col2:currCol,format:fields[j].format,value:'',valueExp:exp,extend:16,leftMain:leftMain,topMain:topMain,tip:3,adjustSizeMode:48,textWrap:1,hAlign:208,color:'',backColor:backColors[j],dispExp:''};
							finalCells.push(cell);
							rpt.cells.push(cell);
						}
						if (i>0) rpt.cells.push({row:i,col:conf.lefts.length+1,row2:i,col2:fields.length==0?currCol+1:currCol,format:conf.tops[i-1].format,value:'',valueExp:aly.exps(conf,conf.tops[i-1],2),extend:19,leftMain:'',topMain:'',tip:2,adjustSizeMode:48,textWrap:1,hAlign:209,color:'',backColor:'230,244,255',dispExp:mdUtils.getEditExp4Rpx(conf.tops[i-1].srcEdit)});
					}
					for (var i=0; i<finalFields.length; i++) {
						if (finalFields[i]._fieldType != 'analyse') continue;
						var aggrCell = "";
						for (var j=0; j<finalFields.length; j++) {
							if (finalFields[j].name == finalFields[i].analyse.field) {
								aggrCell = cellCols[conf.lefts.length+j+1]+rpt.rowCount;
								break;
							}
						}
						var level = levels[i];
						var currCell = cellCols[conf.lefts.length+i+1]+rpt.rowCount;
						var leftMain = level[3]>0?cellCols[level[3]]+rpt.rowCount:"`0";
						var topMain = level[2]>0?cellCols[conf.lefts.length+1]+level[2]:"`0";
						finalCells[i].valueExp = aly.exps(conf,fields[i],7,null,aggrCell,leftMain,topMain,currCell);
					}
				//纵向显示数据
				} else {
					//[left,top,scopeLeft,scopeTop]
					var levels = [];
					var maxLeft = 0;
					var showAggrTitle = fields.length>1;
					if (fields.length == 0) maxLeft = conf.lefts.length;
					for (var i=0; i<fields.length; i++) {
						var level = [conf.lefts.length,conf.tops.length,conf.lefts.length,conf.tops.length];
						levels.push(level);
						if (fields[i]._fieldType == 'aggr' && fields[i].groups != null) {
							var max = 0;
							for (var j=0; j<fields[i].groups.length; j++) {
								var maxj = lefts.indexOf(fields[i].groups[j]);
								if (maxj==-1) continue;
								if (maxj+1>max) max = maxj+1;
							}
							level[0] = max;
							if (max>maxLeft) maxLeft = max;
							max = 0;
							for (var j=0; j<fields[i].groups.length; j++) {
								var maxj = tops.indexOf(fields[i].groups[j]);
								if (maxj==-1) continue;
								if (maxj+1>max) max = maxj+1;
							}
							level[1] = max;
						} else if (fields[i]._fieldType == 'analyse') {
							var fa = aly.getConfFieldByName(conf,fields[i].analyse.field);
							
							var max = 0;
							if (fa.groups != null) {
								for (var j=0; j<fa.groups.length; j++) {
									var maxj = lefts.indexOf(fa.groups[j]);
									if (maxj==-1) continue;
									if (maxj+1>max) max = maxj+1;
								}
								level[0] = max;
								if (max>maxLeft) maxLeft = max;
								
								max = 0;
								for (var j=0; j<fa.groups.length; j++) {
									var maxj = tops.indexOf(fa.groups[j]);
									if (maxj==-1) continue;
									if (maxj+1>max) max = maxj+1;
								}
								level[1] = max;
							}
							
							max = 0;
							for (var j=0; j<fields[i].analyse.scopeGroups.length; j++) {
								var maxj = lefts.indexOf(fields[i].analyse.scopeGroups[j]);
								if (maxj==-1) continue;
								if (maxj+1>max) max = maxj+1;
							}
							level[2] = max;
							
							max = 0;
							for (var j=0; j<fields[i].analyse.scopeGroups.length; j++) {
								var maxj = tops.indexOf(fields[i].analyse.scopeGroups[j]);
								if (maxj==-1) continue;
								if (maxj+1>max) max = maxj+1;
							}
							level[3] = max;
						} else maxLeft = conf.lefts.length;
					}
					
					rpt.rowCount = conf.tops.length+(fields.length>0?fields.length:(conf.lefts.length>0?1:0));
					rpt.colCount = maxLeft+(showAggrTitle?1:0)+(conf.tops.length>0||fields.length>0?1:0);

					for (var i=0; i<maxLeft; i++) {
						if (ls != '') ls += ",";
						ls += lefts[i];
						rpt.cols.push({col:i+1,type:177});
					}
					for (var i=0; i<conf.tops.length; i++) {
						if (ts != '') ts += ",";
						ts += tops[i];
						rpt.rows.push({row:i+1,type:161});
					}
					if (rpt.colCount>1 && conf.tops.length>0) {
						var topNames = ',';
						for (var i=0; i<conf.tops.length; i++) {
							if (i>0) topNames += ";";
							topNames += conf.tops[i].name;
						}
						var leftNames = '';
						for (var i=0; i<maxLeft; i++) {
							if (i>0) leftNames += ";";
							leftNames += conf.lefts[i].name;
						}
						var aggrNames = '';
						if (fields.length == 1) aggrNames = ","+fields[0].name;
						var value11 = leftNames + "" + topNames + "" + aggrNames;
						rpt.cells.push({row:1,col:1,row2:conf.tops.length,col2:rpt.colCount-1,format:'',value:value11,diagonal:36,valueExp:'',extend:16,leftMain:'',topMain:'',tip:6,adjustSizeMode:48,textWrap:1,hAlign:209,color:'',backColor:'230,244,255',dispExp:''});
					}
					for (var i=0; i<conf.tops.length; i++) {
						rpt.cells.push({row:i+1,col:rpt.colCount,row2:i+1,col2:rpt.colCount,format:conf.tops[i].format,value:'',valueExp:aly.exps(conf,conf.tops[i],2),extend:19,leftMain:'',topMain:'',tip:2,adjustSizeMode:48,textWrap:1,hAlign:209,color:'',backColor:'230,244,255',dispExp:mdUtils.getEditExp4Rpx(conf.tops[i].srcEdit)});
					}
					
					var currRow = conf.tops.length;
					var finalFields = [];
					var finalCells = [];
					for (var i=maxLeft; i>=0; i--) {
						var counti = 0;
						for (var j=0; j<fields.length; j++) {
							var level = levels[j];
							if (level[0]!=i) continue;
							currRow++;
							counti++;
							if (showAggrTitle) {
								rpt.cells.push({row:currRow,col:i+1,row2:currRow,col2:rpt.colCount-1,format:'',value:fields[j].name,valueExp:'',extend:16,leftMain:'',topMain:'',tip:7,adjustSizeMode:48,textWrap:1,hAlign:209,color:'',backColor:'230,244,255',dispExp:''});
							}
							finalFields.push(fields[j]);
							var exp = "";
							var topMain = level[1]>0?cellCols[rpt.colCount]+level[1]:"`0";
							var leftMain = level[0]>0?cellCols[level[0]]+(conf.tops.length+1):"`0";
							if (fields[j]._fieldType == 'detail') exp = aly.exps(conf,fields[j],6);
							else if (fields[j]._fieldType == 'aggr') exp = aly.exps(conf,fields[j],4);
							else if (fields[j]._fieldType == 'analyse') {
								//exp = aly.exps(conf,fields[i],7,);
							}
							var cell = {row:currRow,col:rpt.colCount,row2:currRow,col2:rpt.colCount,format:fields[j].format,value:'',valueExp:exp,extend:16,leftMain:leftMain,topMain:topMain,tip:3,adjustSizeMode:48,textWrap:1,hAlign:208,color:'',backColor:backColors[j],dispExp:''};
							finalCells.push(cell);
							rpt.cells.push(cell);
						}
						if (i>0) rpt.cells.push({row:conf.tops.length+1,col:i,row2:fields.length==0?currRow+1:currRow,col2:i,format:conf.lefts[i-1].format,value:'',valueExp:aly.exps(conf,conf.lefts[i-1],2),extend:18,leftMain:'',topMain:'',tip:1,adjustSizeMode:48,textWrap:1,hAlign:209,color:'',backColor:'230,244,255',dispExp:mdUtils.getEditExp4Rpx(conf.lefts[i-1].srcEdit)});
					}
					for (var i=0; i<finalFields.length; i++) {
						if (finalFields[i]._fieldType != 'analyse') continue;
						var aggrCell = "";
						for (var j=0; j<finalFields.length; j++) {
							if (finalFields[j].name == finalFields[i].analyse.field) {
								aggrCell = cellCols[rpt.colCount]+(conf.tops.length+j+1);
								break;
							}
						}
						var level = levels[i];
						var currCell = cellCols[rpt.colCount]+(conf.tops.length+i+1);
						var topMain = level[3]>0?cellCols[rpt.colCount]+level[3]:"`0";
						var leftMain = level[2]>0?cellCols[level[2]]+(conf.tops.length+1):"`0";
						finalCells[i].valueExp = aly.exps(conf,fields[i],7,null,aggrCell,leftMain,topMain,currCell);
					}
				}			
			}
			$.ajax({
				type : 'POST',
				async : true,
				url: contextPath + "/DLServletAjax?d="+new Date().getTime(),
				data: {action:2,oper:'genReport',reportId:conf.reportId,title:conf.name,rpt:JSON.stringify(rpt).replaceAll('"','<d_q>'),lefts:ls,tops:ts,maxSize:guideConf.maxReportSize},
				//confs:[{type:1自定义分析报表/2模板报表,name:'报表名称',reportId:'',template:'',show:0/1,isRowData:1,lefts:[{name:'',item:itemId,use:1,order:0无序/1升序/2降序}],tops:[],fields:[],wheres:[{item:itemId}]}...] 调序、排序、改名
				success: success
			});
		}

		var func2 = function(d1) {
			d1 = eval('('+d1+')');
			finish = d1.finish;
			var fields = "";
			for (var j=0; j<conf.fields.length; j++) {
				var fj = conf.fields[j];
				if (fj == null) {
					$('iframe[confName="'+conf.name+'"]').attr('src', "");
					return;
				}
				if (j>0) fields += "<;>";
				fields += fj.macroName+"<,>"+aly.getItem(fj.srcItems[0]).name;
			}
			
			$.ajax({
				type : 'POST',
				async : true,
				url: contextPath + "/DLServletAjax?d="+new Date().getTime(),
				data: {action:2,oper:'calcReport',reportId:conf.reportId,title:conf.name,reportType:conf.type,fields:fields,template:conf.template},
				//confs:[{type:1自定义分析报表/2模板报表,name:'报表名称',reportId:'',template:'',show:0/1,isRowData:1,lefts:[{name:'',item:itemId,use:1,order:0无序/1升序/2降序}],tops:[],fields:[],wheres:[{item:itemId}]}...] 调序、排序、改名
				success:success
			});
		}
		if (conf.type == 2) {
			if (conf.fields.length == 0) {
				$('iframe[confName="'+conf.name+'"]').attr('src', "");
				$('img[confNameLoading="'+conf.name+'"]').css('visibility','hidden');
				return;
			}
			for (var j=0; j<conf.fields.length; j++) {
				var fj = conf.fields[j];
				if (fj == null) {
					$('iframe[confName="'+conf.name+'"]').attr('src', "");
					$('img[confNameLoading="'+conf.name+'"]').css('visibility','hidden');
					return;
				}
			}
		}
		conf.type==1?func3():func2();
	}
	,queryData : function(conf) {
		if (conf.tops.length+conf.lefts.length+conf.fields.length==0) return;
		var dql = aly.getDql(conf);
		if (dql == null) {
			return;
		}
		$('img[confNameLoading="'+conf.name+'"]').css('visibility','visible');
		var reportId = conf.reportId;
		var dataSet = aly.getDataSet(conf.dataSet);
		$.ajax({
			type: 'POST',
			async : false,
			url: contextPath + "/DLServletAjax?d="+new Date().getTime(),
			data: {action:2,oper:'queryDqlData',reportId:conf.reportId,dql:dql,dataSource:dataSet.dataSource},
			success: function(data){
				if (data.indexOf('error:')==0) {
					alert(data.substring(6));
					return;
				}
				data.split(":");
				conf._dataCount = data[0];
				if (data[0] == 0)
				{
					alert("未查询到数据");
					return;
				}
				conf._dataOver = data[1];
				aly.generateReport(conf);
				//alert(data);
			}
		});
	}
}


function openQyx(){
	openGrpx();
}
function saveQyx(){
	saveGrpx();
}

