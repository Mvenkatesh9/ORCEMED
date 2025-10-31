
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<style>
.checkbox-input{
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
</style>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Patients</span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="javascript:void(0)">Home</a></li>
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
								action="../qc/subjectsByDate" method="post"
								enctype="multipart/form-data">
								<div class="form-group row">
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">Start
											Date<font color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="date" class="form-control" required="required" style="overflow: hidden !important"
												name="startDate" id="startDate" value=${startDate}>
										</div>
									</div>
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">End
											Date<font color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="date" class="form-control" required="required" style="overflow: hidden !important"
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
											<th>Registration Number</th>
											<th>Patient Name</th>
											<th>Site Name</th>
											<th>Status </th>
											<th>Submitted Date Time</th>
											<th>Source Document (Prescription)</th>
											<th>Source Document (Investigations)</th>
											<th>VIEW DCF</th>
											<th>VIEW SOURCE DOCUMENTS</th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="subjectsList" items="${subjectsList}">
											<tr>
												<td>${subjectsList.patientId}</td>
												<td>${subjectsList.serialNumber}</td>
												<td>${subjectsList.fullName}</td>
												<td>${subjectsList.siteName}</td>
												<td>${subjectsList.status} </td>
												<td>${subjectsList.registeredDate}</td>
												<td class="checkbox-input"><input type="checkbox" ${subjectsList.presChecked} onclick="return false;" /> 
												 <span class="checkmark"></span>
												</td>
												<td class="checkbox-input"><input type="checkbox" ${subjectsList.invChecked} onclick="return false;" />
												<span class="checkmark"></span>
												</td>
												<td><input type="button" class="questions"
													id="${subjectsList.patientId}" class="btn "
													value="VIEW DCF"></td>
													<td><input type="button" class="documents"
													id="${subjectsList.patientId}" class="btn "
													value="VIEW DOCUMENTS"></td>
										</c:forEach>
									</tbody>
								</table>
								
							</div>
							<form action="../qc/subjectCrf" id="questions" target="_blank"
								method="get" enctype="multipart/form-data">
								<input type="hidden" id="patientId" name="patientId" value="" />
							</form>
							<form action="../qc/subjectDocs" id="documents" target="_blank"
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
		var id = $(this).attr("id");
		if (id == '' || id === undefined) {
			alert("Please select a Section Id" + id);
		} else {
			$("#patientIdS").val(id);
		}
	})
	
</script>
</div>


