
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!-- Page Summary Widget-->
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<div class="l-page-header">
	<style>
table, th, td {
	border: 1px solid black;
	border-collapse: collapse;
}

th, td, b {
	padding: 5px;
	text-align: left;
	font-size: 18px;
	font-family: poppins;
	width: 5%;
	line-height: 30px;
}
</style>
	<h2 class="l-page-title">
		<span>Demographic Information</span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="javascript:void(0)">Home</a></li>
		<li class="active">Demographic Information</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div id="tables" class="resp-tabs-skin-1">
			<ul class="resp-tabs-list">
				<li id="nlist">Demographic Form</li>
			</ul>

			<div class="resp-tabs-container">
				<!-- Default Table-->
				<div>
					<!-- slider -->
					<div class="l-row l-spaced">
						<div class="row">
							<div class="col-md-12 doctor-dash">
								<div class="col-md-12">
									<table style="width: 100%">
										<caption>Demographic Form</caption>
										<tr>
											<th>Serial Number</th>
											<th><b> Patient Serial Number</b></th>
										</tr>
									
										<tr>
											<td>Initials</td>
											<td><b> Patient Full Name </b></td>
										</tr>
										<tr>
											<td>Gender</td>
											<td><b> Gender (Male/ Female)</b></td>
										</tr>
										<tr>
											<td>Age</td>
											<td><b> Age </b></td>
										</tr>
										<tr>
											<td>City/Town</td>
											<td><b> City / Town </b></td>
										</tr>
										<tr>
											<td>State</td>
											<td><b>State</b></td>
										</tr>
										<tr>
											<td>Weight</td>
											<td><b> Weight (In KG)</b></td>
										</tr>
										
										<tr>
											<td>Height</td>
											<td><b> Height (In CM)</b></td>
										</tr>
										<tr>
											<td>BMI</td>
											<td><b> BMI (Auto Calculated from Weight and Height) </b></td>
										</tr>
										<tr>
											<td>Smoker</td>
											<td><b> smoker (Yes/No)</b></td>
										</tr>
										<tr>
											<td>Alcohol</td>
											<td><b> Alcohol (Yes/No)</b></td>
										</tr>
										<tr>
											<td>Pulse</td>
											<td><b> Pulse (per minute)</b></td>
										</tr>
										<tr>
											<td>Blood Pressure</td>
											<td><b> Blood Pressure (Systolic / Diastolic)</b></td>
										</tr>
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
	$('#id').on('click', function() {
		$('#image').trigger('click');

	});
</script>



