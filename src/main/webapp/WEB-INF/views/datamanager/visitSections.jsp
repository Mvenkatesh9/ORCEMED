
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
</style>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>CRF Visits</span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="./dashboard">Home</a></li>
		<li class="active">CRF Visits</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">
			<div id="tables" class="resp-tabs-skin-1">
				<ul class="resp-tabs-list">
					<li id="nlist">CRF Visits</li>
				</ul>
				<div class="resp-tabs-container">
					<!-- Default Table-->
					<div>
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
								<div class="l-box-header">
									<h2 class="l-box-title">
										<span>CRF Visits</span> Table
									</h2>
									<!-- <input type="button" class="downloadA"
										style="background: #fdef86; font-weight: 800; color: #830000;"
										id="downloadA" class="btn " value="DOWNLOAD ALL"> -->
								</div>
								<div class="l-box-body">
									<table id="dataTableId" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Title</th>
												<th>Description</th>
												<th>View Details</th>
												<th>Download</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="dataList" items="${dataList}">
												<tr>
													<td>${dataList.visitName}</td>
													<td>${dataList.description}</td>
													<td><input type="button"
														class="sections"
														id="${dataList.visitId}|${dataList.visitName}" class="btn "
														value="VIEW"></td>
													<td><input type="button" class="downloadV"
														id="${dataList.visitId}|" class="btn "
														value="DOWNLOAD"></td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>

							</div>
						</div>
					</div>
					<form action="../datamanager/sectionsByVisit" id="sections" method="get"
						enctype="multipart/form-data">
						<input type="hidden" id="visitId" name="visitId" value="" />
						<input type="hidden" id="visitName" name="visitName" value="" />
					</form>
					<form action="../datamanager/VisitFormReports.xls" id="consolidatedV"
						method="post" enctype="multipart/form-data">
						<input type="hidden" id="visitIdV" name="visitIdV" value="" />
					</form>
					<form action="../datamanager/AllFormReports.xls" id="consolidatedA"
						method="post" enctype="multipart/form-data">
					</form>
				</div>
			</div>
		</div>
	</div>
	<script>
		$(".sections").click(function() {
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Visit Id");
			} else {
				$("#visitId").val(id);
				var res = id.split("|");
				var vsId = res[0];
				var vsName = res[1];
				$("#visitId").val(vsId);
				$("#visitName").val(vsName);
				$("#sections").submit();
			}
		})
			$(document).ready(function() {
				document.getElementById("downloadA").disabled = false;
			$('#dataTableId').dataTable({
				"order" : []
			});
		});
		$(".downloadV").click(function() {
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				var res = id.split("|");
				var vstId = res[0];
				$("#visitIdV").val(vstId);
				$("#consolidatedV").submit();
			}
		});
		$(".downloadA").click(function() {
			document.getElementById("downloadA").disabled = true;
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				$("#consolidatedA").submit();
			}
		});
	</script>
</div>

