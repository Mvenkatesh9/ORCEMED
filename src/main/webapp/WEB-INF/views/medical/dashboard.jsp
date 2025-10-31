
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<style>
table, th, td {
	border: 1px solid #dadada9c;
	border-collapse: collapse;
	background: #95deff17;
}

th, td, b {
	padding: 10px;
	text-align: left;
	font-size: 16px;
	font-family: poppins;
	width: 5%;
	line-height: 24px;
	margin: -10px;
}
</style>
<div
	style="background-image: url('/Cardiose/resources/img/dashboard-bg.jpg'); height: 100%; background-size: cover;">
	<!-- Page Summary Widget-->
	<div class="widget-page-summary">
		<div class="l-col-lg-8">
			<h2 class="page-title">
				Welcome <span> ${FirstName}<c:if
						test="${not empty MiddleName}"> ${MiddleName}</c:if> ${LastName}
				</span>
			</h2>
			<h4 class="page-sub-title">
				Thanks for Choosing <span id="rotating-text">RAP</span>
			</h4>
			<a href="#" class="page-summary-info-switcher"><i
				class="fa fa-bars"></i></a>
		</div>
		<div class="l-col-lg-8 page-summary-info" style="margin-top:15px ">
			<img
				src="https://medicinespatentpool.org/uploads/2020/04/Sun-Pharma.png"
				style="width:15%" />

		</div>
	</div>
	<!-- slider -->
	<div class="l-spaced">
		<div class="row">
			<div class="col-md-12" style="text-align: center;">
				<h2 style="font-family: poppins; font-size: 30px;">Cliniv RAP
					Application</h2>
			</div>
			<div class="col-md-12 text-center company-dash"></div>
			<div class="row">
				<div class="col-md-12 doctor-dash">
					<div class="col-md-12">
						<table style="width: 100%">
							<tr>
								<th>Study Name</th>
								<th><b>Retrospective chart analysis to evaluate Multidimensional Clustering of Risk Factors in Indians with Heart Disease and/or Family History of Heart Disease Study (MIH Study)</b></th>
							</tr>
							<tr>
								<td>Study Type</td>
								<td><b> Retrospective & Cross Sectional </b></td>
							</tr>
							<tr>
								<td>Protocol Number</td>
								<td><b> SP/RF/RS-12-2021 </b></td>
							</tr>
							<tr>
								<td>Therapeutic Area</td>
								<td><b> Cardiovascular </b></td>
							</tr>

						</table>
					</div>

				</div>
			</div>

			<div class="row" style="margin-top: 20px;">
				<div class="col-md-6 stretch-card grid-margin">
					<div class="card bg-gradient-danger card-img-holder text-white">
						<div class="card-body">
							<img
								src="https://www.bootstrapdash.com/demo/purple/jquery/template/assets/images/dashboard/circle.svg"
								class="card-img-absolute" alt="circle-image">
							<h4 class="font-weight-normal mb-3">Total Sites</h4>
							<i class="icon fa fa-hospital-o float-right"></i>
							<h2 class="mb-5">${reportModel.siteCount}</h2>
						</div>
					</div>
				</div>
				<div class="col-md-6 stretch-card grid-margin">
					<div class="card bg-gradient-sites card-img-holder text-white">
						<div class="card-body">
							<img
								src="https://www.bootstrapdash.com/demo/purple/jquery/template/assets/images/dashboard/circle.svg"
								class="card-img-absolute" alt="circle-image">
							<h4 class="font-weight-normal mb-3">
								Total Patients Enrolled <i
									class="fa fa-pencil-square-o float-right"></i>
							</h4>
							<h2 class="mb-5">${reportModel.patCount}</h2>
						</div>
					</div>
				</div>
			</div>
		</div>

	</div>
</div>
