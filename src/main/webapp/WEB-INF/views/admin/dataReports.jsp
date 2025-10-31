
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>

<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Data Reports</span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="javascript:void(0)">Home</a></li>
		<li class="active">Data Reports</li>
	</ul>
</div>
<style>
.demographic{
    padding: 10px 24px;
    margin: 10px;
    background: #36215f;
    color: white;
    }
    .treatment{
    padding: 10px 24px;
    margin: 10px;
    background: #36215f;
    color: white;
    }
    .investigations{
    padding: 10px 24px;
    margin: 10px;
    background: #36215f;
    color: white;
    }
    .adverseEvents{
    padding: 10px 24px;
    margin: 10px;
    background: #36215f;
    color: white;
    }
    .consolidated{
    padding: 14px 54px;
    margin: 10px;
    background: #44b714;
    color: white;
    }
    input:hover, input:focus{
    background: #0890d7;
    }
</style>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

<div class="l-spaced">
			<div id="tables" class="resp-tabs-skin-1">
				<ul class="resp-tabs-list">
					<li id="nlist">Report By DCF</li>
					 <li id="vscrollTable">Consolidated Report</li> 
					 <li id="vscrollTable">Patient Count Report</li> 
					 <li id="vscrollTable">Site Count Report</li> 
					 
				</ul>
				<div class="resp-tabs-container">
					<!-- Default Table-->
					<div>
					<div class="l-row l-spaced-bottom">
						<div class="l-box">
							<div class="l-box-header">
								<h2 class="l-box-title">
									<span>Data Reports</span> Table
								</h2>
							</div>
							<div class="l-box-body l-spaced">
								<h4>Select the Site</h4>
								<div class="col-sm-12">
									<select name="category" id="category" style="width: 18.6em;"
										required="required">
										<option value="ALL">All</option>
										<c:forEach var="siteList" items="${siteList}">
											<option value="${siteList.id}|${siteList.siteName}">${siteList.siteName}</option>
										</c:forEach>
									</select>
								</div>
								<div class="col-sm-12">
									<div class="col-sm-3">
										<input type="button" class="demographic" class="btn "
											value="DEMOGRPHIC DATA">
									</div>
									<div class="col-sm-4">
										<input type="button" class="treatment" class="btn "
											value="HISTORY & TREATMENT DETAILS">
									</div>
									<div class="col-sm-3">
										<input type="button" class="investigations" class="btn "
											value="INVESTIGATIONS">
									</div>
									<!-- <div class="col-sm-3">
										<input type="button" class="adverseEvents" class="btn "
											value="ADVERSE EVENT">
									</div> -->
								</div>
							</div>

							<form action="../sponsor/demoGraphicReport.xls" id="demographic"
								method="post" enctype="multipart/form-data">
								<input type="hidden" id="siteIdD" name="siteIdD" value="" /> <input
									type="hidden" id="siteNameD" name="siteNameD" value="" />
							</form>
							<form action="../sponsor/treatmentReports.xls" id="treatment"
								method="post" enctype="multipart/form-data">
								<input type="hidden" id="siteIdT" name="siteIdT" value="" /> <input
									type="hidden" id="siteNameT" name="siteNameT" value="" />
							</form>
							<form action="../sponsor/investigationsReports.xls"
								id="investigations" method="post" enctype="multipart/form-data">
								<input type="hidden" id="siteIdI" name="siteIdI" value="" /> <input
									type="hidden" id="siteNameI" name="siteNameI" value="" />
							</form>
							<form action="../sponsor/adverseEventReports.xls" id="adverseEvents"
								method="post" enctype="multipart/form-data">
								<input type="hidden" id="siteIdA" name="siteIdA" value="" /> <input
									type="hidden" id="siteNameA" name="siteNameA" value="" />
							</form>
						</div>
					</div>
				</div>
					<div class="l-row l-spaced-bottom">
						<div class="l-box">
							<div class="l-box-header">
								<h2 class="l-box-title">
									<span>Data Reports</span> 
								</h2>
							</div>
							<div class="l-box-body l-spaced">
								<h4>Select the Site</h4>
								<div class="col-sm-12">
									<select name="categoryC" id="categoryC" class="form-control"
										required="required">
									<option value="0|All">All</option>
										<c:forEach var="siteList" items="${siteList}">
											<option value="${siteList.id}|${siteList.siteName}">${siteList.siteName}</option>
										</c:forEach>
									</select>
								</div>
								<div class="col-sm-12">
									
									<div class="col-sm-3">
										<input type="button" class="consolidated" class="btn "
											value="CONSOLIDATED">
									</div>
								</div>
							</div>							
							<form action="../admin/ConsolidatedReports.xls" id="consolidated"
								method="post" enctype="multipart/form-data">
								<input type="hidden" id="siteIdC" name="siteIdC" value="" /> 
								<input type="hidden" id="siteNameC" name="siteNameC" value="" />
									
							</form>
						</div>
					</div>
					
					<div class="l-row l-spaced-bottom">
						<div class="l-box">
							<div class="l-box-header">
								<h2 class="l-box-title">
									<span>Patient Count Reports</span> 
								</h2>
							</div>
							<form action="../admin/patientCountReport.xls" id="patientCount"
								method="post" enctype="multipart/form-data">
								
								<button type="submit" class="btn btn-green"
													name="buttonName" value="Create"
													onclick="return fnSubmit(this);" form="patientCount">PATIENT COUNT REPORT</button>
							</form>
						</div>
					</div>
					
					<div class="l-row l-spaced-bottom">
						<div class="l-box">
							<div class="l-box-header">
								<h2 class="l-box-title">
									<span>Patient Count Reports</span> 
								</h2>
							</div>
							<form action="../admin/SiteCountReport.xls" id="siteCount"
								method="post" enctype="multipart/form-data">
								
								<button type="submit" class="btn btn-green"
													name="buttonName" value="Create"
													onclick="return fnSubmit(this);" form="siteCount">SITE COUNT REPORT</button>
							</form>
						</div>
					</div>
				</div>
			</div>
		</div>
		
		
	</div>
