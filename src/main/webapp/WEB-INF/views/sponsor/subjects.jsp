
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
		<span>Subjects </span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="./dashboard">Home</a></li>
		<li><a href="javascript: history.go(-1)">Trial Sites</a></li>
		<li class="active">Subjects List</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">
		<div class="l-spaced">
			<div class="resp-tabs-container">
				<!-- Default Table-->
				<div>
					<div class="l-row l-spaced-bottom">
						<div class="l-box">
							<div class="l-box-header">
								<h2 class="l-box-title">
									<span>Subjects</span> Table
								</h2>
							</div>
							<div class="l-box-body">
								<table id="dataTableId" cellspacing="0" width="100%"
									class="display">
									<thead>
										<tr>
											<th>Subject Id</th>
											<th>Status </th>
											<th>Registered Date Time</th>
											<th>Site Name (Site Code)</th>
											<th>VIEW CRF</th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="subjectsList" items="${subjectsList}">
											<tr>
												<td>${subjectsList.systemPatId}</td>
												<td>${subjectsList.status} 
												<td>${subjectsList.registeredDate}</td>
												<td>${subjectsList.siteName}</td>
												<td><input type="button" class="questions"
													id="${subjectsList.patientId}" class="btn "
													value="VIEW CRF"></td>
												 
										</c:forEach>
									</tbody>
								</table>
								<div id="LargeModelInprogress" tabindex="-1" role="dialog"
										aria-labelledby="largeModalLabel" aria-hidden="true"
										class="modal fade">
										<div class="modal-dialog modal-lg">
											<div class="modal-content">
												<div class="modal-header">
													<h4 id="largeModalLabel" class="modal-title">Update Subject
														Status</h4>
													<button type="button" data-dismiss="modal" class="close">
														<span aria-hidden="true">X</span><span class="sr-only">Close</span>
													</button>
												</div>
												<div class="form-group row">
													<div class="col-md-6">
														<div class="modal-body">
															<dl class="dl-horizontal">
																<dt style="margin-top: 9px;">Choose Status</dt>
																<dd>
																	<form action="../sponsor/updateSubjectStatus"
																		method="post" id="formInprogress">
																		<select name="statusValue"
																			class="l-spaced form-control">
																			<option value="New">Choose
																				Status</option>
																			<option value="COMPLETED">COMPLETED</option>
																			<option value="ENROLLED">ENROLLED</option>
																		</select> 
																		<input name="patientIdS" id="patientIdS" type="hidden" value="" />
																		<input name="siteIdS" id="siteIdS" type="hidden" value="${siteId}" />
																		<input name="siteNameS" id="siteNameS" type="hidden" value="${siteName}" />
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

											</div>
										</div>
									</div>
							</div>
							<form action="../sponsor/subjectVisits" id="questions"
								method="get" enctype="multipart/form-data">
								<input type="hidden" id="patientId" name="patientId" value="" />
							</form>
							<form action="../sponsor/subjectDocs" id="documents"
								method="get" enctype="multipart/form-data">
								<input type="hidden" id="patientIdD" name="patientIdD" value="" />
							</form>
						</div>
					</div>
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
