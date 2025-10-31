
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<style>
#wrap {
	width: auto;
	height: 1000px;
	padding: 0;
	overflow: scroll;
}

#iframe {
	-ms-zoom: 1.5;
	-ms-transform-origin: 0 0;
	-moz-transform: scale(1.25);
	-moz-transform-origin: 0px 75px;
	-o-transform: scale(1.25);
	-o-transform-origin: 0px 75px;
	-webkit-transform: scale(1.25);
	-webkit-transform-origin: 0 0;
}

#iframe {
	width: 115%;
	height: 1000px;
	overflow: scroll;
}
</style>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>${questionsData.title} Form Fields</span>
	</h2>
	<h5>
		Subject Id: <span style="color: #0480ab"> ${questionsData.getSystemPatId()} </span>
	</h5>
	<ul class="breadcrumb t-breadcrumb-page" style="display: none">
		<li><a href="./dashboard">Home</a></li>
		<li><a href="javascript: history.go(-3)">Patient List</a></li>
		<li><a href="javascript: history.go(-2)">Patient Visits </a></li>
		<li><a href="javascript: history.go(-1)">Patient CRF </a></li>
		<li class="active">Form Fields</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">
			<div id="tables" class="resp-tabs-skin-1">
				<ul class="resp-tabs-list">
					<li id="nlist">Form Fields</li>
				</ul>

				<div class="resp-tabs-container">
					<div>
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
								<div class="l-box-header">
									<h2 class="l-box-title">
										<span>Form Field</span> Table
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableId" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Field Name</th>
												<th>Data Input</th>
												<th id="autofillH">Auto fill Input</th>
												<th>Query Status</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="questionsList"
												items="${questionsData.questions}">
												<tr>
													<td>${questionsList.questionTitle}</td>
													<td>${questionsList.answer}</td>
													<td class="autofillD">${questionsList.questionComments}</td>
													<td class="queryOption">${questionsList.options}<input
														class="qStatus" name="" value="${questionsList.options}"
														style="display: none" /> <input type="button"
														id="${questionsList.questionId}|${questionsList.options}"
														class="raiseQuery" class="btn " value="RAISE QUERY"></td>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
					<form action="../pm/subjectQueries" id="viewQueries" method="get"
						enctype="multipart/form-data">
						<input type="hidden" id="questionId" name="questionId" value="" />
						<input type="hidden" id="patientId" name="patientId"
							value="${patientId}" />
					</form>
					<form action="../pm/subjectFields" id="questions" method="get"
						enctype="multipart/form-data">
						<input type="hidden" id="sectionId" name="sectionId" value="" />
						<input type="hidden" id="categoryId" name="categoryId" value="" />
						<input type="hidden" id="visitId" name="visitId" value="" /> <input
							type="hidden" id="patientId" name="patientId"
							value="${patientId}" />
					</form>


				</div>
			</div>
		</div>
	</div>
	<div class="modal" id="queryModal" tabindex="-1" role="dialog"
		aria-labelledby="exampleModalLabel" aria-hidden="true">

		<div class="modal-dialog modal-lg"
			style="max-height: -webkit-fill-available; overflow: scroll;">
			<div class="modal-content"
				style="background-color: #a2a2a2 !important">
				<div class="modal-header">
					<h5 class="modal-title" id="exampleModalLabel">Raise New Query</h5>
				</div>
				<div class="modal-body">
					<form id="qaiseQueryForm" class="form-horizontal validate"
						role="form" action="../pm/createQuery" method="post"
						enctype="multipart/form-data">

						<div class="form-group row">
							<div class="col-sm-6" style="display: none">
								<!-- Patient Id -->
								<div class="col-sm-8">
									<input type="text" class="form-control" required="required"
										name="patientId" id="patientId" value="${patientId}">
								</div>
							</div>
							<div class="col-sm-6" style="display: none">
								<!-- Visit Id -->
								<div class="col-sm-8">
									<input type="text" class="form-control" required="required"
										name="sectionId" id="sectionId" value="${sectionId}">
								</div>
							</div>
							<div class="col-sm-6" style="display: none">
								<!-- Visit Id -->
								<div class="col-sm-8">
									<input type="text" class="form-control" required="required"
										name="categoryId" id="categoryId" value="${categoryId}">
								</div>
							</div>
							<div class="col-sm-6" style="display: none">
								<!-- Visit Id -->
								<div class="col-sm-8">
									<input type="text" class="form-control" required="required"
										name="visitId" id="visitId" value="${visitId}">
								</div>
							</div>
							<div class="col-sm-6" style="display: none">
								<!-- Question Id -->
								<div class="col-sm-8">
									<input type="text" class="form-control" required="required"
										name="questionId" id="questionIdF" value="">
								</div>
							</div>
							<div class="col-sm-6">
								<label class="col-sm-4 control-label" for="title">Add
									Comments <font color="red">*</font>
								</label>
								<div class="col-sm-8">
									<input type="text" class="form-control" required="required"
										name="comments" id="comments">
								</div>
							</div>

						</div>
						<div class="form-group row">

							<div class="col-sm-6" style="display: none;">
								<label class="col-sm-4 control-label" for="title">Target
									Role <font color="red">*</font>
								</label> <select id="assignedRole" name="assignedRole" class="col-sm-8"
									required="required">
									<option value="SITE">Site User</option>
								</select>
							</div>

						</div>
						<div class="form-group row">
							<div class="col-sm-6">
								<label class="col-sm-4 control-label" for="basicSelect"></label>
								<div class="col-sm-8">
									<button type="submit" class="btn btn-green" id="rejDoc"
										name="buttonName" value="Create" form="qaiseQueryForm">Submit</button>
								</div>
							</div>
						</div>
					</form>
				</div>
				<div class="modal-footer">
					<button type="button" class="closeDialog btn btn-default"
						data-dismiss="modal">Close</button>
				</div>
			</div>
		</div>
	</div>
