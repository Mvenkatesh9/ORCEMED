
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>
<div class="l-page-header">
	<h2 class="l-page-title">
		<span> Site Users</span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="./dashboard">Home</a></li>
		<li><a href="javascript: history.go(-1)">Trial Sites</a></li>
		<li class="active">Site Users</li>
	</ul>
</div>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">
			<div id="tables" class="resp-tabs-skin-1">
				<ul class="resp-tabs-list">
					<li id="nlist">Site User List</li>
					<!-- <li id="vscrollTable">Add New User</li> -->
				</ul>
				<div class="resp-tabs-container">
					<!-- Default Table-->
					<div>
						<div class="l-row l-spaced-bottom">
							<div class="l-box">
								<div class="l-box-header">
									<h2 class="l-box-title">
										<span>Site Users</span> Table
									</h2>
								</div>
								<div class="l-box-body">
									<table id="dataTableId" cellspacing="0" width="100%"
										class="display">
										<thead>
											<tr>
												<th>User Name</th>
												<th>Role</th>
												<th>Site Name</th>
												<th>Mobile Number</th>
												<th>Email Id</th>
												<th>Created Date</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="userList" items="${userList}">
												<tr>
													<td>${userList.fullName}</td>
													<td>${userList.designation}</td>
													<td>${userList.status}</td>
													<td>${userList.mobileNumber}</td>
													<td>${userList.emailId}</td>
													<td>${userList.createdDate }</td>
											</c:forEach>
										</tbody>
									</table>

								</div>

							</div>
						</div>
					</div>
					<%-- <div class="l-row l-spaced-bottom">
						<div class="l-box">
							<div class="l-box-header">
								<h2 class="l-box-title">
									<span>Create</span> New Site User
								</h2>
							</div>
							<div class="l-box-body l-spaced">
								<form id="create" class="form-horizontal validate" role="form"
									action="../sponsor/createNewSiteUser" method="post"
									enctype="multipart/form-data">

									<div class="form-group row">

										<input type="text" class="form-control" required="required" style="display: none"
											name="siteName" id="siteName" value="${siteNameL}"> <input
											type="text" class="form-control" required="required" style="display: none"
											name="siteId" id="siteId" value="${siteId}">

										<div class="col-sm-6">
											<label class="col-sm-4 control-label" for="title">First
												Name<font color="red">*</font>
											</label>
											<div class="col-sm-8">
												<input type="text" class="form-control" required="required"
													name="firstName" id="firstName">
											</div>
										</div>
										<div class="col-sm-6">
											<label class="col-sm-4 control-label" for="title">Last
												Name<font color="red">*</font>
											</label>
											<div class="col-sm-8">
												<input type="text" class="form-control" required="required"
													name="lastName" id="lastName">
											</div>
										</div>
									</div>
									<div class="form-group row">

										<div class="col-sm-6">
											<label class="col-sm-4 control-label" for="title">Gender<font
												color="red">*</font></label>
											<div class="col-sm-8">
												<select name="gender" id="gender" style="width: 18.6em;"
													required="required">
													<option value="Male">Male</option>
													<option value="Female">Female</option>
												</select>
											</div>
										</div>
										<div class="col-sm-6">
											<label class="col-sm-4 control-label" for="title">Mobile
												Number<font color="red">*</font>
											</label>
											<div class="col-sm-8">
												<input type="text" class="form-control" required="required"
													name="mobile" id="mobile">
											</div>
										</div>

									</div>

									<div class="form-group row">

										<div class="col-sm-6">
											<label class="col-sm-4 control-label" for="title">Email
												Id<font color="red">*</font>
											</label>
											<div class="col-sm-8">
												<input type="text" class="form-control" required="required"
													name="email" id="email">
											</div>
										</div>
										<div class="col-sm-6">
											<label class="col-sm-4 control-label" for="title">Role<font
												color="red">*</font></label>
											<div class="col-sm-8">
												<select name="role" id="role" style="width: 18.6em;"
													required="required">
													<option value="Investigator">Investigator</option>
													<option value="CoInvestigator">CoInvestigator</option>
													<option value="Coordinator">Coordinator</option>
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
					</div> --%>
				</div>
			</div>
		</div>
	</div>
</div>

