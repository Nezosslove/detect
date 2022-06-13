var rpxIndex = 1;
var controlUtil = null;
var lastChange = {"test":"test"};
var x=0;
var divTableControl = null;
var cleanMode = false;
$(function(){
	if(!guideConf.openDOlap){
		dbdInit();
	}
});

function dbdInit(layout){
	Array.prototype.deleteIndex = function(index){
		return this.slice(0, index).concat(this.slice(parseInt(index, 10) + 1));
	};
	
	Array.prototype.deleteValue = function(value){
		var i = 0;
		var hasValue = false;
		for(i in this){
			if(this[i] == "_root") {
				hasValue = true;
				break;
			}
		}
		if(hasValue){
			return this.slice(0, i).concat(this.slice(parseInt(i, 10) + 1));
		}else{
			return this;
		}
	}
	
	Array.prototype.changeIndex = function(index, newvalue){
		this[index] = newvalue;
	};
	controlUtil = initAreaControl();
	
	divTableControl = createDivTableControl(layout);
	divTableControl.defaultLayout.tableLeft = "0px";
	divTableControl.defaultLayout.tableTop = "0px";
	initDivTable(layout);
	if(layout && layout.cleanMode){
		setTimeout(function(){cleanModeOn();},100);
	}
}


function initAreaControl(){
	return {
		draggableFunc: function draggable(div,handleType,needClickFunc){
			div.draggable({ handle: handleType,stop:function(event, ui ){
				if (parseInt(div.css("top"))<0){
					div.css('top',0+'px');
				}
				if (parseInt(div.css("left"))<0){
					div.css('left',0+'px');
				}
				var idcount = div.attr("count");
				idcount = parseInt(idcount);
				//controlUtil.areas[idcount].xy={x:div.css("left"),y:div.css("top")};
			}});
			if(needClickFunc){
				needClickFunc.click(function(){
					popAddReport(this.parentElement,function(addedReportName, areaDom){
						var currA = 0;
						var rowNum = $(areaDom).parent().attr("row");
						var colNum = $(areaDom).parent().attr("col");
						$('div[confName='+addedReportName+']').attr("title",rowNum+"_"+colNum);
						var cellId = $(div).parent().attr('id');
						for(var a = 0; a < controlUtil.areas.length;a++){
							if(controlUtil.areas[a].inDivCell == cellId) {
								controlUtil.areas[a].report = addedReportName;
								currA = controlUtil.areas[a];
								break;
							}
							if(a + 1 == controlUtil.areas.length){
								controlUtil.areas[a+1].report = addedReportName;
								currA = controlUtil.areas[a+1];
							}
						}
						var divinf = {
							id:cellId,
							area:currA
						}
						if(!divTableControl.divInfos.divs)divTableControl.divInfos.divs = new Array();
						divTableControl.divInfos.divs.push(divinf);
						//$(div).css('border-style','none');
					});
				});
			}
		},
		addTo: function(divCellId,identifyAreaId, noAddToArr){
			if(!identifyAreaId) identifyAreaId = countArea;
			var div = $("<div class='singleArea' count="+identifyAreaId+" id='singleArea"+identifyAreaId+"'></div>");
			var color = createRandomColor();
			div.css("border-color",color);
			var areaObj = {
				id:parseInt(identifyAreaId)
				,xy:{x:div.css("left"),y:div.css("top")}
				,hw:{h:div.css("height"),w:div.css("height")}
				,inDivCell:divCellId
			}
			var plusimg = $("<img src='../img/plus.png' class='plus'></div>")
			this.draggableFunc(div,'img div',plusimg);
			var delimg = $("<img src='../img/delete.png' class='del' onClick='controlUtil.removeArea($(this.parentElement))'></div>")
//			div.append('<div id="move" class="d" style="display:none;"></div>');
//			div.find('div#move').click(function(){
//				$(div.find('iframe')[0].contentDocument).find("div#toolbarDiv").show();
//				$(div.find('iframe')[0].contentDocument).find('#mainDiv').css('margin-top','25px');
//				div.find('div.d').hide();
//			});
			div.append(plusimg);
			div.append(delimg);
			$('#'+divCellId).append(div);
			plusimg.css("width",plusimg.css("height"));
			plusimg.css("height",plusimg.css("width"));
			centerContent(div,plusimg);
			if(!identifyAreaId) countArea++;
			else countArea = Math.max(countArea,parseInt(identifyAreaId))+1;
			//执行一次即可？
			divTableControl.droppableFunc($('.divCell').not('[row=0]').not('[col=0]'));
			return areaObj;
		},
		areas:[
//			"id":{
//				xy:[]
//				,hw:[]
//			}
		],
		dashboardParse: function dashboardParse(area){
			$(area).find('img.plus').remove();
			$(area).find('img.del').remove();
			initDialogOver = false;
			$(area).dblclick(function () {
		        this.hide();
//		        for (var z=0; z<reports.length; z++) {
//		        	if (reports[z].dlg == this) {
//		        		var confz = aly.getRpx(reports[z].name);
//		        		if (confz == null) break;
//		        		confz.dialog.open = 0;
//		        		break;
//		        	} 
//		        }
//		        dialogs.remove(this);
				setTimeout(function(){aly.rpxFocusChanged();},1);
		        return false;
		    });
			$(area).append('<iframe name="'+$(area).attr("confName")+'" confName="'+$(area).attr("confName")+'" style="border:0;width:100%;height:100%;"></iframe>')
			//dlg.DOM.wrap.find('.aui_main').css('padding-top','0');
			//dlg.DOM.wrap.find('.aui_content').css('width','100%').css('height','100%');
			
			//dlg.follow('#reportConfTable');
			//reports[reports.length] = {area:area,name:$(area).attr("confName")};
			initDialogOver = true;

			$('iframe[confName="'+$(area).attr("confName")+'"]').attr('src', contextPath + guideConf.guideDir+"jsp/empty.jsp?guideDir="+guideConf.guideDir+"&confName="+encodeURIComponent($(area).attr("confName")));
		}
		,removeArea:function(area){
			removeReport($(area).find('iframe').attr('confname'));
			controlUtil.areas = controlUtil.areas.deleteIndex(parseInt($(area).attr('count')));
			$(area).remove();
		}
		,getAreaByReport:function(name){
			for(var a = 0; a < this.areas.length; a++){
				if(this.areas[a].report == name) return this.areas[a];
			}
			return null;
		}
		,getAreaFolded:function(name){
			var ar = this.getAreaByReport(name);
			if(ar == null) return 0;
			if(ar.folded == null) return 0;
			else return ar.folded;
		}
	};
}

