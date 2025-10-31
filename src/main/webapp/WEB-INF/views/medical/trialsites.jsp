
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Trial Sites</span> PAGE
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="javascript:void(0)">Home</a></li>
		<li class="active">Trial Sites</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">
			<div id="tables" class="resp-tabs-skin-1">
				<ul class="resp-tabs-list">
					<li id="nlist">List of Trial Sites</li>
					<li id="vscrollTable">Add New Site</li>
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
								<div class="l-box-body">
									<table id="dataTableId" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>Trial Site Name</th>
												<th>Location</th>
												<th>Zone</th>
												<th>Site Code</th>
												<th>Contact Name</th>
												<th>Contact Number</th>
												<th>Created Date</th>
												<th>View Users</th>
												<th>View Patients</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="trailSiteList" items="${trailSiteList}">
												<tr>
													<td>${trailSiteList.siteName}</td>
													<td>${trailSiteList.location}, ${trailSiteList.state}</td>
													<td>${trailSiteList.zone}</td>
													<td>${trailSiteList.siteCode}</td>
													<td>${trailSiteList.contactName}</td>
													<td>${trailSiteList.contactNumber}</td>
													<td>${trailSiteList.createdDate }</td>
													<td><input type="button" class="siteUsers"
														id="${trailSiteList.id}|${trailSiteList.siteName}, ${trailSiteList.location}"
														class="btn " value="VIEW"></td>
													<td><input type="button" class="sitePatients"
														id="${trailSiteList.id}|${trailSiteList.siteName}"
														class="btn " value="VIEW"></td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>

					<div class="l-row l-spaced-bottom">
						<div class="l-box">
							<div class="l-box-header">
								<h2 class="l-box-title">
									<span>Create</span> New Site
								</h2>
							</div>
							<div class="l-box-body l-spaced">
								<form id="create" class="form-horizontal validate" role="form"
									action="../medical/createTrialSite" method="post"
									enctype="multipart/form-data">

									<div class="form-group row">
										<div class="col-sm-6">
											<label class="col-sm-4 control-label" for="title">Site
												Name<font color="red">*</font>
											</label>
											<div class="col-sm-8">
												<input type="text" class="form-control" required="required"
													name="siteName" id="siteName">
											</div>
										</div>
										<div class="col-sm-6">
											<label class="col-sm-4 control-label" for="title">Site
												Location<font color="red">*</font>
											</label>
											<div class="col-sm-8">
												<input type="text" class="form-control" required="required"
													name="location" id="location">
											</div>
										</div>

									</div>
									<div class="form-group row">
										<div class="col-sm-6">
											<label class="col-sm-4 control-label" for="title">Contact
												Name<font color="red">*</font>
											</label>
											<div class="col-sm-8">
												<input type="text" class="form-control" required="required"
													name="cName" id="cName">
											</div>
										</div>
										<div class="col-sm-6">
											<label class="col-sm-4 control-label" for="title">Contact
												Number<font color="red">*</font>
											</label>
											<div class="col-sm-8">
												<input type="number" class="form-control"
													required="required" name="cNumber" id="cNumber">
											</div>
										</div>

									</div>
									<div class="form-group row">
										<div class="col-sm-6">
											<label class="col-sm-4 control-label" for="title">Site Zone<font
												color="red">*</font></label>
											<div class="col-sm-8">
												<select name="zone" id="zone" style="width: 18.6em;"
													required="required">
													<option value="East">East</option>
													<option value="West">West</option>
													<option value="North">North</option>
													<option value="South">South</option>
												</select>
											</div>
										</div>
										<div class="col-sm-6">
											<label class="col-sm-4 control-label" for="title">Site
												Code <font color="red">*</font>
											</label>
											<div class="col-sm-8">
												<input type="text" class="form-control" required="required"
													name="siteCode" id="siteCode">
											</div>
										</div>

									</div>
									<div class="form-group row">
										
										<div class="col-sm-6">
											<label class="col-sm-4 control-label" for="title">State<font
												color="red">*</font></label>
											<div class="col-sm-8">
												<select name="state" id="state" style="width: 18.6em;"
													required="required">
													<option value="Andaman and Nicobar (UT)">Andaman
														and Nicobar (UT)</option>
													<option value="Andhra Pradesh">Andhra Pradesh</option>
													<option value="Arunachal Pradesh">Arunachal
														Pradesh</option>
													<option value="Assam">Assam</option>
													<option value="Bihar">Bihar</option>
													<option value="Chandigarh (UT)">Chandigarh (UT)</option>
													<option value="Chhattisgarh">Chhattisgarh</option>
													<option value="Dadra and Nagar Haveli (UT)">Dadra
														and Nagar Haveli (UT)</option>
													<option value="Daman and Diu (UT)">Daman and Diu
														(UT)</option>
													<option value="Delhi">Delhi</option>
													<option value="Goa">Goa</option>
													<option value="Gujarat">Gujarat</option>
													<option value="Haryana">Haryana</option>
													<option value="Himachal Pradesh">Himachal Pradesh</option>
													<option value="Jammu and Kashmir">Jammu and
														Kashmir</option>
													<option value="Jharkhand">Jharkhand</option>
													<option value="Karnataka">Karnataka</option>
													<option value="Kerala">Kerala</option>
													<option value="Lakshadweep (UT)">Lakshadweep (UT)</option>
													<option value="Madhya Pradesh">Madhya Pradesh</option>
													<option value="Maharashtra">Maharashtra</option>
													<option value="Manipur">Manipur</option>
													<option value="Meghalaya">Meghalaya</option>
													<option value="Mizoram">Mizoram</option>
													<option value="Nagaland">Nagaland</option>
													<option value="Orissa">Orissa</option>
													<option value="Puducherry (UT)">Puducherry (UT)</option>
													<option value="Punjab">Punjab</option>
													<option value="Rajasthan">Rajasthan</option>
													<option value="Sikkim">Sikkim</option>
													<option value="Tamil Nadu">Tamil Nadu</option>
													<option value="Telangana">Telangana</option>
													<option value="Tripura">Tripura</option>
													<option value="Uttar Pradesh">Uttar Pradesh</option>
													<option value="Uttarakhand">Uttarakhand</option>
													<option value="West Bengal">West Bengal</option>
												</select>
											</div>
										</div>

									</div>

									<div class="form-group row">
										<div class="col-sm-6">
											<label class="col-sm-4 control-label" for="basicSelect"></label>
											<div class="col-sm-8">
												<button type="submit" class="btn btn-green"
													name="buttonName" value="Create"
													onclick="return fnSubmit(this);" form="create">Create</button>
											</div>
										</div>
									</div>
								</form>

							</div>

						</div>
					</div>

					<form action="../medical/trialSiteUsers" id="siteUsers"
						method="get" enctype="multipart/form-data">
						<input type="hidden" id="siteId" name="siteId" value="" /> <input
							type="hidden" id="siteNameL" name="siteNameL" value="" />
					</form>
					<form action="../medical/subjects" id="sitePatients" method="get"
						enctype="multipart/form-data">
						<input type="hidden" id="siteIdS" name="siteIdS" value="" /> <input
							type="hidden" id="siteNameS" name="siteNameS" value="" />
					</form>
				</div>
			</div>
		</div>
	</div>
	<script>
	
		$(".siteUsers").click(function() {
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				var res = id.split("|");
				var siteId = res[0];
				var siteName = res[1];
				$("#siteId").val(siteId);
				$("#siteNameL").val(siteName);
				$("#siteUsers").submit();
			}
		})
	</script>
	<script>
		$(".sitePatients").click(function() {
			var id = $(this).attr("id");
			if (id == '' || id === undefined) {
				alert("Please select a Section Id");
			} else {
				var res = id.split("|");
				var siteId = res[0];
				var siteName = res[1];
				$("#siteIdS").val(siteId);
				$("#siteNameS").val(siteName);
				$("#sitePatients").submit();
		}

		})
		
	</script>
	<script type="text/javascript">
	$(document).ready(function() {
		$('#dataTableId').dataTable({
			"order" : []
		});
	});
	</script>
</div>
