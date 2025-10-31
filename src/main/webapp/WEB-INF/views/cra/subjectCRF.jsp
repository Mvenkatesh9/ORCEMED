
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
</style>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Subject CRF - ${visitName}</span>
	</h2>
	<h5>
		Subject Id: <span style="color: #0480ab"> ${dataList.get(0).getSystemPatId()} </span>
	</h5>

	<ul class="breadcrumb t-breadcrumb-page" style="display: none">
		<li><a href="./dashboard">Home</a></li>
		<li><a href="javascript: history.go(-2)">Patient List</a></li>
		<li><a href="javascript: history.go(-1)">Patient Visits </a></li>
		<li class="active">Patient CRF</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">
			<div id="tables" class="resp-tabs-skin-1">
				<ul class="resp-tabs-list">
					<li id="nlist">CRF Category List</li>
					<li id="vscrollTable">Source Documents</li>
				</ul>
				<div class="resp-tabs-container">
					<!-- Default Table-->
					<div>
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
								<div class="l-box-header">
									<h2 class="l-box-title">
										<span>Subject CRF </span> Table
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableId" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Form Name</th>
												<th>Fill Status</th>
												<th>SDV Status</th>
												<th>Query Status</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="dataList" items="${dataList}">
												<tr>
													<td class="questions" id="${dataList.sectionId}|${dataList.categoryId}|${dataList.visitId}">${dataList.sectionName}
														<!-- <input type="button"
														class="questions"
														class="btn " value="VIEW FIELDS"> -->
														</td>
													<td>${dataList.userStatus}<input class="userStatus"
														name="" value="${dataList.userStatus}"
														style="display: none" />
														<input class="sectionName"
														name="" value="${dataList.sectionName}"
														style="display: none" />
													</td>
													<td class="checkbox-input checkSDV"
														id="${dataList.categoryId}|${dataList.doctorStatus}|${dataList.userStatus}"><a
														data-toggle="modal" data-target="#LargeModelInprogress"
														class="btn-link"> <input type="checkbox"
															${dataList.sdvCheck} /> <span class="checkmark"></span>
													</a></td>
													
													<td class="queryOption"><input
														value="${dataList.doctorStatus}" class="qStatus"
														style="display: none"> ${dataList.doctorStatus}</td>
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
																	id="vstIdSDV" type="hidden" value="" /> <input
																	name="patIdSDV" id="patIdSDV" type="hidden" value="" />
															</form>

															<button type="submit" class="btn btn-green"
																id="updateSDVBtn" value="Submit" form="formInprogress">Update</button>
														</div>
													</div>
												</div>

											</div>
										</div>
									</div>
									<div id="LargeModelInprogressN" tabindex="-1" role="dialog"
										aria-labelledby="largeModalLabel" aria-hidden="true"
										class="modal fade">
										<div class="modal-dialog modal-lg">
											<div class="modal-content">
												<div class="modal-header">
													<h4 class="modal-title">Update Data Lock Status</h4>
													<button type="button" data-dismiss="modal" class="close">
														<span aria-hidden="true">X</span><span class="sr-only">Close</span>
													</button>
												</div>

												<div class="form-group row">
													<div class="col-md-12">
														<div class="modal-body">
															<p style="margin-top: 9px;" id="txtLock">Are you sure
																you want to update this status</p>

															<form action="../cra/updateDataLock" method="post"
																id="formInprogressN">
																<input name="catIdLock" id="catIdLock" type="hidden"
																	value="" /> <input name="statusLock" id="statusLock"
																	type="hidden" value="" /> <input name="vstIdLock"
																	id="vstIdLock" type="hidden" value="" /> <input
																	name="patIdLock" id="patIdLock" type="hidden" value="" />
															</form>

															<button type="submit" class="btn btn-green"
																id="updateLockBtn" value="Submit" form="formInprogressN">Update</button>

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
					<div>
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
								<div class="l-box-header">
									<h2 class="l-box-title">
										<span>Source Documents </span> Table
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableIdN" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Section / Form Name</th>
												<th>Document Name</th>
												<th>Uploaded Date</th>
												<th>View</th>

											</tr>
										</thead>
										<tbody>
											<c:forEach var="docList" items="${docList}">
												<tr>
													<td>${docList.sectionName}</td>
													<td>${docList.title}</td>
													<td>${docList.createdDate}</td>
													<td><a href="${docList.fileUrl}" target="_blank">View</a></td>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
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
	<script>
		$(".questions").click(function() {
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				var res = id.split("|");
				var secId = res[0];
				var catId = res[1];
				var vstId = res[2];
				$("#visitId").val(vstId);
				$("#sectionId").val(secId);
				$("#categoryId").val(catId);
				$("#questions").submit();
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
				var fillStatus = res[2];
				var checkbox = $(this).find("input[type='checkbox']");
				//checkbox.attr('checked', !checkbox.attr('checked'));
				$("#catIdSDV").val(catId);
				if (checkbox.is(":checked")) {
					$("#statusSDV").val("false");
				} else {
					$("#statusSDV").val("true");
				}
				if (qStatus == "No Queries" && fillStatus == "SUBMITTED") {
					document.getElementById("updateSDVBtn").style.display = "block";
					document.getElementById("txtSDV").innerHTML = "Are you sure you want to update this status ?";
				}
				else{
					document.getElementById("updateSDVBtn").style.display = "none";
					document.getElementById("txtSDV").innerHTML = "Sorry!, This Section should be filled without any queries!";
				}
			}
		});
		$(".checkLock").click(function() {
			
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				var res = id.split("|");
				var catId = res[0];
				var qStatus = res[1];
				var fillStatus = res[2];
				var checkbox = $(this).find("input[type='checkbox']");
				//checkbox.attr('checked', !checkbox.attr('checked'));
				$("#catIdLock").val(catId);
				if (checkbox.is(":checked")) {
					$("#statusLock").val("false");
				} else {
					$("#statusLock").val("true");
				}
				if (qStatus == "No Queries" && fillStatus == "SUBMITTED") {
					document.getElementById("updateLockBtn").style.display = "block";
					document.getElementById("txtLock").innerHTML = "Are you sure you want to update this status ?";
				}
				else{
					document.getElementById("updateLockBtn").style.display = "none";
					document.getElementById("txtLock").innerHTML = "Sorry!, This Section should be filled without any queries!";
				}
			}
		});
	</script>

	<script type="text/javascript">
		$(document).ready(function() {
			var queryVal = document.getElementsByClassName("qStatus");
			var queryOption = document.getElementsByClassName("queryOption");
			for (var i = 0; i < queryVal.length; i++) {
				if (queryVal[i].value == "Query Raised") {
					queryOption[i].style.backgroundColor = "#ff0000";
					queryOption[i].style.color = "#fff";
				}
			}
			
			var userStatusVal = document.getElementsByClassName("userStatus");
			var sectionNameVal = document.getElementsByClassName("sectionName");
			var questionsVal = document.getElementsByClassName("questions");
			var checkLockVal = document.getElementsByClassName("checkSDV");
			for (var i = 0; i < userStatusVal.length; i++) {
				if (userStatusVal[i].value == "SUBMITTED") {
					questionsVal[i].style.color = "#ff882b";
					questionsVal[i].style.cursor = "pointer";
				} else {
					if (sectionNameVal[i].value.includes("Questionnaire Score") || sectionNameVal[i].value.includes("Randomization criteria assessment")) {
						questionsVal[i].style.display = "block";
						checkLockVal[i].style.pointerEvents = "none";
					}else{
						questionsVal[i].style.color = "#7e7a77";
						questionsVal[i].style.cursor = "context-menu";
						checkLockVal[i].style.pointerEvents = "visible";
					}
				}
			}
			var patientId = '${patientId}';
			var visitId = '${visitId}';
			$("#patIdSDV").val(patientId);
			$("#vstIdSDV").val(visitId);
			$("#patIdLock").val(patientId);
			$("#vstIdLock").val(visitId);

			$('#dataTableId').dataTable({
				"order" : [],
				aLengthMenu: [
			        [25, 50, 100, 200, -1],
			        [25, 50, 100, 200, "All"]
			    ],
			    iDisplayLength: -1
			});
		});
	</script>
</div>