function initDivTable(layout){
	//初始4*4
	divTableControl.defaultLayout.lastRow = divTableControl.defaultLayout.lastRow ? divTableControl.defaultLayout.lastRow : 4;
	divTableControl.defaultLayout.lastCol = divTableControl.defaultLayout.lastCol ? divTableControl.defaultLayout.lastCol : 4;
	var row = 0;
	var col = 0;
	var top = divTableControl.defaultLayout.tableTop;
	var left = divTableControl.defaultLayout.tableLeft;
	var height = divTableControl.defaultLayout.height;
	var width = divTableControl.defaultLayout.width;
	top = parseInt(top);
	left = parseInt(left);
	if(layout && layout.divWHs){
		var cw = layout.divWHs.cw;
		var rh = layout.divWHs.rh;
	}
	//按行按列生成div表格
	for(var x = -1; x < divTableControl.defaultLayout.lastRow; x++){
		row = x+1;
		left = 0;
		var h = (x == -1 ? '20px':divTableControl.defaultLayout.height);
		if( layout ) {
			h = rh[row];
		}
		for(var y = -1; y < divTableControl.defaultLayout.lastCol; y++){
			col = y+1;
			var id = "d"+"_"+row+"_"+col;
			//divTableControl.divIds[divTableControl.divIds.length] = id;
			var onclick = "";
			if(y == -1 && x != -1){
				//onclick = " onClick='showRowMenu(this);'";
			}else if(y != -1 && x == -1){
				//onclick = " onClick='showColMenu(this);'";
			}else{
				onclick = " onClick='divTableControl.divCellAddReport(this);'";
			}
			var w = (y == -1 ? '20px':divTableControl.defaultLayout.width);
			if( layout ) {
				w = cw[col];
			}
			var currentDiv = $("<div row='"+row+"' col='"+col+"' id='"+id+"' class='divCell'"+onclick+"></div>");
			currentDiv.css("top",top+"px").css("left",left+"px")
				.css("height", h).css("width",w)
				.css("border-style","solid").css("position","absolute");
			if( x == -1 ) {
				currentDiv.css('text-align','center');
			}
			if( y == -1 ) {
				currentDiv.css('line-height','200px');
			}
			$('#contents').append(currentDiv);
			if(y == -1 || x == -1) {
				currentDiv.css('background-color','rgb(210, 210, 210)');
			}else{
				currentDiv.addClass('resiz');
			}
			if(y == -1 && x != -1){
				currentDiv.html(row);
			}
			if(y != -1 && x == -1){
				currentDiv.html(col);
			}
			if(y == -1) left += 20;
			else left += parseInt(w);
			
		}
		if(x == -1) top += 20;
		else top += parseInt(h);
	}
	
	resizableNormalCell();
	
	if(!layout){
		if(rqAnalyse ==null || rqAnalyse.rpxs == null || rqAnalyse.rpxs.length == 0){
			return;
		}
		//打开的olap中没有layout的时候自动增加一个areas按顺序排布报表
		layout = {};
		layout.params = [];
		layout.paramNames = [];
		layout.mergeCellIds = [];
		layout.areas = new Array();
		var divCells = $('.divCell').not("[row=0]").not("[col=0]");
		while(divCells.length < rqAnalyse.rpxs.length){
			divTableControl.createRow();
			divCells = $('.divCell').not("[row=0]").not("[col=0]");
		}
		for(var x = 0; x < rqAnalyse.rpxs.length; x++){
			var rpxName = rqAnalyse.rpxs[x].name;
			var divCell = divCells[x];
			layout.areas[x] = {
				hw:{h:"0px",w:"0px"},
				id:x,
				inDivCell: divCell.id,
				report:rpxName,
				xy:{x:"",y:""}
			}
		}
	}
	initReport(layout);
}

function resizableNormalCell(){
	setTimeout(function(){
		$('.divCell.resiz').resizable({
			resize:function(event,ui){
				var divCell = event.target;
				var lastVh = 0;
				var lastVw = 0;
				var row = $(divCell).attr('row');
				var col = $(divCell).attr('col');
				if(document.onmouseup == null){
					document.onmouseup=function(){
						eval("lastChange.row_"+row+"=0;lastChange.col_"+col+"=0;");
					}
				}
				var os = ui.originalSize;
				var s = ui.size;
				var vw = 0;
				var vh = 0;
				//console.log("---------------");
				if(eval("lastChange.row_"+row)){
					lastVh = eval("lastChange.row_"+row);
					//console.log("上次改变的vh"+lastVh);
				}
				
				var theRow = $(".divCell[row="+row+"]").not('.mergeCell');
				var theNextRow = $(".divCell[row="+(parseInt(row)+1)+"],mergeCell[row="+(parseInt(row)+1)+"]");
				var rowHeightSum = parseFloat(theNextRow.css('height'))+parseFloat(os.height)+lastVh;
				//x = rowHeightSum;//console.log("下一行的高度"+parseFloat(theNextRow.css('height')));
				//console.log("高度和"+rowHeightSum);
				//console.log("本行改变高度值"+vh);
				if(rowHeightSum <= parseFloat(s.height) + 1){
					theRow.css('height', (parseFloat(os.height)+lastVh) + 'px').css('ling-height', (parseFloat(os.height)+lastVh) + 'px');
					theNextRow.css('height', (rowHeightSum - (parseFloat(os.height)+lastVh)) + 'px');
					return;
				}else if(s.height < 15){
					theRow.css('height', '15px').css('line-height','15px');
					theNextRow.css('height', (rowHeightSum - 15) + 'px');
					return;
				}
				vh = parseFloat(s.height) - parseFloat(os.height);
				//console.log(s.height);
				//console.log(os.height);
				eval("lastChange.row_"+row+"="+vh+";");
				theRow.css('height',parseFloat(s.height) + 'px').css('line-height',parseFloat(s.height) + 'px');
				//console.log("设定下一行高度"+(rowHeightSum - parseFloat(s.height)));
				theNextRow.not('.mergeCell').css('height', (rowHeightSum - parseFloat(s.height)) + 'px');
				theNextRow.css('top', (parseFloat(theNextRow.css('top')) + vh - lastVh) + 'px');
				//列结尾相同的合并格跟随运动
				divTableControl.changeRelMergeCell(row,'height',vh - lastVh);
				if(eval("lastChange.col_"+col)){
					lastVw = eval("lastChange.col_"+col);
				}
				vw = parseFloat(s.width) - parseFloat(os.width);
				if(vw != 0){
					var theCol = $(".divCell[col="+col+"]").not('.mergeCell');
					var theNextCol = $(".divCell[col="+(parseInt(col)+1)+"],mergeCell[col="+(parseInt(col)+1)+"]");
					var colWidthSum = parseFloat(theNextCol.css('width'))+parseFloat(os.width)+lastVw;
					if(colWidthSum < parseFloat(s.width) + 1){
						theCol.css('width', (parseFloat(os.width)+lastVw) + 'px');
						theNextCol.css('width', (colWidthSum - (parseFloat(os.width)+lastVw)) + 'px');
						return;
					}else if(s.width < 15){
						theCol.css('height', '15px');
						theNextCol.css('width', (colWidthSum - 15) + 'px');
						return;
					}
					eval("lastChange.col_"+col+"="+vw+";");
					theCol.css('width', parseFloat(s.width) + 'px');
					theNextCol.not('.mergeCell').css('width', (colWidthSum - parseFloat(s.width)) + 'px');
					theNextCol.css('left', (parseFloat(theNextCol.css('left')) + vw - lastVw) + 'px');
					divTableControl.changeRelMergeCell(col,'width',vw - lastVw);
				}
			}
		})
	},0);
}

