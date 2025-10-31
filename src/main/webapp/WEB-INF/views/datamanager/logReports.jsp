
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<style>
input::-webkit-scrollbar {
	display: none;
}
button{
	width: 100%;
}
</style>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Log Reports</span>
	</h2>
	<!-- <ul class="breadcrumb t-breadcrumb-page">
		<li><a href="./dashboard">Home</a></li>
		<li class="active">Log Reports</li>
	</ul> -->
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">
			<div class="resp-tabs-container">
				<div>
					<div class="l-row l-spaced-bottom">
						<div class="l-box">
							<div class="l-box-header">
								<h2 class="l-box-title">
									<span>Select the below dates</span>
								</h2>
							</div>
							<div class="l-box-body l-spaced">
								<form id="create" class="form-horizontal validate col-sm-10" role="form"
									action="../datamanager/logReportsView" method="post"
									enctype="multipart/form-data">
									<div class="form-group row">
										<div class="col-sm-5">
											<label class="col-sm-4 control-label" for="title">Start
												Date<font color="red">*</font>
											</label>
											<div class="col-sm-8">
												<input type="date" class="form-control" required="required"
													name="startDate" id="startDate" value=${startDate}>
											</div>
										</div>
										<div class="col-sm-5">
											<label class="col-sm-4 control-label" for="title">End
												Date<font color="red">*</font>
											</label>
											<div class="col-sm-8">
												<input type="date" class="form-control" required="required"
													name="endDate" id="endDate" value=${endDate}>
											</div>
										</div>
										<div class="col-sm-2">
											<button type="submit" class="btn btn-green" name="buttonName"
												value="Create" onclick="return fnSubmit(this);"
												form="create">View</button>
										</div>
									</div>
								</form>
								<div class="col-sm-2">
									<button type="submit" class="btn btn-green downloadL" name="buttonName" 
										value="Download">Download</button>
								</div>
							</div>
							<div class="l-box-body">
								<table id="dataTableId" cellspacing="0" width="100%"
									class="display">
									<thead>
										<tr>
											<th>Role Name</th>
											<th>User Name</th>
											<th>Activity</th>
											<th>Description</th>
											<th>Remarks / Comments</th>
											<th>Date Time</th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="dataList" items="${dataList}">
											<tr>
												<td>${dataList.roleName}</td>
												<td>${dataList.userName}</td>
												<td>${dataList.activity}</td>
												<td>${dataList.description}</td>
												<td>${dataList.remarks}</td>
												<td>${dataList.createdDateStr}</td>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
		<form action="../datamanager/logReports.xls" id="downloadL"
			method="post" enctype="multipart/form-data">
			<input type="hidden" id="startDateD" name="startDateD" value="" />
			<input type="hidden" id="endDateD" name="endDateD" value="" />
		</form>
	</div>
</div>
<script>
	$(document).ready(function() {
		$('#dataTableId').dataTable({
			"order" : []
		});
	});
	
	$(".downloadL").click(function() {
		var selectedDateFieldFrom = document.getElementById("startDate").value;
		var selectedDateFieldEnd = document.getElementById("endDate").value;

		$("#startDateD").val(selectedDateFieldFrom);
		$("#endDateD").val(selectedDateFieldEnd);
		$("#downloadL").submit();
	});
</script>
