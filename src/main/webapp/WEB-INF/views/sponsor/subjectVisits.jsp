
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%-- <c:if test="${not empty deviceMsg}">
	
</c:if> --%>
<div class="notificationmsg" id="msgN">${deviceMsg}</div>
<style>
.questions {
	float: right;
}
td, th {
   
    width: auto !important;
}
.download{
	background: #FF9800;
    padding: 6px 14px;
    color: white;
    border: none;
}
.download:hover,.download:active{
	background: #36215f;
}
</style>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Subject Visit List - ${dataList.get(0).getSystemPatId()}</span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page" style="display: none">
		<li><a href="./dashboard">Home</a></li>
		<li><a href="./subjectsAll">Subjects List</a></li>
		<li class="active">Subject Visits</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">
			<div id="tables" class="resp-tabs-skin-1">
				<ul class="resp-tabs-list">
					<li id="nlist">Visit List</li>
					<li id="vscrollTable">Additional Forms</li>
				</ul>
				<div class="resp-tabs-container">
					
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
												<th>Visit Fill Status</th>
												<th>Query Status</th>
												<!-- <th>Download</th> -->
											</tr>
										</thead>
										<tbody>
											<c:forEach var="dataList" items="${dataList}">
												<tr>
													<td>${dataList.visitName}<input type="button"
														class="questions" id="${dataList.visitId}" class="btn "
														value="VIEW FIELDS"></td>
													<%-- <td class="queryOption"><input
														value="${dataList.doctorStatus}" class="qStatus"
														style="display: none"> ${dataList.doctorStatus}</td> --%>
													<td>${dataList.userStatus}</td>
													<td>${dataList.doctorStatus}</td>
													<%-- <td><input type="button" class="download"
														id="${dataList.visitId}|${patientId}|" class="btn "
														value="DOWNLOAD"></td> --%>
											</c:forEach>
										</tbody>
									</table>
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
								</div>
								<div class="l-box-body">
									<table id="dataTableIdN" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Form Name</th>
												<th>Filled Date</th>
												<th>View</th>
												<!-- <th>Download</th> -->
											</tr>
										</thead>
										<tbody>
											<c:forEach var="addDataList" items="${addDataList}">
												<tr>
													<td>${addDataList.sectionName}</td>
													<td>${addDataList.createdDate}</td>
													<td><input type="button"
														class="questionsA" id="${addDataList.categoryId}" class="btn "
														value="VIEW FIELDS"></td>
											</c:forEach>
										</tbody>
									</table>
								</div>

							</div>
						</div>
					</div>
					<form action="../sponsor/subjectCrf" id="questions" method="get"
						enctype="multipart/form-data">
						<input type="hidden" id=visitId name="visitId" value="" /> <input
							type="hidden" id="patientId" name="patientId"
							value="${patientId}" />
					</form>
					<form action="../sponsor/subjectAddFields" id="questionsA" method="get"
						enctype="multipart/form-data">
						<input type="hidden" id="categoryIdA" name="categoryIdA" value="" /> <input
							type="hidden" id="patientIdA" name="patientIdA"
							value="${patientId}" />
					</form>
					<form action="../sponsor/VisitReports.xls" id="consolidated"
						method="post" enctype="multipart/form-data">
						<input type="hidden" id="patientIdC" name="patientIdC" value="" />
						<input type="hidden" id="visitIdC" name="visitIdC" value="" />
					</form>
				</div>
			</div>
		</div>
	</div>
	<script>
	$(document).ready(function() {
	$('#dataTableId').dataTable({
		"order" : []
	});
		const urlParams = new URLSearchParams(window.location.search);
		if (urlParams.has('deviceMsg')) {
			const myParam = urlParams.get('deviceMsg');
			document.getElementById('msgN').style.display="block";
			document.getElementsByClassName('notificationmsg')[0].innerHTML=myParam;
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
		$(".questions").click(function() {
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				$("#visitId").val(id);
				$("#questions").submit();
			}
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
		
	</script>

</div>