</div>

<script type="text/javascript">
	$(document).ready(function() {

	/* 	var s = document.getElementById("categoryIdSelect");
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
		    } */
		var patStatusStr = "${patientStatus}";
		var sectionId =  "${sectionId}";
		if (sectionId == 15) {
			var autofillD = document.getElementsByClassName("autofillD");
			var autofillH = document.getElementById("autofillH");
			for (var i = 0; i < autofillD.length; i++) {
				autofillD[i].style.display = "table-cell";
			}
			autofillH.style.display = "table-cell";
		}
		else{
			var autofillD = document.getElementsByClassName("autofillD");
			var autofillH = document.getElementById("autofillH");
			for (var i = 0; i < autofillD.length; i++) {
				autofillD[i].style.display = "none";
			}
			autofillH.style.display = "none";
		}
				var queryVal = document.getElementsByClassName("qStatus");
				var dataLock = '${questionsData.lockStatus}';
				var queryOption = document.getElementsByClassName("queryOption");
				var raiseQuery = document.getElementsByClassName("raiseQuery");
				for (var i = 0; i < queryOption.length; i++) {
					if (queryVal[i].value == "Query Raised") {
						queryOption[i].style.backgroundColor = "#ff0000";
						queryOption[i].style.color = "#fff";
						raiseQuery[i].value = "VIEW QUERY";
						raiseQuery[i].style.color = "#000";
						raiseQuery[i].style.display="block";
						/* if(patStatusStr == "ENROLLED" || patStatusStr == "ONGOING"){
							raiseQuery[i].style.display="block"
						}
						else{
							raiseQuery[i].style.display="none"
							} */
					} else {
						if(dataLock == "No"){
							if(sectionId == 30){
								raiseQuery[i].style.display="none";
							}
							else{
								raiseQuery[i].style.display="block";
								raiseQuery[i].value = "RAISE QUERY";
							}
						}
						else{
							raiseQuery[i].style.display="none";
							}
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
	});
</script>
<script type="text/javascript">
	$(".closeDialog").click(function() {
		var modal = document.getElementById("queryModal");
		modal.style.display = "none";
	})

	$(".details").click(function() {
		var fileUrl = $(this).attr("id");
		var res = fileUrl.split("|");
		var quesId = res[0];
		var qStatus = res[1];
		var imageFile = $('#imageFile');
		var iframe = $('#iframe');
		if(qStatus == "Image"){
			document.getElementById("imageFile").style.display = "block";			
			document.getElementById("iframe").style.display = "none";			
			imageFile.attr('src', quesId);
			}
		else{
			document.getElementById("imageFile").style.display = "none";			
			document.getElementById("iframe").style.display = "block";	
			if(quesId.length > 0){
				quesId = quesId + "#toolbar=0";
				iframe.attr('src', quesId);
				}
			else{
				alert('No File Attached.')
				}		
			}		
	})
</script>


