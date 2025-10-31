
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<style>
.questions{
	cursor: pointer;
	color: #ff882b;
}
</style>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Subjects -  ${siteName} </span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page" style="display: none">
		<li><a href="./dashboard">Home</a></li>
		<li><a href="javascript: history.go(-1)">Trial Sites</a></li>
		<li class="active">Patients List</li>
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
											<th>Enrolled Date Time</th>
											<!-- <th>VIEW CRF</th> -->
										</tr>
									</thead>
									<tbody>
										<c:forEach var="subjectsList" items="${subjectsList}">
											<tr>
												<td class="questions"
													id="${subjectsList.patientId}">${subjectsList.systemPatId}</td>
												<td>${subjectsList.status} </td>
												<td>${subjectsList.registeredDate}</td>
												<%-- <td><input type="button" class="questions"
													id="${subjectsList.patientId}" class="btn "
													value="VIEW CRF"></td> --%>
											
										</c:forEach>
									</tbody>
								</table>
								<div id="LargeModelInprogress" tabindex="-1" role="dialog"
										aria-labelledby="largeModalLabel" aria-hidden="true"
										class="modal">
										<div class="modal-dialog modal-lg" style="max-height: -webkit-fill-available; overflow: scroll;">
											<div class="modal-content">
												<div class="modal-header">
													<h4 id="largeModalLabel" class="modal-title">Update Patient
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
																	<form action="../datamanager/updateSubjectStatus"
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