</div>

<script>
		$(".demographic").click(function() {
			var id = document.getElementById("category").value;
			if (id.includes("|")){
				var res = id.split("|");
				var siteId = res[0];
				var siteName = res[1];
				$("#siteIdD").val(siteId);
				$("#siteNameD").val(siteName);
				}
			else{
				$("#siteIdD").val(0);
				$("#siteNameD").val(id);
				}
				$("#demographic").submit();
 			
		})
		$(".treatment").click(function() {
			var id = document.getElementById("category").value;
			if (id.includes("|")){
				var res = id.split("|");
				var siteId = res[0];
				var siteName = res[1];
				$("#siteIdT").val(siteId);
				$("#siteNameT").val(siteName);
				}
			else{
				$("#siteIdT").val(0);
				$("#siteNameT").val(id);
				}
				$("#treatment").submit();
 			
		})
		$(".investigations").click(function() {
			var id = document.getElementById("category").value;
			if (id.includes("|")){
				var res = id.split("|");
				var siteId = res[0];
				var siteName = res[1];
				$("#siteIdI").val(siteId);
				$("#siteNameI").val(siteName);
				}
			else{
				$("#siteIdI").val(0);
				$("#siteNameI").val(id);
				}
				$("#investigations").submit();
 			
		})
		$(".adverseEvents").click(function() {
			var id = document.getElementById("category").value;
			if (id.includes("|")){
				var res = id.split("|");
				var siteId = res[0];
				var siteName = res[1];
				$("#siteIdA").val(siteId);
				$("#siteNameA").val(siteName);
				}
			else{
				$("#siteIdA").val(0);
				$("#siteNameA").val(id);
				}
				$("#adverseEvents").submit();
 			
		})
		$(".consolidated").click(function() {
			var id = document.getElementById("categoryC").value;
			if (id.includes("|")){
				var res = id.split("|");
				var siteId = res[0];
				var siteName = res[1];
				$("#siteIdC").val(siteId);
				$("#siteNameC").val(siteName);
				}
			else{
				$("#siteIdC").val(0);
				$("#siteNameC").val(id);
				}
				$("#consolidated").submit();
 			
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