function initReport(layout){
	aly.params = layout.params;
	aly.paramNames = layout.paramNames;
	controlUtil.mergeCellIds = layout.mergeCellIds;
	controlUtil.areas = layout.areas;
	for(var i = 0; i < controlUtil.mergeCellIds.length; i++){
		var s = controlUtil.mergeCellIds[i].split('_');
		var r1 = s[1];
		var c1 = s[2];
		var r2 = s[3];
		var c2 = s[4];
		divTableControl.mergeDiv(r1,c1,r2,c2);
	}
	for(var j = 0; j < controlUtil.areas.length; j++ ){
		reAddAreaIntoDivCell(controlUtil.areas[j].inDivCell,controlUtil.areas[j].id);
		nonedlg_ok_refreshReport($('#singleArea'+controlUtil.areas[j].id),controlUtil.areas[j].report);
	}
	aly.refreshAll();
}

function nonedlg_ok_refreshReport(currArea,rname) {
	var n = rname;
	if (aly.getRpx(n)) {
		console.log( '识别了报表' );
	}else{
		return;
	}
	$(currArea).attr("confName",n);
	controlUtil.dashboardParse(currArea);
}

function addArea(){
	var areaObj = controlUtil.addTo("contents");
	controlUtil.areas.push(areaObj);
}

function addAreaIntoDivCell(id,identifyAreaId){
	var areaObj = controlUtil.addTo(id,identifyAreaId);
	controlUtil.areas.push(areaObj);
	return "singleArea"+areaObj.id;
}
function reAddAreaIntoDivCell(id,identifyAreaId){
	var areaObj = controlUtil.addTo(id,identifyAreaId,true);
	return "singleArea"+areaObj.id;
}

function createRandomColor(){
	var arr = ['0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'];
	var j = 0;
	var color = "#";
	while(j < 6){
		var i = random16();
		color += arr[i];
		j++;
	}
	return color;
}

function random16(){
	var a = Math.floor(Math.random()*10);
	var b = Math.floor(Math.random()*10);
	var i = 0;
	if(a<5){
		a = 0;
	}else{
		a = 1;
	}
	if(a == 0){
		i = b;
	}else{
		if(b>5) b = 5;
		i = ""+a+b;
		i = parseInt(i);
	}
	return i;
}

function centerContent(div,content){
//	var dh = $(div).css("height");
//	var dw = $(div).css("width");
//	dh = parseInt(dh.split("px")[0]);
//	dw = parseInt(dw.split("px")[0]);
//	$(content).css("top",dh/2+"px").css("left",dw/2+"px").css("transform","translate(-50%,-50%)");
	
}

function refreshParams(f){
	console.log(aly.params);
	console.log(aly.paramNames);
}

