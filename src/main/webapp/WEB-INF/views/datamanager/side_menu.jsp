<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<aside id="sb-left" class="l-sidebar l-sidebar-1 t-sidebar-1">
	<!--Switcher-->
	<div class="l-side-box">
		<a href="#" data-ason-type="sidebar" data-ason-to-sm="sidebar"
			data-ason-target="#sb-left"
			class="sidebar-switcher switcher t-switcher-side ason-widget"><i
			class="fa fa-bars"></i></a>
	</div>
	<div class="l-side-box">
		<!--Logo-->
		<div class="widget-logo logo-in-side">
			<h1>
				<a href="javascript:void(0)"><span
					class="logo-default visible-default-inline-block"><img
						src='<c:url value="/resources/img/logo.png"/>' alt="ClinIV"></span><span
					class="logo-medium visible-compact-inline-block"><img
						src='<c:url value="/resources/img/logo_medium.png"/>' alt="ClinIV"
						title="ClinIV"></span> <spanl
						class="logo-small visible-collapsed-inline-block"> </spanl></a>
			</h1>
		</div>
	</div>
	<!--Main Menu-->
	<nav class="sidebar sidebar-offcanvas" id="sidebar">

		<div class="l-side-box">
			<p
				style="text-align: center; padding: 10px 0; background: #ff8f5a; color: white;">Logged
				in as Data Manager</p>
		</div>
		<div class="l-side-box">


			<div class="panel-group" id="accordion">
				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-toggle="collapse" data-parent="#accordion" href="#">Home</a>
						</h4>
					</div>
					<div id="home" class="panel-collapse collapse in">
						<ul data-ason-type="menu" class="ason-widget nav">
							<li><a href="../datamanager/dashboard"><i
									class="icon fa fa-dashboard"></i><span class="title">Home</span>
							</a></li>
						</ul>
					</div>
				</div>

				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-toggle="collapse" data-parent="#accordion" href="#">Study
								Management</a>
						</h4>
					</div>
					<div id="studys" class="panel-collapse collapse in">
						<ul data-ason-type="menu" class="ason-widget nav">
							<li><a href="../datamanager/studyInfo"><i
									class="icon fa fa-outdent"></i><span class="title">Study
										Information</span> </a></li>
							<li><a href="../datamanager/studyDocuments"><i
									class="icon fa fa-outdent"></i><span class="title">Study
										Documents</span> </a></li>
							<li><a href="../datamanager/crf"><i
									class="icon fa fa-outdent"></i><span class="title">Case
										Report Form</span> </a></li>

							<li><a href="../datamanager/trialSites"><i
									class="icon fa fa-user-md"></i><span class="title">Trial
										Sites</span> </a></li>
						</ul>
					</div>
				</div>
				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-toggle="collapse" data-parent="#accordion" href="#">Subject
								Management</a>
						</h4>
					</div>
					<div id="studys" class="panel-collapse collapse in">
						<ul data-ason-type="menu" class="ason-widget nav">

							<li><a href="../datamanager/subjectsAll"><i
									class="icon fa fa-users"></i><span class="title">Subjects
								</span> </a></li>

						</ul>
					</div>
				</div>
				<!-- <div class="panel panel-default">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-toggle="collapse" data-parent="#accordion" href="#">Diary 
								Management (e-PRO)</a>
						</h4>
					</div>
					<div id="studys" class="panel-collapse collapse in">
						<ul data-ason-type="menu" class="ason-widget nav">

							<li><a href="../datamanager/ediary"><i
									class="icon fa fa-users"></i><span class="title">Test Daily Diary
								</span> </a></li>
						</ul>
					</div>
				</div> -->
				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-toggle="collapse" data-parent="#accordion" href="">Query
								Management</a>
						</h4>
					</div>
					<div id="reports" class="panel-collapse collapse in">
						<ul data-ason-type="menu" class="ason-widget nav">
							<li><a href="../datamanager/queries"><i
									class="icon fa fa-outdent"></i><span class="title">Queries</span>
							</a></li>
						</ul>
					</div>
				</div>
				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-toggle="collapse" data-parent="#accordion" href="">Reports</a>
						</h4>
					</div>
					<div id="reports" class="panel-collapse collapse in">
						<ul data-ason-type="menu" class="ason-widget nav">
							<li><a href="../datamanager/downloadLogs"><i
									class="icon fa fa-user"></i><span class="title">Downloaded
										Reports Logs</span> </a></li>
							<!-- <li><a href="../datamanager/logReports"><i
									class="icon fa fa-user"></i><span class="title">Audit Log
										</span> </a></li> 	 -->
							<!-- <li><a href="../datamanager/siteReport"><i
									class="icon fa fa-slack"></i><span class="title">Subject
										Count Report</span> </a></li>
							<li><a href="../datamanager/siteSummaryReport"><i
									class="icon fa fa-anchor"></i><span class="title">Site
										Summary Report</span> </a></li> -->
							<li><a href="../datamanager/customReport1"><i
									class="icon fa fa-code-fork"></i><span class="title">Form
										Status Report</span> </a></li>
							<li><a
								href="../datamanager/customReport2?visitId=1&siteId=1"><i
									class="icon fa fa-table"></i><span class="title">Subject
										Form Status Report</span> </a></li>
						
										
						</ul>
					</div>
				</div>
			</div>
		</div>
	</nav>
	<div class="l-side-box">
		<p style="text-align: center; padding: 20px;">** Application is in
			IST time zone</p>
	</div>
</aside>