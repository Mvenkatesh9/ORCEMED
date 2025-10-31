
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>

<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Patients -  ${siteName} </span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="javascript:void(0)">Home</a></li>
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
											<th>Patient Id</th>
											<th>Status </th>
											<th>Registered Date Time</th>
											<th>Site Name</th>
											<th>VIEW DCF</th>
											<th>VIEW SOURCE DOCUMENTS</th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="subjectsList" items="${subjectsList}">
											<tr>
												<td>${subjectsList.patientId}</td>
												<td>${subjectsList.status} 
												</td>
												<td>${subjectsList.registeredDate}</td>
												<td>${siteName}</td>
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
							<form action="../medical/subjectCrf" id="questions"
								method="get" enctype="multipart/form-data">
								<input type="hidden" id="patientId" name="patientId" value="" />
							</form>
							<form action="../medical/subjectDocs" id="documents"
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
			alert("Please select a Section Id" + id);
			$("#patientIdS").val(id);
		}
	})
	
</script>
</div>
