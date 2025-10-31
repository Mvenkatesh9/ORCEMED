
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<script type="text/javascript"
	src="https://unpkg.com/xlsx@0.15.1/dist/xlsx.full.min.js"></script>
	
	<script src="https://cdnjs.cloudflare.com/ajax/libs/xlsx/0.18.5/xlsx.full.min.js"></script>
	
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

.l-main-container {
	width: max-content !important;
}

.l-container {
	width: auto !important;
}

.center-btn {
	top: 0px;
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

b {
	font-family: "poppins", Helvetica, Arial, sans-serif;
}
</style>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Site Summary Report</span>
	</h2>
	<ul class="breadcrumb t-breadcrumb-page" style="display: none">
		<li><a href="./dashboard">Home</a></li>
		<li class="active">Site Summary Report</li>
	</ul>
	 <!--  <button id="exportBtn" style="margin-top: 20px;">Export to Excel</button> -->
	
	<a class="btn btn-green downloadData"
		style="padding: 6px 18px; float: left;">Download Summary</a>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">

			<!-- <div class="form-group row">
				<div class="col-sm-12">
					<div class="myFields"></div>
					<button id="add_button" class="addNew btn btn-success btn-sm">
						<span class="fa fa-plus"></span> Add More Weeks
					</button>
				</div>
			</div> -->

			<div id="tables" class="resp-tabs-skin-1">
				<ul class="resp-tabs-list">
					<li id="nlist">Summary</li>
					<c:forEach var="siteList" items="${siteList}">
						<li id="vscrollTable">${siteList.siteCode}</li>
					</c:forEach>
				</ul>

				<div class="resp-tabs-container">
					<div>
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
								<!-- <div class="l-box-header">
									<h2 class="l-box-title">
										<span>Summary</span> Table
									</h2>
								</div> -->
								<div class="l-box-body">
									<table id="dataTableId" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th colspan=1>Site</th>
												<th colspan=2>Screening</th>
												<th colspan=2>Randomization</th>
												<th colspan=2>Screen Failure</th>
												<th colspan=1>Randomization Failure</th>
												<th colspan=2>Subject Discontinuation</th>
												<th colspan=1>Participant waiting for Randomization</th>
												<th colspan=2>Completed</th>
												<th colspan=1>Number of AE</th>
											</tr>
											<tr class="sub-th">
												<th style="background-color: #00455e"></th>
												<th>Expected</th>
												<th>Actual</th>
												<th>Expected(88% of Expected Screened)</th>
												<th>Actual</th>
												<th>Expected</th>
												<th>Actual</th>
												<th style="background-color: #00455e"></th>
												<th>Post Screening</th>
												<th>Post Randomization</th>
												<th style="background-color: #00455e"></th>
												<th>Visit III:Follow-up</th>
												<th>Visit IV:End of study</th>
												<th style="background-color: #00455e"></th>
											</tr>

										</thead>
										<tbody>
											<c:forEach var="siteList" items="${siteList}">
												<tr>
													<td>${siteList.siteCode}</td>
													<td>${siteList.screenExp}</td>
													<td>${siteList.enrolled}</td>
													<td>${siteList.randomizationExp}</td>
													<td>${siteList.randomizationAct}</td>
													<td>${siteList.screenFailureExp}</td>
													<td>${siteList.screenFailureAct}</td>
													<td>${siteList.randomizationFail}</td>
													<td>${siteList.discontinuedScr}</td>
													<td>${siteList.discontinuedRan}</td>
													<td>${siteList.waitingRand}</td>
													<td>${siteList.visit3Count}</td>
													<td>${siteList.visit4Count}</td>
													<td>${siteList.aeCount}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>

								</div>

							</div>
						</div>
					</div>
					<c:forEach var="siteList" items="${siteList}">
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
								<div class="l-box-header">
									<h2 class="l-box-title">
										Site Code: <span>${siteList.siteCode}</span>
									</h2>
								</div>
								<div class="l-box-body">
									<table id="${siteList.siteCode}" class="subTables" cellspacing="0"
										width="100%" class="display">
										<thead>
											<tr>
												<th colspan=1>Date</th>
												<th colspan=2>Screening</th>
												<th colspan=2>Randomization</th>
												<th colspan=2>Screen Failure</th>
												<th colspan=1>Randomization Failure</th>
												<th colspan=1>Discontinuation</th>
												<!-- <th colspan=2>IP Bottle Kit</th> -->
												<th colspan=1>Discontinuation</th>
												<th colspan=2>No of participant who has completed visit</th>
												<th colspan=1>Number of AE</th>
											</tr>
											<tr class="sub-th">
												<th style="background-color: #00455e"></th>
												<th>Expected</th>
												<th>Actual</th>
												<th>Expected(80% of Expected Screened)</th>
												<th>Actual</th>
												<th>Expected</th>
												<th>Actual</th>
												<th style="background-color: #00455e"></th>
												<th>Post Screening</th>
												<!-- <th>Assigned to Patient</th>
												<th>Unused &amp; present at site</th> -->
												<th>Post Randomization</th>
												<th>Visit III:Follow-up</th>
												<th>Visit IV:End of study</th>
												<th style="background-color: #00455e"></th>
											</tr>

										</thead>
										<tbody>
											<c:forEach var="siteListN" items="${siteList.summaryList}">
												<tr>
													<td>From: <b>${siteListN.fromDate}</b> To: <b>${siteListN.toDate}</b></td>
													<td>${siteListN.screenExp}</td>
													<td>${siteListN.enrolled}</td>
													<td>${siteListN.randomizationExp}</td>
													<td>${siteListN.randomizationAct}</td>
													<td>${siteListN.screenFailureExp}</td>
													<td>${siteListN.screenFailureAct}</td>
													<td>${siteListN.randomizationFail}</td>
													<td>${siteListN.discontinuedScr}</td>
													<%-- <td>${siteListN.enrolled}</td>
												<td>${siteListN.enrolled}</td> --%>
													<td>${siteListN.discontinuedRan}</td>
													<td>${siteListN.visit3Count}</td>
													<td>${siteListN.visit4Count}</td>
													<td>${siteListN.aeCount}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>

								</div>
							</div>
						</div>
					</c:forEach>
				</div>
			</div>
		</div>
	</div>
</div>
<script>
	$(document).ready(
			function() {
				$('#dataTableId').dataTable(
						{
							"order" : [],
							aLengthMenu : [ [ 25, 50, 100, 200, -1 ],
									[ 25, 50, 100, 200, "All" ] ],
							iDisplayLength : -1
						});
			});
	/* $(".downloadData").click(function() { //Single Page
		var type = "xlsx";
		var data = document.getElementById('dataTableId');
		var excelFile = XLSX.utils.table_to_book(data, {
			sheet : "Custom Report"
		});
		XLSX.write(excelFile, {
			bookType : type,
			bookSST : true,
			type : 'base64'
		});
		XLSX.writeFile(excelFile, 'CustomReport.' + type);
	}); */

	/* var wrapper = $(".myFields");
	$(add_button).click(
					function(e) {
						e.preventDefault();
						$(wrapper).append(
		'<div class="form-group"> <div class="question col-md-10"><div class="col-sm-6"><label class="col-md-4" for="question">From Date</label><input type="date" name="fromDate" class="col-md-8 mrg-btm" placeholder="From Date"/></div><div class="col-sm-6"><label class="col-md-4" for="question">To Date</label><input type="date" name="toDate" class="col-md-8 mrg-btm" placeholder="To Date"/></div></div><a href="#" class="btn btn-danger btn-sm delFld center center-btn col-md-2"><span class="fas fa-trash-alt"></span>Delete</a></div></div>'); //add input box
					});

	$(wrapper).on("click", ".delFld", function(e) {
		e.preventDefault();
		$(this).parent('div').remove();
	}) */
</script>
 <script>
 $(".downloadData").click(function() {
      // Create a new workbook
      const workbook = XLSX.utils.book_new();
      const tables = [
          { id: 'dataTableId', name: 'Summary' }
        ];
      var subTables = document.getElementsByClassName("subTables");
		for (var i = 0; i < subTables.length; i++) {
			/* alert($('.subTables').get(i).id); */
			tables.push({id:$('.subTables').get(i).id, name:$('.subTables').get(i).id});  
		}
		// Array of table IDs and sheet names

      // Add each table to the workbook as a new sheet
      tables.forEach(table => {
        const htmlTable = document.getElementById(table.id);
        const worksheet = XLSX.utils.table_to_sheet(htmlTable);
        XLSX.utils.book_append_sheet(workbook, worksheet, table.name);
      });

      // Export the workbook to an Excel file
      XLSX.writeFile(workbook, 'SiteSummaryReport.xlsx');
    });
  </script>

