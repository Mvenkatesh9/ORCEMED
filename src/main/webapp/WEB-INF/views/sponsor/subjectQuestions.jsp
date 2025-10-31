
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>

<div class="l-page-header">
	<h2 class="l-page-title">
		<span>${questionsData.title} Form Fields</span>
	</h2>
	<h5>Subject Id: <span style="color:#0480ab"> ${dataList.get(0).getSystemPatId()} </span></h5>
	<ul class="breadcrumb t-breadcrumb-page" style="display: none">
		<li><a href="./dashboard">Home</a></li>
		<li><a href="javascript: history.go(-3)">Subjects List</a></li>
		<li><a href="javascript: history.go(-2)">Subjects Visits</a></li>
		<li><a href="javascript: history.go(-1)">Subjects CRF</a></li>	
		
		<li class="active">Form Fields</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">
			<div id="tables" class="resp-tabs-skin-1">
				<ul class="resp-tabs-list">
					<li id="nlist">${questionsData.title} Form Fields</li>
				</ul>

				<div class="resp-tabs-container">
					<div>
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
							<div class="l-box-body l-spaced" id= "multiform">
								<h4>Select the Form</h4>
								<select name="categoryIdSelect" id="categoryIdSelect"
									style="width: 100%; padding: 10px;" required="required" onchange="getSubjectFilterData()">
									<c:forEach var="dataList" items="${dataList}">
										<option value="${dataList.sectionId}|${dataList.categoryId}|${dataList.visitId}">${dataList.visitName} - ${dataList.createdDate}</option>
									</c:forEach>
								</select>
							</div>
								<div class="l-box-header">
									<h2 class="l-box-title">
										<span>Form Field</span> Table
									</h2>
								</div>
								
								<div class="l-box-body">
									<table id="dataTableId" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr style="">
												<th>Field Name</th>
												<th>Data Input</th>

											</tr>
										</thead>
										<tbody>
											<c:forEach var="questionsList"
												items="${questionsData.questions}">
												<tr>
													<td>${questionsList.questionTitle}</td>
													<td><strong>${questionsList.answer} </strong></td>
 													</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
	
</div>

<script type="text/javascript">
	$(document).ready(function() {
		var s = document.getElementById("categoryIdSelect");
		var multiform = document.getElementById("multiform");
		
		if(s.length > 1){
			multiform.style.display = "block";
			}
		else{
			multiform.style.display = "none";
			}
		var valueStr = ${sectionId} + "|" + ${categoryId} + "|" + ${visitId};
		
		 for ( var i = 0; i < s.options.length; i++ ) {
		        if ( s.options[i].value == valueStr) {
		            s.options[i].selected = true;
		        }
		    }
		    
		var queryVal = document.getElementsByClassName("qStatus");
		var queryOption = document.getElementsByClassName("queryOption");
		var raiseQuery = document.getElementsByClassName("raiseQuery");
		for (var i = 0; i < queryOption.length; i++) {
			if (queryVal[i].value == "Query Raised") {
				queryOption[i].style.backgroundColor = "#ff0000";
				queryOption[i].style.color = "#fff";
				raiseQuery[i].value = "VIEW QUERY";
				raiseQuery[i].style.color = "#000";
			} else {
				raiseQuery[i].value = "RAISE QUERY";
			}
		}
		$('#dataTableId').dataTable({
			"order" : []
		});
	});
</script>

<script type="text/javascript">
	$(".raiseQuery").click(function() {
		var modal = document.getElementById("queryModal");
		var id = $(this).attr("id");
		if (id == '' || id === undefined) {
			alert("Please select a Site Id");
		} else {
			var res = id.split("|");
			var quesId = res[0];
			var qStatus = res[1];
			if (qStatus == "Query Raised") {
				modal.style.display = "none";
				$("#questionId").val(quesId);
				$("#viewQueries").submit();
			} else {
				modal.style.display = "block";
				$("#questionIdF").val(quesId);
			}
		}
	})
</script>
<script type="text/javascript">
	$(".closeDialog").click(function() {
		var modal = document.getElementById("queryModal");
		modal.style.display = "none";
	})
</script>
<script>
function getSubjectFilterData(){
	var select = document.getElementById("categoryIdSelect").value;
	var res = select.split("|");
	var secId = res[0];
	var catId = res[1];
	var vstId = res[2];
	$("#visitId").val(vstId);
	$("#sectionId").val(secId);
	$("#categoryId").val(catId);
	$("#questions").submit();
}
	</script>


