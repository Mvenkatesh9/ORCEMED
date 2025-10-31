
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<style>
.checkbox-input {
	text-align: center;
}

.icfBtn {
	padding: 2px 14px;
	background: #098dd0;
	border-color: #098dd0;
	border-radius: 20px;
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
	top: 15px;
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

.modal-lg {
	border: 1px solid #000;
}

.closeDialog {
	float: right;
}
</style>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Patients</span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="./dashboard">Home</a></li>
		<li class="active">Patients List</li>
	</ul>
</div>
<div class="l-box no-border" oncontextmenu="return false">
	<div class="l-box l-spaced-bottom">
		<div id="tables" class="resp-tabs-skin-1">
			<div class="resp-tabs-container">
				<div class="l-box">
					<div class="l-box">
						<div class="l-box-header">
							<h2 class="l-box-title">
								<span>Select Below</span> Dates
							</h2>
						</div>
						<div class="l-box-body l-spaced">
							<form id="create" class="form-horizontal validate" role="form"
								action="../datamanager/subjectsByDate" method="post"
								enctype="multipart/form-data">
								<div class="form-group row">
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">Start
											Date<font color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="date" class="form-control" required="required"
												name="startDate" id="startDate" value=${startDate}>
										</div>
									</div>
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">End
											Date<font color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="date" class="form-control" required="required"
												name="endDate" id="endDate" value=${endDate}>
										</div>
									</div>

								</div>
								<div class="form-group row">
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="basicSelect"></label>
										<div class="col-sm-8">
											<button type="submit" class="btn btn-green" name="buttonName"
												value="Create" onclick="return fnSubmit(this);"
												form="create">GET DATA</button>
										</div>
									</div>
								</div>
							</form>

						</div>
					</div>
					<div class="l-box-header">
						<h2 class="l-box-title">
							<span>Patients</span> Table
						</h2>
					</div>
					<div class="l-box-body">
						<table id="dataTableId" cellspacing="0" width="100%"
							class="display">
							<thead>
								<tr>
									<th>Patient Id</th>
									<th>Patient Initials</th>
									<th>Registration Number</th>
									<th>Site Name</th>
									<th>Status</th>
									<th>Submitted Date Time</th>
									<!-- <th>Source Document (Prescription/Medical History)</th>
											<th>Source Document (Lab Reports)</th> -->
									<th>ICF</th>
									<th>VIEW CRF</th>
									<th>VIEW SOURCE DOCUMENTS</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="subjectsList" items="${subjectsList}">
									<tr>
										<td>${subjectsList.patientId}</td>
										<td>${subjectsList.initials}</td>
										<td>${subjectsList.serialNumber}</td>
										<td>${subjectsList.siteName}</td>
										<td>${subjectsList.status}<input type="button"
											id="${subjectsList.patientId}" class="patientStatus"
											value="UPDATE">
										</td>
										<td>${subjectsList.registeredDate}</td>
										<td><a href="${subjectsList.icfUrl}"
											class="icfBtn btn btn-green" target="_blank"> VIEW </a></td>
										<%-- <td class="checkbox-input"><input type="checkbox" ${subjectsList.presChecked} onclick="return false;" /> 
												 <span class="checkmark"></span>
												</td>
												<td class="checkbox-input"><input type="checkbox" ${subjectsList.invChecked} onclick="return false;" />
												<span class="checkmark"></span>
												</td> --%>
										<td><input type="button" class="questions"
											id="${subjectsList.patientId}" class="btn " value="VIEW CRF"></td>
										<td><input type="button" class="documents"
											id="${subjectsList.patientId}" class="btn "
											value="VIEW DOCUMENTS"></td>
								</c:forEach>
							</tbody>
						</table>
						<div class="modal" id="LargeModelInprogress" tabindex="-1"
							role="dialog" aria-labelledby="exampleModalLabel"
							aria-hidden="true">

							<div class="modal-dialog modal-lg"
								style="max-height: -webkit-fill-available; overflow: scroll;">
								<div class="modal-content">
									<div class="modal-header">
										<h4 id="largeModalLabel" class="modal-title">Update
											Patient Status</h4>
										<button type="button" data-dismiss="modal" class="closeDialog">
											<span aria-hidden="true">X</span><span class="sr-only">Close</span>
										</button>
									</div>

									<form action="../datamanager/updateSubjectStatus" method="post"
										id="formInprogress">

										<div class="form-group row">
											<div class="col-sm-6">
												<label class="col-sm-4 control-label" for="title">Select
													Patient Status <font color="red">*</font>
												</label> <select name="statusValue" class="l-spaced form-control">
													<option value="ENROLLED">ENROLLED</option>
													<option value="COMPLETED">COMPLETED</option>
												</select> <input name="patientIdS" id="patientIdS" type="hidden"
													value="" /> <input name="startDateS" id="startDateS"
													type="hidden" value=${startDate } /> <input name="endDateS"
													id="endDateS" type="hidden" value=${endDate } />
											</div>
										</div>
										<div class="form-group row ">
											<div class="col-sm-6 text-center">
												<button type="submit" class="btn btn-green" value="Submit"
													form="formInprogress">Update</button>
											</div>
										</div>
									</form>

								</div>

								<%-- <div class="form-group row">

													<div class="col-md-6">
														<div class="modal-body">
															<dl class="dl-horizontal">

																<dt style="margin-top: 9px;">Choose Status</dt>
																<dd>
																	<form action="../datamanager/updateSubjectStatus"
																		method="post" id="formInprogress">
																		<select name="statusValue"
																			class="l-spaced form-control">
																			<option value="New">Choose
																				Status</option>
																			<option value="VERIFIED">VERIFIED</option>
																			<option value="SUBMITTED">SUBMITTED</option>
																		</select> 
																		<input name="patientIdS" id="patientIdS" type="hidden" value="" />
																		<input name="startDateS" id="startDateS" type="text" value=${startDate} />
																		<input name="endDateS" id="endDateS" type="text" value=${endDate} />
																	</form>
																</dd>
																<dt>&nbsp;</dt>
																<dd>
																	<button type="submit" class="btn btn-green"
																		value="Submit" form="formInprogress">Update</button>
																</dd>
															</dl>

														</div>
													</div>
												</div>
 --%>
							</div>
						</div>
					</div>
				</div>
				<form action="../datamanager/subjectVisits" id="questions"
					method="get" enctype="multipart/form-data">
					<input type="hidden" id="patientId" name="patientId" value="" />
				</form>
				<form action="../datamanager/subjectDocs" id="documents"
					method="get" enctype="multipart/form-data">
					<input type="hidden" id="patientIdD" name="patientIdD" value="" />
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
				$("#patientId").val(id);
				$("#questions").submit();
			}
		})
		$(".documents").click(function() {
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				$("#patientIdD").val(id);
				$("#documents").submit();
			}
		})

		$(document).ready(function() {
			$('#dataTableId').dataTable({
				"order" : []
			});
		});
	</script>
<script>
	
	$(".patientStatus").click(function() {
		var modal = document.getElementById("LargeModelInprogress");
		var id = $(this).attr("id");
		if (id == '' || id === undefined) {
			alert("Please select a Patient Id");
		} else {
				modal.style.display = "block";
				$("#patientIdS").val(id);
			
		}
	});

	$(".closeDialog").click(function() {
		var modal = document.getElementById("LargeModelInprogress");
		modal.style.display = "none";
	})
</script>


