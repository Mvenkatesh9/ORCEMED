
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
		<span>CRF</span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page" style="display: none">
		<li><a href="./dashboard">Home</a></li>
		<li class="active">CRF</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">
			<div id="tables" class="resp-tabs-skin-1">
				<!-- <ul class="resp-tabs-list">
					<li id="nlist">CRF</li>
				</ul> -->
				<div class="resp-tabs-container">
					<!-- Default Table-->
					<div>
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
								<div class="l-box-header">
									<h2 class="l-box-title">
										<span>CRF Visits</span> Table
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableId" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Title</th>
												<th>Description</th>
												<th>View Details</th>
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
			$('#dataTableId').dataTable({
				"order" : []
			});
		});
	</script>
</div>

