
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
</style>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Patient Visit List - ${patientId}</span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="javascript:void(0)">Home</a></li>
		<li class="active">Patient Visits</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">
			<div id="tables" class="resp-tabs-skin-1">
				<ul class="resp-tabs-list">
					<li id="nlist">Visit List</li>
				</ul>
				<div class="resp-tabs-container">
					<!-- Default Table-->
					<div>
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
								<div class="l-box-header">
									<h2 class="l-box-title">
										<span>Patient Visits </span> Table
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableId" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Visit Name (Type)</th>
												<th>Visit Fill Status</th>
												<th>Investigator Approval Status</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="dataList" items="${dataList}">
												<tr>
													<td>${dataList.visitName}<input type="button"
														class="questions"
														id="${dataList.visitId}"
														class="btn " value="VIEW FIELDS"></td>
													<%-- <td class="queryOption"><input
														value="${dataList.doctorStatus}" class="qStatus"
														style="display: none"> ${dataList.doctorStatus}</td> --%>
													<td>${dataList.userStatus}</td>
													<td>${dataList.doctorStatus}</td>
											</c:forEach>
										</tbody>
									</table>
								</div>

							</div>
						</div>
					</div>
					<form action="../datamanager/subjectCrf" id="questions"
						method="get" enctype="multipart/form-data">
						<input type="hidden" id=visitId name="visitId" value="" />
						<input type="hidden" id="patientId" name="patientId"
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
				$("#visitId").val(id);
				$("#questions").submit();
			}
		});
		
	</script>

</div>