var createDivTableControl = function(layout){
	var divInfos = null;
	var lastRow = null;
	var lastCol = null;
	if(layout){
		divInfos = layout.divInfos;
		lastCol = divInfos.cols;
		lastRow = divInfos.rows;
	}
	return {
	currentDiv:{row:1,col:1,range:null},
	defaultLayout:{lastRow:lastRow,lastCol:lastCol,height:"200px",width:"300px",tableTop:$('#contents').css('top'),tableLeft:$('#contents').css('left')},
	//divIds:new Array(),//d_1_2[_1]第一行第二列[拆分第几个]，初始给5*5，d_1_1~d_5_5
	divInfos:(divInfos ? divInfos : {
		rows:4,
		cols:4,
		divContents:[]
	}),//rows:4,cols:4,divContents:{"d_1_2":{height:,width:,top:,left:,info:{reportName:}}}
	moveReport:function(event,ui,areaDivId,toDivRow,toDivCol) {
    	var divCellId = event == null ? "" : event.target.id;
    	var divCell = null;
    	if(divCellId == ""){
    		divCell = $('.divCell[row='+toDivRow+'][col='+toDivCol+']');
    	}else{
    		divCell = $("#"+divCellId);
    	}
    	var area = event == null ? $("#"+areaDivId) : ui.draggable;
    	divCell.css("background-color","");
    	if(divCell.find('.singleArea').length != 0){
    		area.css("top","0px").css("left","0px");
    		alert("目标单元格中已经有报表块");
    		return;
    	}
    	var areasInfos = controlUtil.areas;
    	for(var i = 0; i < areasInfos.length; i++){
    		var areaInfo = areasInfos[i];
    		if(areaInfo.id == area.attr('count')){
    			//拖拽前的div index
    			var divIndex = getIndexOfDivById(areaInfo.inDivCell);
    			areaInfo.inDivCell = divCell.attr('id');
    			//area.remove();
    			//拖拽后删除原来位置的divInfos.divs
    			if(divIndex >= 0) divTableControl.divInfos.divs = divTableControl.divInfos.divs.deleteIndex(divIndex);
				divTableControl.divInfos.divs.push({id:areaInfo.inDivCell,area:areaInfo});
    		}
    	}
    	area.css("top","0px").css("left","0px");
    	divCell.append(area);
    	var rpxFrame = $(area).find('iframe')[0];
    	setTimeout(function(){
    		$(rpxFrame.contentWindow.document).find('body').find('#mainDiv').css('display','none');
        	$(rpxFrame.contentWindow.document).find('body').find('#move').css("background","url(../img/dl/ViewReport-ICO.gif) -502px -84px no-repeat ")
    	},500);
    	var rowNum = $(divCell).attr("row");
		var colNum = $(divCell).attr("col");
		$('div[confName='+$(area).attr('confname')+']').attr("title",rowNum+"_"+colNum);
	},
	droppableFunc:function(div){
		div.droppable({
			accept:'.singleArea',
	        drop: divTableControl.moveReport
	    	,over: function(event, ui) {
	    		$( this ).css("background-color","#FFFF88");
	    	}	
	    	,out: function(event, ui) {
	    		$( this ).css("background-color","");
	        }
	    });
	},
	mergeDiv:function(r1,c1,r2,c2){
		if(r1 > r2 ) {alert("行参数不合理");return;}
		if(c1 > c2 ) {alert("列参数不合理");return;}
		var height = 0;
		var width = 0;
		var top = $('#d_'+r1+'_'+c1).css('top');
		var left = $('#d_'+r1+'_'+c1).css('left');
		var firstReport = null;
		for(var r = r1; r <= r2; r++){
			height += parseInt($('#d_'+r+'_'+0).css("height"));
			for(var c = c1; c <= c2; c++){
				if(r == r1) width += parseInt($('#d_'+0+'_'+c).css("width"));
				var div = $('#d_'+r+'_'+c);
				if(div.find('.singleArea').length == 1){
					if(!firstReport) {
						firstReport = div.find('.singleArea')[0];
					}else{
						controlUtil.removeArea(div.find('.singleArea')[0]);
					}
				}
				div.remove();
			}
		}
		this.createMergeCell(r1,c1,r2,c2,top,left,height,width,firstReport);
		for(var ca = 0; ca < controlUtil.areas.length; ca++){
			var countid = controlUtil.areas[ca].id;
			if($(firstReport).attr('count') == countid){
				controlUtil.areas[ca].inDivCell = "d_"+r1+"_"+c1+"_"+r2+"_"+c2;
			}
		}
	},
	mergeCellIds: new Array(),
	createMergeCell:function(row,col,row2,col2,top,left,height,width,appendReport){
		var id = 'd_'+row+"_"+col+"_"+row2+"_"+col2;
		var currentDiv1 = $("<div row='"+row+"' col='"+col+"' row2='"+row2+"' col2='"+col2+"' id='"+id+"' class='divCell mergeCell resiz' onClick='divTableControl.divCellAddReport(this);'></div>");
		$('#contents').append(currentDiv1);
		currentDiv1.css("top",parseInt(top)+"px").css("left",parseInt(left)+"px")
			.css("height", height).css("width",width)
			.css("border-style","solid").css("position","absolute");
		currentDiv1.append($(appendReport));
		this.mergeCellIds.push(id);
		setTimeout(function(){
			currentDiv1.resizable({
				resize:function(event,ui){
					var divCell = event.target;
					var lastVh = 0;
					var lastVw = 0;
					var row = $(divCell).attr('row2');
					var col = $(divCell).attr('col2');
					eval("if(!lastChange.origin_height)lastChange.origin_height="+parseFloat($("#d_"+row+"_0").css('height'))+";");
					eval("if(!lastChange.origin_width)lastChange.origin_width="+parseFloat($("#d_0_"+col).css('width'))+";");
					if(document.onmouseup == null){
						document.onmouseup=function(){
							eval("lastChange.row_"+row+"=0;lastChange.col_"+col+"=0;");
							lastChange.origin_height = null;
							lastChange.origin_width = null;
						}
					}
					var os = ui.originalSize;
					var s = ui.size;
					var vw = 0;
					var vh = 0;
					var originSepRowHeight = 0;
					var originSepColWidth = 0;
					//console.log("---------------");
					if(eval("lastChange.row_"+row)){
						lastVh = eval("lastChange.row_"+row);
						//console.log("上次改变的vh"+lastVh);
					}
					if(eval("lastChange.origin_height")){
						originSepRowHeight = eval("lastChange.origin_height");
					}
					var theRow = $(".divCell[row="+row+"]").not('.mergeCell');
					var theNextRow = $(".divCell[row="+(parseInt(row)+1)+"],mergeCell[row="+(parseInt(row)+1)+"]");
					var row2 = $(divCell).attr('row2');
					var targetRowCell = $('#d_'+row2+'_0');
					var rowHeightSum = parseFloat(theNextRow.css('height'))+parseFloat(os.height)+lastVh;
					//console.log("下一行的高度"+parseFloat(theNextRow.css('height')));
					//console.log("高度和"+rowHeightSum);
					//console.log("本行改变高度值"+vh);
					if(rowHeightSum <= parseFloat(s.height) + 10){
						$(divCell).css('height',(parseFloat(os.height)+lastVh)+'px');
						theRow.css('height', (originSepRowHeight+lastVh) + 'px').css('line-height', (originSepRowHeight+lastVh) + 'px');
						theNextRow.css('height', (rowHeightSum - (parseFloat(os.height)+lastVh)) + 'px');
						return;
					}else if(originSepRowHeight + lastVh < 10 ){
						$(divCell).css('height',(parseFloat(os.height)+lastVh)+'px');
						theRow.css('height', '10px').css('line-height', '10px');
						lastChange.origin_height = 10;
						theNextRow.css('height', (rowHeightSum - (parseFloat(os.height)+lastVh)) + 'px');
						return;
					}
					vh = parseFloat(s.height) - parseFloat(os.height);
					//console.log(s.height);
					//console.log(os.height);
					eval("lastChange.row_"+row+"="+vh+";");
					theRow.css('height',(parseFloat(targetRowCell.css('height'))+vh - lastVh) +'px').css('line-height',(parseFloat(targetRowCell.css('height'))+vh - lastVh) +'px');
					theNextRow.css('height', (rowHeightSum - parseFloat(s.height)) + 'px');
					theNextRow.css('top', (parseFloat(theNextRow.css('top')) + vh - lastVh) + 'px');
					
					if(eval("lastChange.col_"+col)){
						lastVw = eval("lastChange.col_"+col);
					}
					divTableControl.changeRelMergeCell(row,'height',vh - lastVh, divCell.id);
					
					vw = parseFloat(s.width) - parseFloat(os.width);
					if(vw != 0){
						if(eval("lastChange.origin_width")){
							originSepColWidth = eval("lastChange.origin_width");
						}
						var theCol = $(".divCell[col="+col+"]").not('.mergeCell');
						var theNextCol = $(".divCell[col="+(parseInt(col)+1)+"],mergeCell[col="+(parseInt(col)+1)+"]");
						var col2 = $(divCell).attr('col2');
						var targetColCell = $('#d_0_'+col2);
						var colWidthSum = parseFloat(theNextCol.css('width'))+parseFloat(os.width)+lastVw;
						if(colWidthSum < parseFloat(s.width) + 10){
							$(divCell).css('width',(parseFloat(os.width)+lastVw)+'px');
							theCol.css('width', (originSepColWidth+lastVw) + 'px');
							theNextCol.css('width', (colWidthSum - (parseFloat(os.width)+lastVw)) + 'px');
							return;
						}else if(originSepColWidth + lastVw < 10){
							$(divCell).css('width',(parseFloat(os.width)+lastVw)+'px');
							theCol.css('width', '10px');
							lastChange.origin_width = 10;
							theNextCol.css('width', (colWidthSum - (parseFloat(os.width)+lastVw)) + 'px');
							return;
						}
						eval("lastChange.col_"+col+"="+vw+";");
						theCol.css('width', (parseFloat(targetColCell.css('width'))+vw - lastVw) + 'px');
						theNextCol.css('width', (colWidthSum - parseFloat(s.width)) + 'px');
						theNextCol.css('left', (parseFloat(theNextCol.css('left')) + vw - lastVw) + 'px');
						divTableControl.changeRelMergeCell(col,'width',vw - lastVw,divCell.id);
					}
				}
			})
		},500);
		this.droppableFunc(currentDiv1);
	}
	,
	splitDiv:function(mc){
		if(mc == null || mc.length == 0) {
			alert('没找到合并格');
			return;
		}
		//deleteMergeCell
		var area = mc.find('.singleArea');
		//先删除其中的报表
		if(area){
			controlUtil.removeArea(area);
		}
		
		var top = parseFloat(mc.css('top'));
		var left = parseFloat(mc.css('left'));
		//createCells 暂时不支持指定分n格
		var row1 = mc.attr('row');
		var col1 = mc.attr('col');
		var row2 = mc.attr('row2');
		var col2 = mc.attr('col2');
		
		mc.remove();
		for(var r = row1 ; r <= row2; r++){
			var height = parseFloat($('.divCell[row='+r+']').css('height'));
			for(var c = col1; c <= col2; c++){
				var width = parseFloat($('.divCell[col='+c+']').css('width'));
				this.createOneCell(r,c,top,left,height,width);
				left += width;
			}
			top += height;
			left = parseFloat(mc.css('left'));
		}
		this.mergeCellIds = this.mergeCellIds.deleteValue(mc.attr('id'));
	},
	createOneCell:function(row,col,top,left,height,width){
		var id = "d"+"_"+row+"_"+col;
		//this.divIds[this.divIds.length] = id;
		var currentDiv = $("<div row='"+row+"' col='"+col+"' id='"+id+"' class='divCell' onClick='divTableControl.divCellAddReport(this);'></div>");
		currentDiv.css("top",top+"px").css("left",left+"px")
			.css("height", height).css("width",width)
			.css("border-style","solid").css("position","absolute");
		$('#contents').append(currentDiv);
		currentDiv.addClass('resiz');
		setTimeout(function(){
			currentDiv.resizable({
				resize:function(event,ui){
					var divCell = event.target;
					var lastVh = 0;
					var lastVw = 0;
					var row = $(divCell).attr('row');
					var col = $(divCell).attr('col');
					if(document.onmouseup == null){
						document.onmouseup=function(){
							eval("lastChange.row_"+row+"=0;lastChange.col_"+col+"=0;");
						}
					}
					var os = ui.originalSize;
					var s = ui.size;
					var vw = 0;
					var vh = 0;
					//console.log("---------------");
					if(eval("lastChange.row_"+row)){
						lastVh = eval("lastChange.row_"+row);
						//console.log("上次改变的vh"+lastVh);
					}
					
					var theRow = $(".divCell[row="+row+"]").not('.mergeCell');
					var theNextRow = $(".divCell[row="+(parseInt(row)+1)+"],mergeCell[row="+(parseInt(row)+1)+"]");
					var rowHeightSum = parseFloat(theNextRow.css('height'))+parseFloat(os.height)+lastVh;
					x = rowHeightSum;//console.log("下一行的高度"+parseFloat(theNextRow.css('height')));
					//console.log("高度和"+rowHeightSum);
					//console.log("本行改变高度值"+vh);
					if(rowHeightSum <= parseFloat(s.height) + 1){
						theRow.css('height', (parseFloat(os.height)+lastVh) + 'px').css('line-height', (parseFloat(os.height)+lastVh) + 'px');
						theNextRow.css('height', (rowHeightSum - (parseFloat(os.height)+lastVh)) + 'px');
						return;
					}else if(s.height < 15){
						theRow.css('height', '15px').css('line-height', '15px');
						theNextRow.css('height', (rowHeightSum - 15) + 'px');
						return;
					}
					vh = parseFloat(s.height) - parseFloat(os.height);
					//console.log(s.height);
					//console.log(os.height);
					eval("lastChange.row_"+row+"="+vh+";");
					theRow.css('height',parseFloat(s.height) + 'px').css('line-height',parseFloat(s.height) + 'px');
					//console.log("设定下一行高度"+(rowHeightSum - parseFloat(s.height)));
					theNextRow.css('height', (rowHeightSum - parseFloat(s.height)) + 'px');
					theNextRow.css('top', (parseFloat(theNextRow.css('top')) + vh - lastVh) + 'px');
					//列结尾相同的合并格跟随运动
					divTableControl.changeRelMergeCell(row,'height',vh - lastVh);
					if(eval("lastChange.col_"+col)){
						lastVw = eval("lastChange.col_"+col);
					}
					vw = parseFloat(s.width) - parseFloat(os.width);
					if(vw != 0){
						var theCol = $(".divCell[col="+col+"]").not('.mergeCell');
						var theNextCol = $(".divCell[col="+(parseInt(col)+1)+"],mergeCell[col="+(parseInt(col)+1)+"]");
						var colWidthSum = parseFloat(theNextCol.css('width'))+parseFloat(os.width)+lastVw;
						if(colWidthSum < parseFloat(s.width) + 1){
							theCol.css('width', (parseFloat(os.width)+lastVw) + 'px');
							theNextCol.css('width', (colWidthSum - (parseFloat(os.width)+lastVw)) + 'px');
							return;
						}else if(s.width < 15){
							theCol.css('height', '15px');
							theNextCol.css('width', (colWidthSum - 15) + 'px');
							return;
						}
						eval("lastChange.col_"+col+"="+vw+";");
						theCol.css('width', parseFloat(s.width) + 'px');
						theNextCol.css('width', (colWidthSum - parseFloat(s.width)) + 'px');
						theNextCol.css('left', (parseFloat(theNextCol.css('left')) + vw - lastVw) + 'px');
						divTableControl.changeRelMergeCell(col,'width',vw - lastVw);
					}
				}
			})
		},500);
		this.droppableFunc(currentDiv);
	},
	setDivCellProperties:function(divs){
		setTimeout(function(){
			divs.resizable({
				resize:function(event,ui){
					var divCell = event.target;
					var lastVh = 0;
					var lastVw = 0;
					var row = $(divCell).attr('row');
					var col = $(divCell).attr('col');
					if(document.onmouseup == null){
						document.onmouseup=function(){
							eval("lastChange.row_"+row+"=0;lastChange.col_"+col+"=0;");
						}
					}
					var os = ui.originalSize;
					var s = ui.size;
					var vw = 0;
					var vh = 0;
					//console.log("---------------");
					if(eval("lastChange.row_"+row)){
						lastVh = eval("lastChange.row_"+row);
						//console.log("上次改变的vh"+lastVh);
					}
					
					var theRow = $(".divCell[row="+row+"]").not('.mergeCell');
					var theNextRow = $(".divCell[row="+(parseInt(row)+1)+"],mergeCell[row="+(parseInt(row)+1)+"]");
					var rowHeightSum = parseFloat(theNextRow.css('height'))+parseFloat(os.height)+lastVh;
					x = rowHeightSum;//console.log("下一行的高度"+parseFloat(theNextRow.css('height')));
					//console.log("高度和"+rowHeightSum);
					//console.log("本行改变高度值"+vh);
					if(rowHeightSum <= parseFloat(s.height) + 1){
						theRow.css('height', (parseFloat(os.height)+lastVh) + 'px').css('line-height', (parseFloat(os.height)+lastVh) + 'px');
						theNextRow.css('height', (rowHeightSum - (parseFloat(os.height)+lastVh)) + 'px');
						return;
					}else if(s.height < 15){
						theRow.css('height', '15px').css('line-height', '15px');
						theNextRow.css('height', (rowHeightSum - 15) + 'px');
						return;
					}
					vh = parseFloat(s.height) - parseFloat(os.height);
					//console.log(s.height);
					//console.log(os.height);
					eval("lastChange.row_"+row+"="+vh+";");
					theRow.css('height',parseFloat(s.height) + 'px').css('line-height',parseFloat(s.height) + 'px');
					//console.log("设定下一行高度"+(rowHeightSum - parseFloat(s.height)));
					theNextRow.css('height', (rowHeightSum - parseFloat(s.height)) + 'px');
					theNextRow.css('top', (parseFloat(theNextRow.css('top')) + vh - lastVh) + 'px');
					//列结尾相同的合并格跟随运动
					divTableControl.changeRelMergeCell(row,'height',vh - lastVh);
					if(eval("lastChange.col_"+col)){
						lastVw = eval("lastChange.col_"+col);
					}
					vw = parseFloat(s.width) - parseFloat(os.width);
					if(vw != 0){
						var theCol = $(".divCell[col="+col+"]").not('.mergeCell');
						var theNextCol = $(".divCell[col="+(parseInt(col)+1)+"],mergeCell[col="+(parseInt(col)+1)+"]");
						var colWidthSum = parseFloat(theNextCol.css('width'))+parseFloat(os.width)+lastVw;
						if(colWidthSum < parseFloat(s.width) + 1){
							theCol.css('width', (parseFloat(os.width)+lastVw) + 'px');
							theNextCol.css('width', (colWidthSum - (parseFloat(os.width)+lastVw)) + 'px');
							return;
						}else if(s.width < 15){
							theCol.css('height', '15px');
							theNextCol.css('width', (colWidthSum - 15) + 'px');
							return;
						}
						eval("lastChange.col_"+col+"="+vw+";");
						theCol.css('width', parseFloat(s.width) + 'px');
						theNextCol.css('width', (colWidthSum - parseFloat(s.width)) + 'px');
						theNextCol.css('left', (parseFloat(theNextCol.css('left')) + vw - lastVw) + 'px');
						divTableControl.changeRelMergeCell(col,'width',vw - lastVw);
					}
				}
			})
		},500);
	},
	createRow:function(){
		var maxRow = divTableControl.defaultLayout.lastRow;
		var row = maxRow + 1;
		var maxCol = divTableControl.defaultLayout.lastCol;
		var col = 0;
		var top = parseFloat($('#d_0_'+maxCol).css('top'));
		for(var c = 0; c <= maxRow; c++){
			top += parseFloat($('#d_'+c+'_0').css('height'));
		}
		var left = 0;
		var height = divTableControl.defaultLayout.height;
		var width = divTableControl.defaultLayout.width;
		height = parseFloat(height);
		width = parseFloat(width);
		
		//按行按列生成div表格
		for(var y = -1; y < maxCol; y++){
			col = y+1;
			var id = "d"+"_"+row+"_"+col;
			//divTableControl.divIds[divTableControl.divIds.length] = id;
			var currentDiv = $("<div row='"+row+"' col='"+col+"' id='"+id+"' class='divCell' onClick='divTableControl.divCellAddReport(this);'></div>");
			currentDiv.css("top",top+"px").css("left",left+"px")
				.css("height", divTableControl.defaultLayout.height).css("width",((y == -1) ? '20px':divTableControl.defaultLayout.width))
				.css("border-style","solid").css("position","absolute");
			$('#contents').append(currentDiv);
			if(y == -1) {
				currentDiv.css('background-color','rgb(210, 210, 210)');
				currentDiv.css('text-align','center');
			}else{
				currentDiv.addClass('resiz');
			}
			if(y == -1){
				currentDiv.html(row);
			}
			if(y == -1) left += 20;
			else left += width;
		}
		this.setDivCellProperties($('.divCell[row='+row+'].resiz'));
		divTableControl.defaultLayout.lastRow++;
		divTableControl.divInfos.rows++;
	},
	createCol:function(){
		var maxRow = divTableControl.defaultLayout.lastRow;
		var row = 0;
		var maxCol = divTableControl.defaultLayout.lastCol;
		var col = maxCol + 1;
		var left = parseFloat($('#d_'+maxRow+'_0').css('left'));
		for(var c = 0; c <= maxCol; c++){
			left += parseFloat($('#d_0_'+c).css('width'));
		}
		var top = 0;
		var height = divTableControl.defaultLayout.height;
		var width = divTableControl.defaultLayout.width;
		height = parseFloat(height);
		width = parseFloat(width);
		
		//按行按列生成div表格
		for(var x = -1; x < maxRow; x++){
			row = x+1;
			var id = "d"+"_"+row+"_"+col;
			//divTableControl.divIds[divTableControl.divIds.length] = id;
			var currentDiv = $("<div row='"+row+"' col='"+col+"' id='"+id+"' class='divCell' onClick='divTableControl.divCellAddReport(this);'></div>");
			currentDiv.css("top",top+"px").css("left",left+"px")
				.css("height", (x == -1) ? '20px':divTableControl.defaultLayout.height).css("width",width+'px')
				.css("border-style","solid").css("position","absolute");
			$('#contents').append(currentDiv);
			if( x == -1 ) {
				currentDiv.css('text-align','center');
			}
			if(x == -1) {
				currentDiv.css('background-color','rgb(210, 210, 210)');
			}else{
				currentDiv.addClass('resiz');
			}
			if(x == -1){
				currentDiv.html(col);
				top += 20;
			}else top += height;
		}
		this.setDivCellProperties($('.divCell[col='+col+'].resiz'));
		divTableControl.defaultLayout.lastCol++;
		divTableControl.divInfos.cols++;
	},
	divCellAddReport:function(event){
		console.log("test divCellAddReport return");
		return;
		var pop = false;
		if($(event).find('div.singleArea').length == 0) pop = true;
		if(pop) {
			var areaId = addAreaIntoDivCell(event.id);
			$('#'+event.id).css('background-color',"#FFFF88");
			popAddReport($('#'+areaId),function(addedReportName){
				$('#'+event.id).css('background-color',"");
				var divs = addedReportName.divInfos.divs;
			});
		}
	},
	changeRelMergeCell:function(rev,attr,value,currId){
		rev = parseInt(rev);
		var x = attr == 'height'? 'row2' : 'col2';
		var y = attr == 'height'? 'row' : 'col';
		var currDivAttrVal;
		if(currId){
			currDivAttrVal = $('#'+currId).css(attr);
		}
		//调整本列或本行合并格宽高
		var relaMergeCells = $('.mergeCell['+x+'='+rev+']');
		for(var rmc = 0; rmc < relaMergeCells.length; rmc++){
			if($(relaMergeCells[rmc]).attr(x) != rev) continue
			var rmch = parseFloat($(relaMergeCells[rmc]).css(attr));
			$(relaMergeCells[rmc]).css(attr, (rmch + value) + 'px');
		}
		//下一行或一列
		relaMergeCells = $('.mergeCell['+y+'='+(rev+1)+']');
		for(var rmc = 0; rmc < relaMergeCells.length; rmc++){
			if($(relaMergeCells[rmc]).attr(y) != (rev+1)) continue
			var rmch = parseFloat($(relaMergeCells[rmc]).css(attr));
			$(relaMergeCells[rmc]).css(attr, (rmch - value) + 'px');
		}
		
		
		if(currId){
			$('#'+currId).css(attr,currDivAttrVal);
		}
		//调整下一列或下一行合并格宽高
	}
	,
	removeRow:function(id){
		if(!id){
			id = divTableControl.defaultLayout.lastRow; 
		}
		if(id <= 1) {
			return;
		}
		var divs = $('.divCell[row='+id+']');
		//检查列序号是否连续，不连续就有合并格
		var idArray = [];
		for(var c = 0 ; c < divs.length; c++){
			var colid = $(divs[c]).attr("col");
			idArray.push(parseInt(colid));
		}
		idArray.sort(function(a,b){
		    return a-b;
		})
		for(var i = 0 ; i < idArray.length; i++){
			if(idArray[i] != i){
				alert("行中有合并格不能删除");
				return;
			}
		}
		var decreaseHeight = parseFloat($('#d_'+id+'_0').css('height'));
		for(var d = 0; d < divs.length; d++){
			if(divs[d].className.indexOf('mergeCell') > 0){
				alert("行中有合并格不能删除");
				return;
			}else{
				var innerArea = $(divs[d]).find('.singleArea');
				if(innerArea.length > 0) controlUtil.removeArea(innerArea);
//				var mcs = $('.mergeCell');
//				for(var m = 0; m < mcs.length; m++){
//					var c = mcs[m];
//					var row1 = $(c).attr('row');
//					var row2 = $(c).attr('row2');
//					if(row<id<=row2){
//						//缩小合并格
//						var height = parseFloat($(c).css('height')) - decreaseHeight;
//						$(c).css('height',height);
//					}
//				}
			}
		}
		divs.remove();
		divTableControl.defaultLayout.lastRow--;
		divTableControl.divInfos.rows--;
		//moveUpNextRow(startRow,height);
	},
	removeCol:function(id){
		if(!id){
			id = divTableControl.defaultLayout.lastCol; 
		}
		if(id <= 1) {
			return;
		}
		var divs = $('.divCell[col='+id+']');
		//检查列序号是否连续，不连续就有合并格
		var idArray = [];
		for(var c = 0 ; c < divs.length; c++){
			var rowid = $(divs[c]).attr("row");
			idArray.push(parseInt(rowid));
		}
		idArray.sort(function(a,b){
		    return a-b;
		})
		for(var i = 0 ; i < idArray.length; i++){
			if(idArray[i] != i){
				alert("行中有合并格不能删除");
				return;
			}
		}
		var decreaseWidth = parseFloat($('#d_0_'+id).css('width'));
		for(var d = 0; d < divs.length; d++){
			if(divs[d].className.indexOf('mergeCell') > 0){
				alert("列中有合并格不能删除");
				return;
			}else{
				var innerArea = $(divs[d]).find('.singleArea');
				if(innerArea.length > 0) controlUtil.removeArea(innerArea);
			}
		}
		divs.remove();
		divTableControl.defaultLayout.lastCol--;
		divTableControl.divInfos.cols--;
		//moveUpNextCol(startCol,height);
	}
};
}

