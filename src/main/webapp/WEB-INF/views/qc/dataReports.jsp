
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
					<li id="nlist">Report By Dates</li>
				</ul>
				<div class="resp-tabs-container">
					<!-- Default Table-->
					<div>
					<div class="l-row l-spaced-bottom">
						<div class="l-box">
							<div class="l-box-header">
								<h2 class="l-box-title">
									<span>Data Reports</span> Download
								</h2>
							</div>
							<div class="l-box-body l-spaced">
								<h4>Select Dates</h4>
								
							</div>

						<form id="create" class="form-horizontal validate" role="form"
								action="../qc/BasicData.xls" method="post"
								enctype="multipart/form-data">
								<div class="form-group row">
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">Start
											Date<font color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="date" class="form-control" required="required"
												name="fromDate" id="fromDate" value="">
										</div>
									</div>
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">End
											Date<font color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="date" class="form-control" required="required"
												name="toDate" id="toDate" value="">
										</div>
									</div>

								</div>
								<div class="form-group row">
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="basicSelect"></label>
										<div class="col-sm-8">
											<button type="submit" class="btn btn-green" name="buttonName"
												value="Create" onclick="return fnSubmit(this);"
												form="create">DOWNLOAD</button>
										</div>
									</div>
								</div>
							</form>
						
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
				"order" : []
			});
		});
	</script>
