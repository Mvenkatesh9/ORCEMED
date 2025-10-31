
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<style>
td, th {
	width: auto !important;
}

.bold {
	font-weight: bold;
	color: #0480ab;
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

#largeModalLabelV, #largeModalLabel {
	display: inline-block;
}
.questions, .questionsA{
	cursor: pointer;
	color: #ff882b;
}
</style>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Subject Visits</span>
	</h2>
	<h5>
		Subject Id: <span style="color: #0480ab"> ${dataList.get(0).getSystemPatId()} </span>
	</h5>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page" style="display: none">
		<li><a href="./dashboard">Home</a></li>
		<li><a href="javascript: history.go(-1)">Subject List</a></li>
		<li class="active">Subject Visits</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">
			<div id="tables" class="resp-tabs-skin-1">
				<ul class="resp-tabs-list">
					<li id="nlist">Visit Table</li>
					<li id="vscrollTable">Log Forms</li>
				</ul>
				<div class="resp-tabs-container">
					<!-- Default Table-->
					<div>
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
								<div class="l-box-header">
									<h2 class="l-box-title">
										<span>Subject Visits </span> Table
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableId" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Visit Name (Type)</th>
												<th>Visit Fill Date</th>
												<!-- <th>Visit Fill Status</th> -->
												<th>SDV Status</th>
												<th>Query Status</th>
												<!-- <th>Download</th> -->
												<!-- <th>Download V</th> -->
											</tr>
										</thead>
										<tbody>
											<c:forEach var="dataList" items="${dataList}">
												<tr>
													<td class="questions" id="${dataList.visitId}">${dataList.visitName}
													<input type="hidden"
														 class="btn "
														value="VIEW FIELDS"></td>
													<%-- <td class="queryOption"><input
														value="${dataList.doctorStatus}" class="qStatus"
														style="display: none"> ${dataList.doctorStatus}</td> --%>
													<td>From: <span class="bold">${dataList.fromDateStr}
													</span> To: <span class="bold">${dataList.toDateStr}</span></td>
													<%-- <td>${dataList.userStatus}</td> --%>
													<td class="checkbox-input checkSDVV"
														id="${dataList.visitId}|${dataList.doctorStatus}"><a
														data-toggle="modal" data-target="#LargeModelInprogressV"
														class="btn-link"> <input type="checkbox"
															${dataList.sdvCheck} /> <span class="checkmark"></span>
													</a></td>
													<td class="queryOption"><input
														value="${dataList.doctorStatus}" class="qStatus"
														style="display: none"> ${dataList.doctorStatus}</td>
													<%-- <td><input type="button" class="download"
														id="${dataList.visitId}|${patientId}|" class="btn "
														value="DOWNLOAD"></td> --%>
													<%-- <td><input type="button" class="downloadV"
														id="${dataList.visitId}|" class="btn "
														value="DOWNLOAD"></td> --%>
											</c:forEach>
										</tbody>
									</table>
								</div>

							</div>
						</div>
						<div id="LargeModelInprogressV" tabindex="-1" role="dialog"
							aria-labelledby="largeModalLabel" aria-hidden="true"
							class="modal fade">
							<div class="modal-dialog modal-lg">
								<div class="modal-content">
									<div class="modal-header">
										<h4 id="largeModalLabelV" class="modal-title">Update SDV
											Status (Visit)</h4>
										<button type="button" data-dismiss="modal" class="close">
											<span aria-hidden="true">X</span><span class="sr-only">Close</span>
										</button>
									</div>

									<div class="form-group row">
										<div class="col-md-12">
											<div class="modal-body">

												<p style="margin-top: 9px;" id="txtSDVV">Are you sure
													you want to update this status</p>

												<form action="../cra/updateSDVByVisit" method="post"
													id="formInprogressV">
													<input name="statusSDVV" id="statusSDVV" type="hidden"
														value="" /> <input name="vstIdSDVV" id="vstIdSDVV"
														type="hidden" value="" /> <input name="patIdSDVV"
														id="patIdSDVV" type="hidden" value="${patientId}" />
												</form>

												<button type="submit" class="btn btn-green"
													id="updateSDVBtnV" value="Submit" form="formInprogressV">Update</button>
											</div>
										</div>
									</div>

								</div>
							</div>
						</div>
					</div>
					<div>
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
								<div class="l-box-header">
									<h2 class="l-box-title">
										<span>Additional Forms </span> Table
									</h2>
									<!-- <input type="button" class="downloadV" id="0" class="btn "
										value="DOWNLOAD"> -->
								</div>
								<div class="l-box-body">
									<table id="dataTableIdN" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Form Name</th>
												<th>Filled Date</th>
												<th>SDV Status</th>
												<th>Query Status</th>
												<!-- <th>View</th> -->
											</tr>
										</thead>
										<tbody>
											<c:forEach var="addDataList" items="${addDataList}">
												<tr>
													<td class="questionsA"
														id="${addDataList.categoryId}"><b>${addDataList.sectionName}</b></td>
													<td>${addDataList.createdDate}</td>
													<td class="checkbox-input checkSDV"
														id="${addDataList.categoryId}|${addDataList.doctorStatus}"><a
														data-toggle="modal" data-target="#LargeModelInprogress"
														class="btn-link"> <input type="checkbox"
															${addDataList.sdvCheck} /> <span class="checkmark"></span>
													</a></td>

													<td class="queryOption"><input
														value="${addDataList.doctorStatus}" class="qStatus"
														style="display: none"> ${addDataList.doctorStatus}</td>
													<%-- <td><input type="button" class="questionsA"
														id="${addDataList.categoryId}" class="btn "
														value="VIEW FIELDS"></td> --%>
											</c:forEach>
										</tbody>
									</table>
									<div id="LargeModelInprogress" tabindex="-1" role="dialog"
										aria-labelledby="largeModalLabel" aria-hidden="true"
										class="modal fade">
										<div class="modal-dialog modal-lg">
											<div class="modal-content">
												<div class="modal-header">
													<h4 id="largeModalLabel" class="modal-title">Update
														SDV Status</h4>
													<button type="button" data-dismiss="modal" class="close">
														<span aria-hidden="true">X</span><span class="sr-only">Close</span>
													</button>
												</div>

												<div class="form-group row">
													<div class="col-md-12">
														<div class="modal-body">

															<p style="margin-top: 9px;" id="txtSDV">Are you sure
																you want to update this status</p>

															<form action="../cra/updateSDVCheck" method="post"
																id="formInprogress">
																<input name="catIdSDV" id="catIdSDV" type="hidden"
																	value="" /> <input name="statusSDV" id="statusSDV"
																	type="hidden" value="" /> <input name="vstIdSDV"
																	id="vstIdSDV" type="hidden" value="0" /> <input
																	name="patIdSDV" id="patIdSDV" type="hidden"
																	value="${patientId}" />
															</form>

															<button type="submit" class="btn btn-green"
																id="updateSDVBtn" value="Submit" form="formInprogress">Update</button>
														</div>
													</div>
												</div>

											</div>
										</div>
									</div>



								</div>

							</div>
						</div>
					</div>
					<form action="../cra/subjectCrf" id="questions" method="get"
						enctype="multipart/form-data">
						<input type="hidden" id=visitId name="visitId" value="" /> <input
							type="hidden" id="patientId" name="patientId"
							value="${patientId}" />
					</form>
					<form action="../cra/subjectAddFields" id="questionsA" method="get"
						enctype="multipart/form-data">
						<input type="hidden" id="categoryIdA" name="categoryIdA" value="" />
						<input type="hidden" id="patientIdA" name="patientIdA"
							value="${patientId}" />
					</form>
					<form action="../cra/PatientVisitReports.xls" id="consolidated"
						method="post" enctype="multipart/form-data">
						<input type="hidden" id="patientIdC" name="patientIdC" value="" />
						<input type="hidden" id="visitIdC" name="visitIdC" value="" />
					</form>
					<form action="../cra/VisitFormReports.xls" id="consolidatedV"
						method="post" enctype="multipart/form-data">
						<input type="hidden" id="visitIdV" name="visitIdV" value="" />
					</form>
				</div>
			</div>
		</div>
	</div>
	<script>
		$(".questions").click(function() {
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				$("#visitId").val(id);
				$("#questions").submit();
			}
		});
		$(document).ready(function() {
			$('#dataTableId').dataTable({
				"order" : []
			});
			var queryVal = document.getElementsByClassName("qStatus");
			var queryOption = document.getElementsByClassName("queryOption");
			for (var i = 0; i < queryVal.length; i++) {
				if (queryVal[i].value == "Query Raised") {
					queryOption[i].style.backgroundColor = "#ff0000";
					queryOption[i].style.color = "#fff";
				}
			}
			
			var userStatusVal = document.getElementsByClassName("userStatus");
			var questionsVal = document.getElementsByClassName("questions");

			for (var i = 0; i < userStatusVal.length; i++) {
				if (userStatusVal[i].value == "SUBMITTED") {
					questionsVal[i].style.display = "block";
				} else {
					questionsVal[i].style.display = "none";
				}
			}
			var patientId = '${patientId}';

		});
		$(".questionsA").click(function() {
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				$("#categoryIdA").val(id);
				$("#questionsA").submit();
			}
		});
		$(".checkSDV").click(function() {
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				var res = id.split("|");
				var catId = res[0];
				var qStatus = res[1];
				var checkbox = $(this).find("input[type='checkbox']");
				//checkbox.attr('checked', !checkbox.attr('checked'));
				$("#catIdSDV").val(catId);
				if (checkbox.is(":checked")) {
					$("#statusSDV").val("false");
				} else {
					$("#statusSDV").val("true");
				}
				if (qStatus == "No Queries") {
					document.getElementById("updateSDVBtn").style.display = "block";
					document.getElementById("txtSDV").innerHTML = "Are you sure you want to update this status ?";
				}
				else{
					document.getElementById("updateSDVBtn").style.display = "none";
					document.getElementById("txtSDV").innerHTML = "Sorry!, This Section should be filled without any queries!";
				}
			}
		});
		$(".checkSDVV").click(function() {
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				var res = id.split("|");
				var catId = res[0];
				var qStatus = res[1];
				var checkbox = $(this).find("input[type='checkbox']");
				$("#vstIdSDVV").val(catId);
				if (checkbox.is(":checked")) {
					$("#statusSDVV").val("false");
				} else {
					$("#statusSDVV").val("true");
				}
				if (qStatus == "No Queries") {
					document.getElementById("updateSDVBtnV").style.display = "block";
					document.getElementById("txtSDVV").innerHTML = "Are you sure you want to update this status ?";
				}
				else{
					document.getElementById("updateSDVBtnV").style.display = "none";
					document.getElementById("txtSDVV").innerHTML = "Sorry!, This Section should be filled without any queries!";
				}
			}
		});
		
		$(".download").click(function() {
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				var res = id.split("|");
				var vstId = res[0];
				var patId = res[1];
				$("#visitIdC").val(vstId);
				$("#patientIdC").val(patId);
				$("#consolidated").submit();
			}
		});
		$(".downloadV").click(function() {
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				var res = id.split("|");
				var vstId = res[0];
				$("#visitIdV").val(vstId);
				$("#consolidatedV").submit();
			}
		});
	</script>

</div>