function popAddReport(div,callback){
	currArea = div;
	var cn = resources.guide.js75;
	while (aly.getRpx(cn + rpxIndex) != null) {
		cn = resources.guide.js75+rpxIndex;
		rpxIndex++;
	}
	cn = '';
	zIndexBak = artDialog.defaults.zIndex;
	var dlg = art.dialog({
		id : dialogCount++,
		title : resources.guide.js114,
	    content: '<div style="margin:0 0 0 30px;"><span id="addReportDs"></span></div>'
			+'<div style="margin:10px;"><input type="text" id="addConfName" placeholder="'+resources.guide.js75+'" style="width:260px;margin:10px 0 0 20px;height:30px;" value="'+cn+'"></div>'
	    	+'<div style="margin:0 10px;"><input type="checkbox" id="addReportChk" style="vertical-align:-2px;">'+resources.guide.js115+'</div>'
	    	+'<div style="margin:0 0 0 30px;"><span id="addReportSpan"></span></div>'
	    	
	    ,ok : function() {
	    	currArea = div;
			var dataSet = selDom2.val();
			if (dataSet == '') {
	    		alert(resources.guide.js116);
	    		return false;
			}
			var ds = aly.getDataSet(dataSet);
			aly.checkDataSet(dataSet);
			if (ds._status != '')
			{
				alert(ds._status);
				return false;
			}
			if (ds.fields == null && ds.type != 6)
			{
				alert(resources.guide.js117);
				return false;
			}


			var n = $.trim($('#addConfName').val());
	    	if (n == '') {
	    		alert(resources.guide.js112);
	    		return false;
	    	}
	    	
	    	if (aly.getRpx(n)) {
	    		alert(resources.guide.js119);
	    		return false;
	    	}
	    	$(currArea).attr("confName",n);
	    	var type = 1;
	    	
	    	if ($('#addReportChk')[0].checked && getSelDom1Value(selDom1) != '') {
	    		type = 2;
	    	} 
	    	//var conff = {type:type,name:n,reportId:'r'+new Date().getTime(),show:1,template:getSelDom1Value(selDom1),lefts:[],tops:[],fields:[],wheres:[],isRowData:1};
			var conff = {
				name:n
				,dataSet:dataSet
				//,dataSetLevel:'none/calc/where/group/having/order'
				,_hasAggr:0//'0/1'
				,_status:''//'为空表示正确，不为空是失效的具体信息'
				,type:type//1自定义分析报表/2模板报表
				,dialog:{
					open:1//0/1
					,top:100+Math.random()*100
					,left:100+Math.random()*200
					,width:500
					,height:400
				}
				,reportId:"rid"+new Date().getTime()
				,structType:1//:单条记录，全是统计字段/2:明细报表/3:分组及交叉报表

				,template:getSelDom1Value(selDom1)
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
					,where:{conf:{}}
					,having:{conf:{}}
					,format:''
					,_finalType:''
					,_parentType:'top/left/field'
					,_fieldType:'group/detail/aggr/analyse'
					,_status:'为空表示正确，不为空是失效的具体信息'
					*/
				]
				,tops:[]
				,fields:[]
				,where:{conf:[]}
				,calcs:[]
			};

			if (type == 2) {
				var desc = existRpxDisc[existRpx.indexOf(getSelDom1Value(selDom1))];
				for (var z=0; z<desc.split(";").length; z++) conff.fields[z] = null;
			}
			rqAnalyse.rpxs.push(conff);
			rqAnalyse.currRpx = n;
	    	artDialog.defaults.zIndex = zIndexBak;
	    	aly.refresh();
	    	if(callback) callback(n,currArea);
	    }
	    ,cancel : function() {
	    	artDialog.defaults.zIndex = zIndexBak;
	    	if(callback) callback();
	    	return true;
	    }
	    ,okVal : resources.guide.js20
	    ,cancelVal : resources.guide.js21
	    ,lock : true
	    ,duration : 0
	    ,width : '330px'
		,height : '150px'
		,opacity : 0.1
		,padding : '2px 2px'
		,zIndex : 41000
	});
	var params = {"enableAtLoad":false};
	var selDom1 = getDIYSelectDom(existRpx.length==0?[""]:existRpx, existRpx.length==0?[resources.guide.js120]:existRpx,"", params );
	selDom1.attr('disabled',true).css({'background-color':'#FFFFFF','border':'1px solid lightgray','color':'#333333','padding':'4px','margin-top':'4px','width':'260px','height':'28px'}).attr('title','').change(function(){
	});
	$('#addReportSpan').append(selDom1);
	$('#addReportChk').change(function(){
		selDom1.attr('disabled',(this.checked?false:true));
		$('#select_box_disp').attr('disabled',(this.checked?false:true));
	});

	var ds = [];
	for (var i=0; i<rqAnalyse.dataSets.length; i++)
	{
		ds[i] = rqAnalyse.dataSets[i].name;
	}
	var selDom2 = getSelectDom(ds.length==0?[""]:ds, ds.length==0?[resources.guide.js121]:ds,"");
	selDom2.css({'background-color':'#FFFFFF','border':'1px solid lightgray','color':'#333333','padding':'4px','margin-top':'4px','width':'260px','height':'28px'}).attr('title','').change(function(){
	});
	$('#addReportDs').append(selDom2);
}

