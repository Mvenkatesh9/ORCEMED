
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
		<span>Questionnaire Status Report</span>
	</h2>
		
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="./dashboard">Home</a></li>
		<li class="active">Questionnaire Status Report</li>
	</ul>
	
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">
			<div id="tables" class="resp-tabs-skin-1">
				<div class="resp-tabs-container">
					<div>
					<div class="l-box-body l-spaced">
						<form id="create" class="form-horizontal validate" role="form"
							action="../datamanager/questionnaireReport" method="get"
							enctype="multipart/form-data">
							<div class="row">
								<div class="col-sm-8">
									<label class="col-sm-3 control-label" for="title">Select
										the Site<font color="red">*</font>
									</label>
									<div class="col-sm-9">
										<select name="siteId" id="siteId" class="form-control"
											required="required" onchange="getSiteReq()">
											<option value="0">All</option>
											<c:forEach var="siteList" items="${siteList}">
												<option value="${siteList.id}">${siteList.siteName}</option>
											</c:forEach>
										</select>
									</div>
								</div>
								<div class="col-sm-4" style="text-align: center">
									<button type="submit" class="btn btn-green" name="buttonName"
										value="Create" onclick="return fnSubmit(this);" form="create">Load Data</button>
									<a class="btn btn-green downloadData" id="downloadBtn" style="padding: 6px 18px; float: right;">Download</a>
								</div>
							</div>
						</form>
						</div>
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
												<th>System Patient Id</th>
												<th>Submitted Date Time</th>
												<th>Submitted User</th>
												<th>Submitted Role</th>
											</tr>
										</thead>
										<tbody>
											 <c:forEach var="dataList" items="${dataList}">
											<tr>
												<td>${dataList.formName}</td>
												<td>${dataList.systemPatientId}</td>
												<td>${dataList.submittedDate}</td>
												<td>${dataList.submittedUser}</td>
												<td>${dataList.submittedRole}</td>
											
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
	let params = new URLSearchParams(window.location.search);
	document.getElementById('siteId').value = params.get('siteId');
	document.getElementById('downloadBtn').style.display = "block";
});
function getSiteReq(){
	document.getElementById('downloadBtn').style.display = "none";
}
$(".downloadData").click(function() {
	var type = "xlsx";
	var data = document.getElementById('dataTableId');
	var excelFile = XLSX.utils.table_to_book(data, {sheet: "Custom Report"});
	XLSX.write(excelFile, { bookType: type, bookSST: true, type: 'base64' });
	XLSX.writeFile(excelFile, 'CustomReport.' + type);
	});
</script>
