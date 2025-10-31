
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<style>
td, th {
	width: max-content !important;
	font-weight: 600;
	font-size: 16px;
}

.checkbox-input {
	text-align: center;
}

/* The container */
.checkbox-input {
	position: relative;
	padding-left: 35px;
	margin-bottom: 12px;
	cursor: pointer;
	font-size: 22px;
	-webkit-user-select: none;
	-moz-user-select: none;
	-ms-user-select: none;
	user-select: none;
}

/* Hide the browser's default checkbox */
.checkbox-input input {
	position: absolute;
	opacity: 0;
	cursor: pointer;
	height: 0;
	width: 0;
}

/* Create a custom checkbox */
.checkmark {
	position: absolute;
	top: 6px;
	left: 45%;
	height: 30px;
	width: 30px;
	background-color: #eee;
}

/* On mouse-over, add a grey background color */
.checkbox-input:hover input ~ .checkmark {
	background-color: #ccc;
}

/* When the checkbox is checked, add a blue background */
.checkbox-input input:checked ~ .checkmark {
	background-color: #2196F3;
}

/* Create the checkmark/indicator (hidden when not checked) */
.checkmark:after {
	content: "";
	position: absolute;
	display: none;
}

/* Show the checkmark when checked */
.checkbox-input input:checked ~ .checkmark:after {
	display: block;
}

/* Style the checkmark/indicator */
.checkbox-input .checkmark:after {
	left: 10px;
	top: 6px;
	width: 8px;
	height: 14px;
	border: solid white;
	border-width: 0 3px 3px 0;
	-webkit-transform: rotate(45deg);
	-ms-transform: rotate(45deg);
	transform: rotate(45deg);
}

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

.modal-footer {
	border-top: 1px solid #ffffff;
}