function openMergeDialog(){
	if(!confirm('合并单元格只能保留第一个报表')){
		return;
	}
//	,lock : true
//    ,duration : 0
//    ,width : '500px'
//	,height : '130px'
//	,opacity : 0.1
//	,padding : '2px 2px'
//	,zIndex : 41000
	var dialog = art.dialog({
        title:"合并单元格",
        fixed:true,
        max: false,
        min: false,
        lock: true,
        resize:false,
        cache:false,
        esc:true,
		content:'<form name="mergeForm">'
			+'<table>'
			+'<tr><td>'
			+'起始行<input name="m_row1" type=text value=1 /></br>'
			+'起始列<input name="m_col1" type=text value=1 />'
			+'</td><td>'
			+'结束行<input name="m_row2" type=text value=1 /></br>'
			+'结束列<input name="m_col2" type=text value=2 />'
			+'</td>'
			+'</tr>'
			+'</table>'
			+'</form>',
        ok:function(){
			var mf = $('form[name=mergeForm]')[0];
			var r1 = mf.m_row1.value;
			var c1 = mf.m_col1.value;
			var r2 = mf.m_row2.value;
			var c2 = mf.m_col2.value;
			
			divTableControl.mergeDiv(r1,c1,r2,c2);
	    },
        dblclick:false, //双击不关闭对话框
        okVal : resources.guide.js20
		,zIndex : 41000
    });
   
   // var options = $.extend(defaults, options);

	//var dialog = art.dialog(options);
	return;
}

