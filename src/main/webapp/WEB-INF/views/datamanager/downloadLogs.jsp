
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<style>
.questions {
	float: right;
}

.demographic {
	float: right;
}

.bootstrap-select:not([class*="col-"]):not([class*="form-control"]):not(.input-group-btn)
	{
	width: 100% !important;
	border: 1px solid #ced4da !important;
	border-radius: 0.25rem;
	transition: border-color .15s ease-in-out, box-shadow .15s ease-in-out;
	height: calc(2.25rem + 20px) !important;
}

.bootstrap-select .dropdown-menu {
	min-width: 100% !important;
}

#patientId {
	min-height: 300px;
}
</style>

<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-select/1.13.1/css/bootstrap-select.css" />

<script
	src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-select/1.13.1/js/bootstrap-select.min.js"></script>

<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Downloaded Report Logs</span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page" style="display: none">
		<li><a href="./dashboard">Home</a></li>
		<li class="active">Downloaded Report Logs</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">
			<div id="tables" class="resp-tabs-skin-1">
				<ul class="resp-tabs-list">
					<li id="nlist">Logs Table</li>
					<li id="vscrollTable">Create New Download</li>
				</ul>
				<div class="resp-tabs-container">
					<!-- Default Table-->
					<div>
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
								<!-- <div class="l-box-header">
									<h2 class="l-box-title">
										<span>Downloaded Report Logs</span> Table
									</h2>
								</div> -->
								<div class="l-box-body">
									<table id="dataTableId" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Report</th>
												<th>User Name</th>
												<th>Requested Date</th>
												<th>Status</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="dataList" items="${dataList}">
												<tr>
													<td>${dataList.category}</td>
													<td>${dataList.userName}</td>
													<td>${dataList.createdDate}</td>
													<td class="qLyt"><input value="${dataList.status}"
														class="qStatus" style="display: none">${dataList.status}
														<a href="${dataList.fileUrl}" target="_blank"
														class="btn btn-green download">DOWNLOAD</a></td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
					<div class="l-row l-spaced-bottom">
						<div class="l-box">
							<div class="l-box-header">
								<h2 class="l-box-title">
									<span>Create</span> New Download
								</h2>
							</div>
							<div class="l-box-body l-spaced">
								<form id="create" class="form-horizontal validate" role="form"
									action="../datamanager/createNewDownload" method="post"
									enctype="multipart/form-data">
									<div class="form-group row">

										<div class="col-sm-12">
											<label class="col-sm-2 control-label" for="title">Category<font
												color="red">*</font></label>
											<div class="col-sm-10">
												<select name="category" id="category" class="form-control"
													required="required" onchange="catChange()">
													<option value="Audit Log">Audit Log</option>
													<option value="Form Wise">Form Report</option>
													<option value="Patient">Patient Consolidated Data</option>
													<option value="Query">Queries</option>
													<option value="Consolidated">Consolidated</option>
												</select>
											</div>
										</div>
									</div>
									<div class="form-group row" id="dates" style="display: block;">
										<div class="col-sm-5">
											<label class="col-sm-4 control-label" for="title">Start
												Date<font color="red">*</font>
											</label>
											<div class="col-sm-8">
												<input type="date" class="form-control" name="startDate"
													id="startDate" value="">
											</div>
										</div>
										<div class="col-sm-5">
											<label class="col-sm-4 control-label" for="title">End
												Date<font color="red">*</font>
											</label>
											<div class="col-sm-8">
												<input type="date" class="form-control" name="endDate"
													id="endDate" value="">
											</div>
										</div>
									</div>
									<div class="form-group row" id="forms" style="display: none;">
										<div class="col-sm-12">
											<label class="col-sm-2 control-label" for="title">Select
												the Form<font color="red">*</font>
											</label>
											<div class="col-sm-10">
												<!-- <select name="secId" id="secId" class="form-control"
													required="required">
													<option value=""></option>
												</select> -->
												<select name="secId" id="secId" class="selectpicker"
													title="Select the multiple Forms" multiple>
													<c:forEach var="formList" items="${formList}">
														<option value="${formList.sectionId}">${formList.title}</option>
													</c:forEach>
												</select>
											</div>
										</div>
									</div>
									<div class="form-group row" id="visits" style="display: none;">
										<div class="col-sm-12">
											<label class="col-sm-2 control-label" for="title">Select
												the Visit<font color="red">*</font>
											</label>
											<div class="col-sm-10">
												<select name="visitId" id="visitId" class="form-control"
													required="required">
													<option value=""></option>
												</select>
											</div>
										</div>
									</div>
									<div class="form-group row" id="sites" style="display: none;">
										<div class="col-sm-10">
											<label class="col-sm-2 control-label" for="title">Select
												the Site<font color="red">*</font>
											</label>
											<div class="col-sm-10">
												<select name="siteId" id="siteId" class="selectpicker"
													title="Select the multiple sites" multiple>
													<c:forEach var="siteList" items="${siteList}">
														<option value="${siteList.id}">${siteList.siteCode}</option>
													</c:forEach>
												</select>
											</div>
										</div>
										<div class="col-sm-2">
											<p class="btn btn-green" style="cursor: pointer"
												onclick="getPatList();">Load Data</p>
										</div>
									</div>
									<div class="form-group row" id="patients"
										style="display: none;">
										<div class="col-sm-10">
											<label class="col-sm-2 control-label" for="title">Select
												the Patient's<font color="red">*</font>
											</label>
											<div class="col-sm-10">
												<select name="patientId" id="patientId" class="form-control"
													style="width: 100%;" multiple
													title="Select the multiple patients">
													<option value=""></option>
													<%-- <c:forEach var="patList" items="${patList}">
													<option value="${patList.systemPatId}">${patList.systemPatId}</option>
												</c:forEach> --%>
												</select>
												<p style="font-size: 12px; margin-top: 10px">Note: For
													multiple selections please press and ctrl (key) and select
													subject id's</p>
												<%-- <select name="patientId" id="patientId"
													multiple class="selectpicker"
													title="Select the multiple patients">
													<c:forEach var="patList" items="${patList}">
														<option value="${patList.systemPatId}">${patList.systemPatId}</option>
													</c:forEach>
												</select> --%>

											</div>
											<!-- <select name="country" id="country" class="form-control selectpicker"
												required="required">
												<option value=""></option>
											</select> -->
										</div>
									</div>
									<div class="form-group row">
										<div class="col-sm-12" style="text-align: center">
											<button type="submit" class="btn btn-green" name="buttonName"
												value="Create" onclick="return fnSubmit(this);"
												form="create">Create</button>
										</div>
									</div>
								</form>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
	<script>
		$(document).ready(
				function() {
					$('#dataTableId').dataTable(
							{
								"order" : [],
								aLengthMenu : [ [ 25, 50, 100, 200, -1 ],
										[ 25, 50, 100, 200, "All" ] ],
								iDisplayLength : -1
							});
					document.getElementById("secId").required = false;
					document.getElementById("visitId").required = false;
					document.getElementById("patientId").required = false;
					document.getElementById("startDate").required = false;
					document.getElementById("endDate").required = false;
					var queryVal = document.getElementsByClassName("qStatus");
					var qLyt = document.getElementsByClassName("qLyt");
					var download = document.getElementsByClassName("download");
					for (var i = 0; i < queryVal.length; i++) {
						if (queryVal[i].value == "Completed") {
							qLyt[i].style.backgroundColor = "#c7ffe2";
							qLyt[i].style.color = "#000";
							download[i].style.display = "block";
						} else {
							qLyt[i].style.backgroundColor = "#ffddaf";
							qLyt[i].style.color = "#000";
							download[i].style.display = "none";
						}
					}

				});

		function catChange() {
			var dataVal = document.getElementById("category").value;
			if (dataVal == "Audit Log") {
				document.getElementById("dates").style.display = "block";
				document.getElementById("startDate").required = true;
				document.getElementById("endDate").required = true;
			} else {
				document.getElementById("dates").style.display = "none";
			}
			if (dataVal == "Form Wise") {
				document.getElementById("forms").style.display = "block";
				document.getElementById("secId").required = true;
				document.getElementById("patients").style.display = "none";
				document.getElementById("sites").style.display = "none";
				document.getElementById("patientId").required = false;
				document.getElementById("startDate").required = false;
				document.getElementById("endDate").required = false;
				/* getFormList(); */
			} else {
				document.getElementById("forms").style.display = "none";
			}
			if (dataVal == "Visit Wise") {
				document.getElementById("visits").style.display = "block";
				document.getElementById("visitId").required = true;
				getVisitList();
			} else {
				document.getElementById("visits").style.display = "none";
			}
			if (dataVal == "Patient") {
				document.getElementById("patients").style.display = "block";
				document.getElementById("sites").style.display = "block";
				document.getElementById("patientId").required = true;
			} else {
				document.getElementById("patientId").style.display = "none";
				document.getElementById("sites").style.display = "none";
			}
		}

		function getPatList() {
			var regionVal = $('#siteId').val();
			if (regionVal == null) {
				alert("Please select the Site");
			} else {
				var dropdown = document.getElementById("patientId");
				if (regionVal.length == 0) {
					dropdown.innerHTML = '';
				} else {
					$.ajax({
						url : './patBySite',
						type : 'GET',
						data : 'siteId=' + encodeURI(regionVal),
						success : function(data) {
							dropdown.innerHTML = '';
							var batchList = data;
							for (var i = 0; i < batchList.length; i++) {
								dropdown.appendChild(new Option(
										batchList[i].systemPatId,
										batchList[i].systemPatId));
							}
						},
						error : function(e) {
						}
					});
				}
			}
		};
		function getFormList() {
			var dropdown = document.getElementById("secId");
			$.ajax({
				url : './allForms',
				type : 'GET',
				data : '',
				success : function(data) {
					dropdown.innerHTML = '';
					var batchList = data;
					for (var i = 0; i < batchList.length; i++) {
						dropdown.appendChild(new Option(
								batchList[i].title,
								batchList[i].sectionId));
					}
				},
				error : function(e) {
				}
			});

		};
	</script>
</div>