.modal-title {
	text-align: center;
}
</style>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>${questionsData.title} Form Fields</span>
	</h2>
	<h5>
		Subject Id: <span style="color: #0480ab">
			${questionsData.getSystemPatId()} </span>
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
												<th>Query Text</th>
												<th>Query Status</th>
												<th>SDV Status</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="questionsList"
												items="${questionsData.questions}">
												<tr class="rowData"
													style="${questionsList.visibility eq 'INVISIBLE' ? 'display:none;' : ''}">
													<td>${questionsList.questionTitle}</td>
													<td>${questionsList.answer}</td>
													<td>${questionsList.queryText}</td>
													<td class="queryOption">${questionsList.options}<br>
														<input class="qStatus" name=""
														value="${questionsList.options}" style="display: none" />
														<input type="button"
														id="${questionsList.questionId}|${questionsList.options}|${questionsList.queryId}"
														class="raiseQuery" class="btn " value="RAISE QUERY"><br>
														<input type="button" class="closeQuery"
														id="${questionsList.queryId}" class="btn "
														value="CANCEL QUERY"></td>
													<td class="checkbox-input checkSDV"
														id="${questionsList.categoryId}|${questionsList.questionId}|${questionsList.options}"><a
														data-toggle="modal" data-target="#LargeModelInprogress"
														class="btn-link"> <input type="checkbox"
															${questionsList.sdvCheck} /> <span class="checkmark"></span>
													</a></td>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
							<div class="l-box" id="tab1" style="display: none">
								<div class="l-box-header">
									<h2 class="l-box-title" style="color: #bc2309">
										<span>Details (Medical History): Table</span>
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableId1" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Medical Term</th>
												<th>Disease/Disorder/Condition</th>
												<th>Start Date</th>
												<th>History Status</th>
												<th>Resolution Date</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="questionsList" items="${questionsData.tab1}">
												<tr>
													<td>${questionsList.medical}</td>
													<td>${questionsList.disease}</td>
													<td>${questionsList.startDate}</td>
													<td>${questionsList.hisStatus}</td>
													<td>${questionsList.stopDate}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
							<div class="l-box" id="tab2" style="display: none">
								<div class="l-box-header">
									<h2 class="l-box-title" style="color: #bc2309">
										<span>Prior treatments used on the DFU for up to 1
											year: Table</span>
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableId2" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Location of DFU</th>
												<th>Wagner Grade</th>
												<th>Level of Tissue Exposed</th>
												<th>Left Foot / Right Foot</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="questionsList" items="${questionsData.tab2}">
												<tr>
													<td>${questionsList.location}</td>
													<td>${questionsList.wagner}</td>
													<td>${questionsList.level}</td>
													<td>${questionsList.foot}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
							<div class="l-box" id="tab3" style="display: none">
								<div class="l-box-header">
									<h2 class="l-box-title" style="color: #bc2309">
										<span>Does the subject have a history of recurrent
											DFUs?: Table</span>
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableId3" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Left Foot / Right Foot</th>
												<th>Start Date</th>
												<th>Stop Date</th>

											</tr>
										</thead>
										<tbody>
											<c:forEach var="questionsList" items="${questionsData.tab3}">
												<tr>
													<td>${questionsList.foot}</td>
													<td>${questionsList.startDate}</td>
													<td>${questionsList.stopDate}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
							<div class="l-box" id="tab4" style="display: none">
								<div class="l-box-header">
									<h2 class="l-box-title" style="color: #bc2309">
										<span>History of any amputations (level and number) in
											the study foot and contralateral foot or leg: Table</span>
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableId4" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Left Foot / Right Foot</th>
												<th>Level of Amputation</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="questionsList" items="${questionsData.tab4}">
												<tr>
													<td>${questionsList.foot}</td>
													<td>${questionsList.level}</td>

												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
							<div class="l-box" id="tab5" style="display: none">
								<div class="l-box-header">
									<h2 class="l-box-title" style="color: #bc2309">
										<span>History of any significant foot deformities,
											dermatological abnormalities, fungal lesions, or other
											findings.  : Table</span>
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableId5" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Left Foot / Right Foot</th>
												<th>Specify Abnormality</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="questionsList" items="${questionsData.tab5}">
												<tr>
													<td>${questionsList.foot}</td>
													<td>${questionsList.level}</td>

												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
							<div class="l-box" id="tab6" style="display: none">
								<div class="l-box-header">
									<h2 class="l-box-title" style="color: #bc2309">
										<span>Complete Metabolic Panel (CMP) : Table </span>
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableId6" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Test Name</th>
												<th>Result</th>
												<th>Unit</th>
												<th>Normal Range</th>
												<th>Clinically Significant?</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="questionsList" items="${questionsData.tab6}">
												<tr>
													<td>${questionsList.test}</td>
													<td>${questionsList.result}</td>
													<td>${questionsList.unit}</td>
													<td>${questionsList.range}</td>
													<td>${questionsList.clinical}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
							<div class="l-box" id="tab7" style="display: none">
								<div class="l-box-header">
									<h2 class="l-box-title" style="color: #bc2309">
										<span>Hematology Panel : Table</span>
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableId7" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Test Name</th>
												<th>Result</th>
												<th>Unit</th>
												<th>Normal Range</th>
												<th>Clinically Significant?</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="questionsList" items="${questionsData.tab7}">
												<tr>
													<td>${questionsList.test}</td>
													<td>${questionsList.result}</td>
													<td>${questionsList.unit}</td>
													<td>${questionsList.range}</td>
													<td>${questionsList.clinical}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
							<div class="l-box" id="tab8" style="display: none">
								<div class="l-box-header">
									<h2 class="l-box-title" style="color: #bc2309">
										<span>Lipid Panel : Table </span>
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableId8" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Test Name</th>
												<th>Result</th>
												<th>Unit</th>
												<th>Normal Range</th>
												<th>Clinically Significant?</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="questionsList" items="${questionsData.tab8}">
												<tr>
													<td>${questionsList.test}</td>
													<td>${questionsList.result}</td>
													<td>${questionsList.unit}</td>
													<td>${questionsList.range}</td>
													<td>${questionsList.clinical}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
					<%-- <form action="../cra/subjectQueries" id="viewQueries" method="get"
						enctype="multipart/form-data">
						<input type="hidden" id="questionId" name="questionId" value="" />
						<input type="hidden" id="patientId" name="patientId"
							value="${patientId}" />
					</form> --%>
					<form action="../cra/queryDetails" id="viewQueries" method="get"
						enctype="multipart/form-data">
						<input type="hidden" id="queryId" name="queryId" value="" />
					</form>
					<form action="../cra/subjectFields" id="questions" method="get"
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
	<div class="modal" id="queryCloseModal" tabindex="-1" role="dialog"
		aria-labelledby="exampleModalLabel" aria-hidden="true">

		<div class="modal-dialog modal-lg"
			style="max-height: -webkit-fill-available; overflow: scroll;">
			<div class="modal-content"
				style="background-color: #a2a2a2 !important">
				<div class="modal-header">
					<h4 class="modal-title" id="exampleModalLabel">Cancel Query</h4>
				</div>
				<div class="modal-body">

					<div class="col-sm-6" style="display: none">
						Visit Id
						<div class="col-sm-8">
							<input type="text" class="form-control" required="required"
								name="queryIdD" id="queryIdD" value="">
						</div>
					</div>
					<div class="col-sm-12" style="margin-bottom: 20px">
						<label class="col-sm-3 control-label" for="title">Add
							Comments to Cancel<font color="red">*</font>
						</label>
						<div class="col-sm-9">
							<input type="text" class="form-control" required="required"
								name="comments" id="comments">
						</div>
					</div>
					<div class="col-sm-12" style="text-align: center">
						<button type="submit" class="btn btn-green"
							onclick="submitSDVCheck()" id="updateSDVBtn" value="Submit"
							form="formInprogressS">Update</button>
					</div>

				</div>
				<div class="modal-footer">
					<button type="button" class="closeDialog btn btn-default"
						data-dismiss="modal">Close</button>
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
						role="form" action="../cra/createQuery" method="post"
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
							<div class="col-sm-12">
								<label class="col-sm-3 control-label" for="title">Add
									Comments <font color="red">*</font>
								</label>
								<div class="col-sm-9">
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
							<div class="col-sm-12">
								<label class="col-sm-6 control-label" for="basicSelect"></label>
								<div class="col-sm-6">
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
	<div id="LargeModelInprogress" tabindex="-1" role="dialog"
		aria-labelledby="largeModalLabel" aria-hidden="true"
		class="modal fade">
		<div class="modal-dialog modal-lg">
			<div class="modal-content">
				<div class="modal-header">
					<h4 id="largeModalLabel" class="modal-title">Update SDV Status</h4>
					<button type="button" data-dismiss="modal" class="close">
						<span aria-hidden="true">X</span><span class="sr-only">Close</span>
					</button>
				</div>

				<div class="form-group row">
					<div class="col-md-12">
						<div class="modal-body">

							<p style="margin-top: 9px;" id="txtSDV">Are you sure you want
								to update this status</p>

							<form action="../cra/updateSDVCheckQ" method="post"
								id="formInprogressQ">
								<input name="catIdSDV" id="catIdSDV" type="hidden"
									value="${categoryId}" /> <input name="statusSDV"
									id="statusSDV" type="hidden" value="" /> <input
									name="questionIdSDV" id="questionIdSDV" type="hidden" value="" />
								<input name="vstIdSDV" id="vstIdSDV" type="hidden"
									value="${visitId}" /> <input name="sectIdSDV" id="sectIdSDV"
									type="hidden" value="${sectionId}" /> <input name="patIdSDV"
									id="patIdSDV" type="hidden" value="${patientId}" />
							</form>

							<button type="submit" class="btn btn-green" id="updateSDVBtnQ"
								value="Submit" form="formInprogressQ">Update</button>
						</div>
					</div>
				</div>

			</div>
		</div>
	</div>