function splitDiv(){
	if(confirm('拆分合并格会清除其中报表')){
		var defaults = {
	        title:"拆分合并格",
	        fixed:true,
	        max: false,
	        min: false,
	        lock: true,
	        resize:false,
	        cache:false,
	        esc:true,
			content:'<form name="splitForm">'
				+'行号<input name="m_row1" type=text value=1 /></br>'
				+'列号<input name="m_col1" type=text value=1 />'
				+'</form>',
	        ok:function(){
				var mf = $('form[name=splitForm]')[0];
				var r1 = mf.m_row1.value;
				var c1 = mf.m_col1.value;
				divTableControl.splitDiv($('.mergeCell[row='+r1+'][col='+c1+']'));
		    },
	        dblclick:false, //双击不关闭对话框
	        okVal : resources.guide.js20
			,zIndex : 41000
	    };
	   
	    var options = $.extend(defaults, options);
	
		var dialog = art.dialog(options);
		return dialog;
	}
}

function removeReport(reportName){
	try{
		rqAnalyse.rpxs.remove(aly.getRpx(reportName));
		if (rqAnalyse.currRpx == reportName) {
			rqAnalyse.currRpx = '';
		}		
		var reports = aly.cache.reports;
		for (var i=0; i<reports.length; i++) {
			if (reports[i].name == reportName) {
				reports[i].dlg.close();
				reports[i].dlg.DOM.wrap.remove();
				reports.remove(reports[i]);
				break;
			}
		}
		var areas = controlUtil.areas;
		for(var a = 0; a < areas.length; a++){
			if(areas[a].report && areas[a].report == reportName){
				var count = areas[a].id;
				var cellid = areas[a].inDivCell;
				var divs = divTableControl.divInfos.divs;
				for(var d = 0; d < divs.length; d++){
					if(divs[d].id && divs[d].id == cellid){
						divTableControl.divInfos.divs = divs.deleteIndex(d);
						break;
					}
				}
				controlUtil.areas = areas.deleteIndex(a);
				$('#singleArea'+count).remove();
				break;
			}
		}
		
		aly.refresh();
		return true;
	}catch(e){
		return false;
	}
}

