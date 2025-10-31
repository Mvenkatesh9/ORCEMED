<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<!--[if lt IE 7]>      <html class="no-js lt-ie9 lt-ie8 lt-ie7"> <![endif]-->
<!--[if IE 7]>         <html class="no-js lt-ie9 lt-ie8"> <![endif]-->
<!--[if IE 8]>         <html class="no-js lt-ie9"> <![endif]-->
<!--[if gt IE 8]><!--> <html class="no-js"> <!--<![endif]-->
	<head>
		<meta charset="utf-8">
		<meta http-equiv="X-UA-Compatible" content="IE=edge">
		<meta name="viewport" content="width=device-width, initial-scale=1">
		<title>Cliniv - ELU42 Study</title>		
		<!-- Bootstrap -->
		<script src='<c:url value="/resources/js/modernizr.custom.js"/>'></script>
		<link href='<c:url value="/resources/landing_page/css/bootstrap.min.css"/>' rel="stylesheet">
		<link href='<c:url value="/resources/landing_page/css/jquery.fancybox.css"/>' rel="stylesheet">
		<link href='<c:url value="/resources/landing_page/css/flickity.css"/>' rel="stylesheet" >
		<link href='<c:url value="/resources/landing_page/css/animate.css"/>' rel="stylesheet">
		<link href="http://maxcdn.bootstrapcdn.com/font-awesome/4.2.0/css/font-awesome.min.css" rel="stylesheet">
		<link href='http://fonts.googleapis.com/css?family=Nunito:400,300,700' rel='stylesheet' type='text/css'>
		<link href='<c:url value="/resources/landing_page/css/styles.css"/>' rel="stylesheet">
		<link href='<c:url value="/resources/landing_page/css/queries.css"/>' rel="stylesheet">
		<link rel="shortcut icon" href='<c:url value="/resources/img/fave-icon.png"/>'>
	</head>
	<body>
		<header>
			<section class="container-login100" style="background-image: url('/Cardiose/resources/landing_page/images/bg-01.jpg')">
				<div class="container">
					<div class="col-md-12" style="text-align:center; margin:40px 0">
							<h1 class="animated fadeInDown" style="color:#0593d8">Cliniv <span style="color:#0fc0d4">Application </span></h1>
							<h1> - ELU42 Study</h1>
						</div>
						<div class="col-md-12" style="text-align:center">
							<a href="./web/auth/login.do" class="animated fadeInUp login-btn-landing">Log In</a>
							</div>
						<%-- <div class="col-md-12" style="text-align:center; margin:40px 0">
							<div class="col-md-12" style="text-align:center;">
							<p class="animated fadeInUp"> To get the Mobile Application please click below</p>
								<a href="./web/auth/login.do" class="animated fadeInUp"> 
									<img style="width:180px;" src="<c:url value="/resources/landing_page/images/play_store.png"/>" />
								</a>
								<a href="./web/auth/login.do" class="animated fadeInUp">
									<img style="width:180px;" src="<c:url value="/resources/landing_page/images/app_store.png"/>" />
								</a>
							</div>
						</div> --%>
						<div class="col-md-12" style="text-align:center; margin:40px 0">
						<img src ="https://www.cliniv.in/img/core-img/logo.png" style="width: 10%"/>
						
					</div>
				</div>
			</section>
		</header>

</html>
