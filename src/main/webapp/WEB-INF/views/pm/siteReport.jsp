
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>

<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Site Report</span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page" style="display: none">
		<li><a href="./dashboard">Home</a></li>
		<li class="active">Site Report</li>
	</ul>
</div>
<style>
.common-bg {
	padding: 10px;
	min-height:100px;
	text-align: center;
	background: #white;
	border: 1px solid #bbbbbb;
	-webkit-box-shadow: 0px 0px 5px -2px rgb(0 0 0/ 75%);
	-moz-box-shadow: 0px 0px 5px -2px rgba(0, 0, 0, 0.75);
	box-shadow: 0px 0px 5px -2px rgb(0 0 0/ 75%);
}


.blocks .pull-left {
	margin-right: 0px;
	font-size: 25px;
	margin-top: 6px; width : 66px;
	height: 66px;
	text-align: center;
	line-height: 65px;
	-webkit-transition: 0.5s all;
	-moz-transition: 0.5s all;
	-o-transition: 0.5s all;
	-ms-transition: 0.5 sall;
	transition: 0.5s all;
	color: #ffffff;
	border-radius: 50px;
	width: 66px;
} 

.demographic i {
	background-color: #7460ee;
}
.treatment i {
	background-color: #36215f;
}
.investigations i {
	background-color: #ffb22b;
}
.adverseEvents i {
	background-color: #1e88e5;
}
.documents i {
	background-color: #2fbf0b;
}
.completed i {
	background-color: #0b9ebf;
}

</style>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">

			<div class="resp-tabs-container">
				<div>
					<div class="l-row l-spaced-bottom">
						<div class="l-box">
							<div class="l-box-header">
								<h2 class="l-box-title">
									<span>Patient Count Report</span>
								</h2>
							</div>
							<div class="l-box-body l-spaced">
								<h4>Select the Site</h4>
								<select name="siteId" id="siteId"
									style="width: 100%; padding: 10px;" required="required" onchange="getSiteWiseData()">
									<option value="ALL">All</option>
									<c:forEach var="siteList" items="${siteList}" >
										<option value="${siteList.id}|${siteList.siteName}">${siteList.siteName}</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-sm-12 l-box-body l-spaced blocks">
								<div class="col-sm-12 demographic common-bg" style="background: #0580ab; color: #fff">
									<p>Total</p>
									<h3 id="total">${reportData.total}</h3>
								</div>
								<div class="col-sm-3 investigations common-bg" style="background: #fff4b9;">
									<p>Enrolled</p>
									<h3 id="enrolled">${reportData.enrolled}</h3>
								</div>
								<div class="col-sm-3 adverseEvents common-bg" style="background: #ffd8b9;">
									<p>Screen Failure</p>
									<h3 id="screenFailure">${reportData.screenFailure}</h3>
								</div>
								<div class="col-sm-3 documents common-bg" style="background: #ffb9b9;">
									<p>Excluded</p>
									<h3 id="excluded">${reportData.excluded}</h3>
								</div>
								<div class="col-sm-3 documents common-bg" style="background: #e99bff;">
									<p>Discontinued</p>
									<h3 id="discontinued">${reportData.discontinued}</h3>
								</div>
								<div class="col-sm-3 investigations common-bg" style="background: #cfff9b;">
									<p>Randomized</p>
									<h3 id="radomized">${reportData.radomized}</h3>
								</div>
								<div class="col-sm-3 investigations common-bg" style="background: #9bc6ff;">
									<p>Randomization Failure</p>
									<h3 id="randomFailure">${reportData.randomFailure}</h3>
								</div>
								<div class="col-sm-3 adverseEvents common-bg" style="background: #9bdfff;">
									<p>Others</p>
									<h3 id="other">${reportData.other}</h3>
								</div>
								<div class="col-sm-3 documents common-bg" style="background: #9bffad;">
									<p>Completed</p>
									<h3 id="completed">${reportData.completed}</h3>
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
function getSiteWiseData(){
	var select = document.getElementById("siteId").value;
	var siteId = 0;	
	if (select != "ALL"){
		var res = select.split("|");
		siteId = res[0];
		}
	 $.ajax({
		   url: 'siteReportFilter',
		   type: 'GET',
		   data: 'siteId='+siteId,    		   
		   success: function(data) {
			   document.getElementById("total").innerText = data.total;
			   document.getElementById("enrolled").innerText = data.enrolled;
			   document.getElementById("screenFailure").innerText = data.screenFailure;
			   document.getElementById("excluded").innerText = data.excluded;
			   document.getElementById("discontinued").innerText = data.discontinued;
			   document.getElementById("randomFailure").innerText = data.randomFailure;
			   document.getElementById("other").innerText = data.other;
			   document.getElementById("radomized").innerText = data.radomized;
		   },
		   error: function(e) {
		   }
		 });  	 
}
	</script>
