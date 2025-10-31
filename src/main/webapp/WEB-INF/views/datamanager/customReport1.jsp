
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<script type="text/javascript"
	src="https://unpkg.com/xlsx@0.15.1/dist/xlsx.full.min.js"></script>
<style>

.l-container{
}

.frame {
	overflow: auto;
}

.frame::-webkit-scrollbar {
	-webkit-appearance: none;
	height: 10px;
	width: 10px;
	background: #767c7f54;
	display: block !important;
}
b{
	color: #0580ab;
	font-family: poppins;
}
.frame::-webkit-scrollbar-thumb {
	border-radius: 10px;
	background-color: rgba(0, 0, 0, .5);
	box-shadow: 0 0 1px rgba(255, 255, 255, .5);
}

</style>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Form Status Report</span>
	</h2>
		
	<ul class="breadcrumb t-breadcrumb-page" style="display: none">
		<li><a href="./dashboard">Home</a></li>
		<li class="active">Form Status Report</li>
	</ul>
	<h3>
		Total Subjects: <span style="color: #0480ab"> ${dataList.get(0).getTotalPat()} </span>
	</h3>
	<a class="btn btn-green downloadData"
		style="padding: 6px 18px; float: right;">Download</a>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">
			<div id="tables" class="resp-tabs-skin-1">
				<div class="resp-tabs-container">
					<div>
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
								<div class="l-box-body">
								<div class="frame table-responsive">
									<table id="dataTableId" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<!-- <th>Total Patients</th> -->
												<th>Form Name</th>
												<th>Visit Name</th>
												<th>Data Entry Completed</th>
												<th>Data Entry Pending</th>
												<th>Monitoring Completed</th>
												<th>Monitoring Pending</th>
												<th>Review Completed</th>
												<th>Review Pending</th>
												<th>Freeze Completed</th>
												<th>Freeze Pending</th>
												<!-- <th>PI Signature Completed</th>
												<th>PI Signature Pending</th> -->
											</tr>
										</thead>
										<tbody>
											 <c:forEach var="dataList" items="${dataList}">
											<tr>
												<td>${dataList.formName}</td>
												<td>${dataList.visitName}</td>
												<td>${dataList.dataEntryCompleted}</td>
												<td>${dataList.dataEntryPending}</td>
												<td>${dataList.sdvCompleted}</td>
												<td>${dataList.sdvPending}</td>
												<td>${dataList.dmReviewCompleted}</td>
												<td>${dataList.dmReviewPending}</td>
												<td>${dataList.freezeCompleted}</td>
												<td>${dataList.freezePending}</td>
												<%-- <td>${dataList.signatureCompleted}</td>
												<td>${dataList.signaturePending}</td> --%>
											</tr>
											</c:forEach>
										</tbody>
									</table>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
<script>

$(document).ready(function() {
	$('#dataTableId').dataTable({
		"order" : [],
		aLengthMenu : [ [ 25, 50, -1 ], [ 25, 50, "All" ] ],
		iDisplayLength : -1
	});
});
$(".downloadData").click(function() {
	var type = "xlsx";
	var data = document.getElementById('dataTableId');
	var excelFile = XLSX.utils.table_to_book(data, {sheet: "Custom Report"});
	XLSX.write(excelFile, { bookType: type, bookSST: true, type: 'base64' });
	XLSX.writeFile(excelFile, 'CustomReport.' + type);
	});
</script>
