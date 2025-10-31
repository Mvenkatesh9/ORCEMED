
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Master Trial Sites</span> 
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="./dashboard">Home</a></li>
		<li class="active">Master Trial Sites</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">
			<div id="tables" class="resp-tabs-skin-1">
				<ul class="resp-tabs-list">
					<li id="nlist">List of Trial Sites</li>
				</ul>
				<div class="resp-tabs-container">
					<!-- Default Table-->
					<div>
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
								<div class="l-box-header">
									<h2 class="l-box-title">
										<span>Trial Sites</span> Table
									</h2>
								</div>
								<div class="l-box-body" style="overflow-x: auto; white-space: nowrap;">
									<table id="dataTableId" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Zone</th>
												<th>Region</th>
												<th>DR Name</th>
												<th>Speciality</th>
												<th>Site Unique Code</th>
												<th>Site (Clinic/Hospital) Name</th>
												<th>Site (Clinic/Hospital) Address</th>
												<th>City</th>
												<th>HQ</th>
												<th>Area</th>
												<th>State</th>
												<th>Investigator Full Name</th>
												<th>Investigator Qualification</th>
												<th>Investigator Speciality</th>
												<th>Investigator's Medical Registration Number</th>
												<th>Investigator Mobile Number</th>
												<th>Investigator Email Id</th>
												<th>Investigator Email & SMS Sent Date & Time</th>
												<th>Email Status</th>
												<th>SMS Status</th>
												<th>Cliniv Remarks</th>
												<th>Sun Comments</th>
												<th>Created Date</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="trailSiteList" items="${trailSiteList}">
												<tr>
													<td>${trailSiteList.zone}</td>
													<td>${trailSiteList.region}</td>
													<td>${trailSiteList.drName}</td>
													<td>${trailSiteList.speciality}</td>
													<td>${trailSiteList.siteCode}</td>
													<td>${trailSiteList.siteName}</td>
													<td>${trailSiteList.address}</td>
													<td>${trailSiteList.city}</td>
													<td>${trailSiteList.hq}</td>
													<td>${trailSiteList.area}</td>
													<td>${trailSiteList.state}</td>
													<td>${trailSiteList.invName}</td>
													<td>${trailSiteList.invQualification}</td>
													<td>${trailSiteList.invSpeciality}</td>
													<td>${trailSiteList.invRegNumber}</td>
													<td>${trailSiteList.invMobile}</td>
													<td>${trailSiteList.invEmailId}</td>
													<td>${trailSiteList.invEmailDate}</td>
													<td>${trailSiteList.invEmailStatus}</td>
													<td>${trailSiteList.invMobileStatus}</td>
													<td>${trailSiteList.clinivRemarks}</td>
													<td>${trailSiteList.sunRemarks}</td>
													<td>${trailSiteList.createdDate}</td>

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
	
	<script type="text/javascript">
	$(document).ready(function() {
		$('#dataTableId').dataTable({
			"order" : []
		});
	});

	</script>
</div>