</div>

<script type="text/javascript">
	$(document).ready(
			function() {

				/* document.addEventListener("DOMContentLoaded", function () {
				    document.querySelectorAll("tr.rowData").forEach(function (row) {
				      const input = row.querySelector(".vst");
				      if (input && input.value.toLowerCase() === "invisible") {
				        row.style.display = "none";
				      }
				    });
				  }); */
				/* var s = document.getElementById("categoryIdSelect");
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
				$('#dataTableId1').dataTable({
					"order" : []
				});
				$('#dataTableId2').dataTable({
					"order" : []
				});
				$('#dataTableId3').dataTable({
					"order" : []
				});
				$('#dataTableId4').dataTable({
					"order" : []
				});
				$('#dataTableId5').dataTable({
					"order" : []
				});
				$('#dataTableId6').dataTable({
					"order" : []
				});
				$('#dataTableId7').dataTable({
					"order" : []
				});
				$('#dataTableId8').dataTable({
					"order" : []
				});
				var sectionId = "${sectionId}";

				if (sectionId == 7) { //Medical
					document.getElementById("tab1").style.display = "block";
				}
				if (sectionId == 8) {
					document.getElementById("tab2").style.display = "block";
					document.getElementById("tab3").style.display = "block";
					document.getElementById("tab4").style.display = "block";
					document.getElementById("tab5").style.display = "block";
				}
				if (sectionId == 18) {
					document.getElementById("tab6").style.display = "block";
					document.getElementById("tab7").style.display = "block";
					document.getElementById("tab8").style.display = "block";
				}
				var patStatusStr = "${patientStatus}";
				var queryVal = document.getElementsByClassName("qStatus");
				var dataLock = '${questionsData.lockStatus}';
				var queryOption = document
						.getElementsByClassName("queryOption");
				var raiseQuery = document.getElementsByClassName("raiseQuery");
				var closeQuery = document.getElementsByClassName("closeQuery");
				for (var i = 0; i < queryOption.length; i++) {
					if (queryVal[i].value == "Open Query"
							|| queryVal[i].value == "Answered Query") {
						raiseQuery[i].value = "VIEW QUERY";
						raiseQuery[i].style.color = "#000";
						closeQuery[i].style.color = "#000";
						raiseQuery[i].style.display = "block";
						if (queryVal[i].value == "Open Query") {
							queryOption[i].style.backgroundColor = "#ff0000";
							queryOption[i].style.color = "#fff";
						} else {
							queryOption[i].style.backgroundColor = "#098cd0";
							queryOption[i].style.color = "#fff";
						}
						closeQuery[i].style.display = "block";
					} else {
						if (dataLock == "No") {
							raiseQuery[i].style.display = "block";
							closeQuery[i].style.display = "none";
							raiseQuery[i].value = "RAISE QUERY";
						} else {
							raiseQuery[i].style.display = "none"
							closeQuery[i].style.display = "none";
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
			var queryId = res[2];
			if (qStatus == "Open Query" || qStatus == "Answered Query") {
				modal.style.display = "none";
				$("#questionId").val(quesId);
				$("#queryId").val(queryId);
				$("#viewQueries").submit();
			} else {
				modal.style.display = "block";
				$("#questionIdF").val(quesId);
			}
		}
	});
	$(".closeQuery").click(function() {
		var modal = document.getElementById("queryCloseModal");
		var id = $(this).attr("id");
		if (id == '' || id === undefined) {
			alert("Please select a Site Id");
		} else {
			var queryId = document.getElementById("queryIdD");
			queryId.value = id;
			modal.style.display = "block";
		}
	});
</script>
<script type="text/javascript">
	$(".closeDialog").click(function() {
		var modal = document.getElementById("queryModal");
		modal.style.display = "none";
		var queryCloseModal = document.getElementById("queryCloseModal");
		queryCloseModal.style.display = "none";
	})

	$(".details").click(function() {
		var fileUrl = $(this).attr("id");
		var res = fileUrl.split("|");
		var quesId = res[0];
		var qStatus = res[1];
		var imageFile = $('#imageFile');
		var iframe = $('#iframe');
		if (qStatus == "Image") {
			document.getElementById("imageFile").style.display = "block";
			document.getElementById("iframe").style.display = "none";
			imageFile.attr('src', quesId);
		} else {
			document.getElementById("imageFile").style.display = "none";
			document.getElementById("iframe").style.display = "block";
			if (quesId.length > 0) {
				quesId = quesId + "#toolbar=0";
				iframe.attr('src', quesId);
			} else {
				alert('No File Attached.')
			}
		}
	});
	function submitSDVCheck() {
		var queryIdD = document.getElementById("queryIdD").value;
		var comments = document.getElementById("comments").value;
		$.ajax({
			url : 'deleteQuery',
			type : 'POST',
			data : 'queryIdD=' + queryIdD + '&comments=' + comments,
			success : function(data) {
				alert("Updated Successfully!");
				comments.value = "";
				var modal = document.getElementById("queryCloseModal");
				modal.style.display = "none";
				location.reload();
			},
			error : function(e) {
			}
		});
	};
	$(".checkSDV")
			.click(
					function() {
						var id = $(this).attr("id");
						if (id == '' || id === undefined) {
							alert("Please select a Section Id");
						} else {
							var res = id.split("|");
							var catId = res[0];
							var questId = res[1];
							var qStatus = res[2];
							var checkbox = $(this).find(
									"input[type='checkbox']");
							//checkbox.attr('checked', !checkbox.attr('checked'));
							$("#catIdSDV").val(catId);
							$("#questionIdSDV").val(questId);
							if (checkbox.is(":checked")) {
								$("#statusSDV").val("false");
							} else {
								$("#statusSDV").val("true");
							}
							var dataLock = '${questionsData.lockStatus}';
							if (qStatus == "No Queries" && dataLock == "No") {
								document.getElementById("updateSDVBtnQ").style.display = "block";
								document.getElementById("txtSDV").innerHTML = "Are you sure you want to update this status ?";
							} else {
								document.getElementById("updateSDVBtnQ").style.display = "none";
								document.getElementById("txtSDV").innerHTML = "Sorry!, This Section should be filled without any queries!";
							}
						}
					});
</script>


