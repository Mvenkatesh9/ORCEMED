
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<head>
<link
	href="https://cdn.jsdelivr.net/npm/tom-select@2.0.0-rc.4/dist/css/tom-select.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/tom-select@2.0.0-rc.4/dist/js/tom-select.complete.min.js"></script>
<script
	src="https://unpkg.com/bootstrap-table@1.14.2/dist/bootstrap-table.min.js"></script>
<style>
.checkbox-input {
	text-align: center;
}

/* The container */
.checkbox-input {
	position: relative;
	padding-left: 35px;
	margin-bottom: 12px;
	cursor: pointer;
	font-size: 22px;
	-webkit-user-select: none;
	-moz-user-select: none;
	-ms-user-select: none;
	user-select: none;
}

/* Hide the browser's default checkbox */
.checkbox-input input {
	position: absolute;
	opacity: 0;
	cursor: pointer;
	height: 0;
	width: 0;
}

/* Create a custom checkbox */
.checkmark {
	position: absolute;
	top: 15px;
	left: 45%;
	height: 30px;
	width: 30px;
	background-color: #eee;
}

/* On mouse-over, add a grey background color */
.checkbox-input:hover input ~ .checkmark {
	background-color: #ccc;
}

/* When the checkbox is checked, add a blue background */
.checkbox-input input:checked ~ .checkmark {
	background-color: #2196F3;
}

/* Create the checkmark/indicator (hidden when not checked) */
.checkmark:after {
	content: "";
	position: absolute;
	display: none;
}

/* Show the checkmark when checked */
.checkbox-input input:checked ~ .checkmark:after {
	display: block;
}

/* Style the checkmark/indicator */
.checkbox-input .checkmark:after {
	left: 10px;
	top: 6px;
	width: 8px;
	height: 14px;
	border: solid white;
	border-width: 0 3px 3px 0;
	-webkit-transform: rotate(45deg);
	-ms-transform: rotate(45deg);
	transform: rotate(45deg);
}
.questions{
	cursor: pointer;
	color: #ff882b;
}
</style>
</head>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>

