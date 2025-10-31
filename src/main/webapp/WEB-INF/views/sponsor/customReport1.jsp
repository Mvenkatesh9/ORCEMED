
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<script type="text/javascript"
	src="https://unpkg.com/xlsx@0.15.1/dist/xlsx.full.min.js"></script>
<style>
.sub-th th {
	min-width: max-content !important;
	width: auto !important;
	max-width: 100%;
    white-space: nowrap;
	font-family: poppins;
}
th {
	text-align: center;
	width: auto !important;
	font-family: poppins;
}
.l-container {
	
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

.frame::-webkit-scrollbar-thumb {
	border-radius: 10px;
	background-color: rgba(0, 0, 0, .5);
	box-shadow: 0 0 1px rgba(255, 255, 255, .5);
}
</style>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Visit Count Report</span>
	</h2>
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="./dashboard">Home</a></li>
		<li class="active">Visit Count Report</li>
	</ul>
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
												<th colspan=3></th>
												<th colspan=3>VISIT 1 (Baseline Visit)</th>
												<th colspan=3>VISIT 2 (Follow-up Visit)</th>
												<th colspan=3>VISIT 3 (Telephonic Follow-up Visit 1)</th>
												<th colspan=3>VISIT 4 (Follow-up Visit 2)</th>
												<th colspan=3>VISIT 5 (Telephonic Follow-up Visit 2)</th>
												<th colspan=3>VISIT 6 (Follow-up Visit 3)</th>
											</tr>
										</thead>
										<tbody id="dataTableBody">
											<tr class="sub-th">
												<th>Investigator Name</th>
												<th>Total Enrolled</th>
												<th style="background-color: #ffbfbf">Dropped</th>
												<th>VISIT 1 (Baseline Visit-Due)</th>
												<th>VISIT 1 (Baseline Visit-Completed)</th>
												<th>VISIT 1 (Baseline Visit-Pending)</th>
												<th>VISIT 2 (Follow-up Visit 1-Due)</th>
												<th>VISIT 2 (Follow-up Visit 1-Completed)</th>
												<th>VISIT 2 (Follow-up Visit 1-Pending)</th>
												<th>VISIT 3 (Telephonic Follow-up Visit 1-Due)</th>
												<th>VISIT 3 (Telephonic Follow-up Visit 1-Completed)</th>
												<th>VISIT 3 (Telephonic Follow-up Visit 1-Pending)</th>
												<th>VISIT 4 (Follow-up Visit 2-Due)</th>
												<th>VISIT 4 (Follow-up Visit 2-Completed)</th>
												<th>VISIT 4 (Follow-up Visit 2-Pending)</th>
												<th>VISIT 5 (Telephonic Follow-up Visit 2-Due)</th>
												<th>VISIT 5 (Telephonic Follow-up Visit 2-Completed)</th>
												<th>VISIT 5 (Telephonic Follow-up Visit 2-Pending)</th>
												<th>VISIT 6 (Follow-up Visit 3-Due)</th>
												<th>VISIT 6 (Follow-up Visit 3-Completed)</th>
												<th>VISIT 6 (Follow-up Visit 3-Pending)</th>
											</tr>
											<c:forEach var="dataList" items="${dataList}">
												<tr>
													<td>${dataList.invName}</td>
													<td>${dataList.totPat}</td>
													<td>${dataList.dropPat}</td>
													<td>${dataList.vst1Due}</td>
													<td>${dataList.vst1Completed}</td>
													<td>${dataList.vst1Pending}</td>
													<td>${dataList.vst2Due}</td>
													<td>${dataList.vst2Completed}</td>
													<td>${dataList.vst2Pending}</td>
													<td>${dataList.vst3Due}</td>
													<td>${dataList.vst3Completed}</td>
													<td>${dataList.vst3Pending}</td>
													<td>${dataList.vst4Due}</td>
													<td>${dataList.vst4Completed}</td>
													<td>${dataList.vst4Pending}</td>
													<td>${dataList.vst5Due}</td>
													<td>${dataList.vst5Completed}</td>
													<td>${dataList.vst5Pending}</td>
													<td>${dataList.vst6Due}</td>
													<td>${dataList.vst6Completed}</td>
													<td>${dataList.vst6Pending}</td>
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
		aLengthMenu: [
	        [25, 50, 100, 200, -1],
	        [25, 50, 100, 200, "All"]
	    ],
	    iDisplayLength: -1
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
