
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<script type="text/javascript"
	src="https://unpkg.com/xlsx@0.15.1/dist/xlsx.full.min.js"></script>
<style>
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

b {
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
		<span>Subject Form Status Report</span>
	</h2>
	<ul class="breadcrumb t-breadcrumb-page" style="display: none">
		<li><a href="./dashboard">Home</a></li>
		<li class="active">Patient Form Status Report</li>
	</ul>
	
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">
		<div id="tables" class="resp-tabs-skin-1">
			<div class="resp-tabs-container">
				<div>
					<div class="l-box-body l-spaced">
						<form id="create" class="form-horizontal validate" role="form"
							action="../datamanager/customReport2" method="get"
							enctype="multipart/form-data">
							<div class="row">
								<div class="col-sm-4">
									<label class="col-sm-5 control-label" for="title">Select
										the Visit<font color="red">*</font>
									</label>
									<div class="col-sm-7">
										<select name="visitId" id="visitId" class="form-control"
											required="required" onchange="getSiteReq()">
											<c:forEach var="visitList" items="${visitList}">
												<option value="${visitList.visitId}">${visitList.visitName}</option>
											</c:forEach>
										</select>
									</div>
								</div>
								<div class="col-sm-4">
									<label class="col-sm-5 control-label" for="title">Select
										the Site<font color="red">*</font>
									</label>
									<div class="col-sm-7">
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
													<th>Site Name</th>
													<th>Subject Id</th>
													<th>Form Name</th>
													<th>Visit Name</th>
													<th>Data Entry Status</th>
													<th>Monitoring Status</th>
													<th>Review Status</th>
													<th>Freeze Status</th>
												</tr>
											</thead>
											<tbody>
												<c:forEach var="dataList" items="${dataList}">
													<tr>
														<td>${dataList.invName}</td>
														<td>${dataList.patId}</td>
														<td>${dataList.formName}</td>
														<td>${dataList.visitName}</td>
														<td>${dataList.dataEntry}</td>
														<td>${dataList.sdv}</td>
														<td>${dataList.dmReview}</td>
														<td>${dataList.freeze}</td>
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
			document.getElementById('visitId').value = params.get('visitId');
			document.getElementById('siteId').value = params.get('siteId');
			document.getElementById('downloadBtn').style.display = "block";
		});
		function getSiteReq(){
			document.getElementById('downloadBtn').style.display = "none";
		}
		$(".downloadData").click(function() {
			var type = "xlsx";
			var data = document.getElementById('dataTableId');
			var excelFile = XLSX.utils.table_to_book(data, {
				sheet : "SubjectFormStatusReport"
			});
			XLSX.write(excelFile, {
				bookType : type,
				bookSST : true,
				type : 'base64'
			});
			XLSX.writeFile(excelFile, 'SubjectFormStatusReport.' + type);
		});
	</script>