</c:if>
<div id="notificationData" style="display: none">${subjectsList}</div>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Subjects</span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page" style="display: none">
		<li><a href="./dashboard">Home</a></li>
		<li class="active">Subjects List</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">
		<div class="l-spaced">
			<div class="resp-tabs-container">
				<!-- Default Table-->
				<div>
					<div class="l-row l-spaced-bottom">
						<div class="l-box">
							<div class="l-box-header">
								<h2 class="l-box-title">
									<span>Subjects</span> Table
								</h2>
							</div>
							<div class="l-box-body l-spaced">
								<h4>Select the Site</h4>
								<select name="siteIdAll" id="siteIdAll" name="siteIdAll"
									placeholder="Select a Site..."
									style="width: 100%; padding: 10px;" required="required"
									onchange="getSiteWiseData()">
									<option value=""></option>
									<option value="ALL">All</option>
									<c:forEach var="siteList" items="${siteList}">
										<option value="${siteList.id}|${siteList.siteName}">${siteList.siteName}</option>
									</c:forEach>
								</select>
							</div>
							<div id="data-access" class="l-box-body">
								<table id="dataTableId" cellspacing="0" width="100%"
									class="display">
									<thead>
										<tr>
											<th>Subject Id</th>
											<!-- <th>Randomized Number</th> -->
											<th>Site Name</th>
											<th>Status</th>
											<th>Registered Date Time</th>
											<!-- <th>Source Document (Prescription/Medical History)</th>
											<th>Source Document (Lab Reports)</th> -->
											<th>DOWNLOAD CRF</th>
										</tr>
									</thead>
									<tbody class="mainContent">
										<c:forEach var="subjectsList" items="${subjectsList}">
											<tr>
												<td class="questions" id="${subjectsList.patientId}">${subjectsList.systemPatId}</td>
												<%-- <td>${subjectsList.randomNumber}</td> --%>
												<td>${subjectsList.siteName}</td>
												<td>${subjectsList.status}<%-- <a data-toggle="modal" id="${subjectsList.patientId}"
														data-target="#LargeModelInprogress" class="btn-link patientStatus">
														Update Status</a> --%></td>
												<td>${subjectsList.registeredDate}</td>
												<%-- <td class="checkbox-input"><input type="checkbox" ${subjectsList.presChecked} onclick="return false;" /> 
												 <span class="checkmark"></span>
												</td>
												<td class="checkbox-input"><input type="checkbox" ${subjectsList.invChecked} onclick="return false;" />
												<span class="checkmark"></span>
												</td> --%>
												<td style="text-align: center"><input type="hidden"
													class="questions btn btn-primary"
													id="${subjectsList.patientId}" value="VIEW CRF"> <a
													class="download btn btn-green" style="margin-top: 5px;"
													href="${subjectsList.crfUrl}" target="_blank" class="btn">CONSOLIDATED CRF
												</a> <input type=hidden class="statusVal"
													value="${subjectsList.crfUrl}"></td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
								<div id="LargeModelInprogress" tabindex="-1" role="dialog"
									aria-labelledby="largeModalLabel" aria-hidden="true"
									class="modal fade">
									<div class="modal-dialog modal-lg">
										<div class="modal-content">
											<div class="modal-header">
												<h4 id="largeModalLabel" class="modal-title">Update
													Subject Status</h4>
												<button type="button" data-dismiss="modal" class="close">
													<span aria-hidden="true">X</span><span class="sr-only">Close</span>
												</button>
											</div>
											<div class="form-group row">
												<div class="col-md-6">
													<div class="modal-body">
														<dl class="dl-horizontal">
															<dt style="margin-top: 9px;">Choose Status</dt>
															<dd>
																<form action="../datamanager/updateSubjectStatus" method="post"
																	id="formInprogress">
																	<select name="statusValue"
																		class="l-spaced form-control">
																		<option value="New">Choose Status</option>
																		<option value="COMPLETED">COMPLETED</option>
																		<option value="ONGOING">ONGOING</option>
																		<option value="ENROLLED">"ENROLLED"</option>
																	</select> <input name="patientIdS" id="patientIdS" type="hidden"
																		value="" /> <input name="siteIdS" id="siteIdS"
																		type="hidden" value="${siteId}" /> <input
																		name="siteNameS" id="siteNameS" type="hidden"
																		value="${siteName}" />
																</form>
															</dd>
															<dt>&nbsp;</dt>
															<dd>
																<button type="submit" class="btn btn-green"
																	value="Submit" form="formInprogress">Update</button>
															</dd>
														</dl>

													</div>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>

							<form action="../datamanager/subjectVisits" id="questions" method="get"
								enctype="multipart/form-data">
								<input type="hidden" id="patientId" name="patientId" value="" />
							</form>
							<form action="../datamanager/subjectDocs" id="documents" method="get"
								enctype="multipart/form-data">
								<input type="hidden" id="patientIdD" name="patientIdD" value="" />
							</form>
							<form action="../datamanager/subjects" id="documents" method="get"
								enctype="multipart/form-data">
								<input type="hidden" id="siteIdS" name="siteIdS" value="" /> <input
									type="hidden" id="siteNameS" name="siteNameS" value="" />
							</form>

						</div>
					</div>
				</div>
			</div>
		</div>
	</div>

	<script>
	 new TomSelect("#siteIdAll",{
	        create: false,
	        sortField: {
	            field: "text",
	            direction: "asc"
	        }
	    });
		$(".questions").click(function() {
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				$("#patientId").val(id);
				$("#questions").submit();
			}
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
				"order" : [],
				aLengthMenu: [
			        [25, 50, 100, 200, -1],
			        [25, 50, 100, 200, "All"]
			    ],
			    iDisplayLength: -1
			});
			
			var userStatusVal = document.getElementsByClassName("statusVal");
			var questionsVal = document.getElementsByClassName("download");
			console.log("StatusC:" + userStatusVal);
			for (var i = 0; i < userStatusVal.length; i++) {
				console.log("Status" + userStatusVal[i].value);
				if (userStatusVal[i].value.length>5) {
					questionsVal[i].style.display = "block";
				} else {
					questionsVal[i].style.display = "none";
				}
			}
		});
	</script>
	<script>
	$(".patientStatus").click(function() {
		var id = $(this).attr("id");
		if (id == '' || id === undefined) {
			alert("Please select a Section Id" + id);
		} else {
			$("#patientIdS").val(id);
		}
	})
</script>
	<script type="text/javascript">
function getSiteWiseData(){
 	var select = document.getElementById("siteIdAll").value;
	var siteId = 0;	
	var siteName = '';	
	if (select != "ALL"){
		var res = select.split("|");
		siteId = res[0];
		siteName = res[1];
		
		var filter, table, tr, td, i;
		  filter = siteName.toUpperCase();
		  table = document.getElementById("dataTableId");
		  tr = table.getElementsByTagName("tr");
		  for (var i = 1; i < tr.length; i++) {
		    var tds = tr[i].getElementsByTagName("td");
		    var flag = false;
		    for(var j = 0; j < tds.length; j++){
		      var td = tds[j];
		      if (td.innerHTML.toUpperCase().indexOf(filter) > -1) {
		        flag = true;
		      } 
		    }
		    if(flag){
		        tr[i].style.display = "";
		    }
		    else {
		        tr[i].style.display = "none";
		    }
		  }
		}
	else{
		var filter, table, tr, td, i;
		  filter = siteName.toUpperCase();
		  table = document.getElementById("dataTableId");
		  tr = table.getElementsByTagName("tr");
		  for (var i = 0; i < tr.length; i++) {
		    var tds = tr[i].getElementsByTagName("td");
		    var flag = false;
		    for(var j = 0; j < tds.length; j++){
		      var td = tds[j];
		      if (td.innerHTML.toUpperCase().indexOf(filter) > -1) {
		        flag = true;
		      } 
		    }
		    if(flag){
		        tr[i].style.display = "";
		    }
		    else {
		        tr[i].style.display = "";
		    }
		  }
	}
/* 	$("#siteId").val(siteId);
	$("#siteName").val(siteName);
	$("#subjectsF").submit(); 
	 */

}
</script>
</div>