function createRow(){
	divTableControl.createRow();
}

function createCol(){
	divTableControl.createCol();
}

function removeRow(){
	divTableControl.removeRow();
}

function removeCol(){
	divTableControl.removeCol();
}

function showRowMenu(e){
	showMenu(0,$(e).attr('row'));
}

function showColMenu(e){
	showMenu(1,$(e).attr('col'));
}

function showMenu(type,id){
	var flag = type == 0 ? 'row':'col';
	var flag2 = type == 0 ? '行':'列';
	var ti = '删除'+flag2;
	var defaults = {
        title:ti,
        fixed:true,
        max: false,
        min: false,
        lock: true,
        resize:false,
        cache:false,
        esc:true,
		content:'<span>确认删除'+flag2+id+'</span>',
        ok:function(){
			var ff = $('form[name='+flag+'Form]')[0];
			var id = ff.id_.value;
			if(type == 0) divTableControl.removeRow(id);
			if(type == 1) divTableControl.removeCol(id);
	    },
        dblclick:false, //双击不关闭对话框
        okVal : resources.guide.js20
    };
   
    var options = $.extend(defaults, options);

	var dialog = art.dialog(options);
	return dialog;
}

function util_removeElmFromArray(arr, index, value){
	var findByValue = false;
	if( arr && arr.length > 0 ){
		if(!index || index < 0){
			findByValue = true;
		}
		
		if(findByValue && value){
			if(! (value in arr)) index = -1;
			else index = arr.indexOf(value);
		}
		
		if(index >= 0){
			return arr.deleteIndex(index);
		}
	}else{
		return;
	}
	
}

function getWidths(){
	var ws = new Array();
	for(var w = 0 ; w <= divTableControl.defaultLayout.lastCol; w++){
		var width = $('#d_0_'+w).css('width');
		ws.push(width);
	}
	return ws;
}

function getHeights(){
	var hs = new Array();
	for(var h = 0 ; h <= divTableControl.defaultLayout.lastRow; h++){
		var height = $('#d_'+h+'_0').css('height');
		hs.push(height);
	}
	return hs;
}

function getIndexOfDivById(cellId){
	if(!divTableControl.divInfos.divs){
		divTableControl.divInfos.divs = new Array();
		return -1;
	}
	for(var j = 0; j < divTableControl.divInfos.divs.length; j++){
		var div1 = divTableControl.divInfos.divs[j];
		if(div1.id = cellId){
			return j;
		}
	}
}

function cleanModeOn(){
	$('.divCell[col=0],.divCell[row=0]').hide();
	$('.divCell,.mergeCell').css('border-style','none');
	$('.singleArea').css('border-style','none');
	$('.ui-icon').hide();
	cleanMode = true;
}

function cleanModeOff(){
	$('.divCell[col=0],.divCell[row=0]').show();
	$('.divCell,.mergeCell').css('border-style','solid');
	$('.singleArea').css('border-style','none');
	$('.ui-icon').show();
	cleanMode = false;
}