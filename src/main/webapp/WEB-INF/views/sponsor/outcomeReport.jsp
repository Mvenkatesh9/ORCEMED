
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>

<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Data Analysis</span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="./dashboard">Home</a></li>
		<li class="active">Data Analysis</li>
	</ul>
</div>
<style>
.round {
	position: relative;
	text-align: center;
}

.round label {
	background-color: #fff;
	border: 1px solid #ccc;
	border-radius: 50%;
	cursor: pointer;
	height: 28px;
	left: 0;
	position: relative;
	top: 0;
	width: 28px;
}

.round label:after {
	border: 2px solid #fff;
	border-top: none;
	border-right: none;
	content: "";
	height: 6px;
	left: 7px;
	opacity: 0;
	position: absolute;
	top: 8px;
	transform: rotate(-45deg);
	width: 12px;
}

.round input[type="checkbox"] {
	visibility: hidden;
}

.round input[type="checkbox"]:checked+label {
	background-color: #66bb6a;
	border-color: #66bb6a;
}

.round input[type="checkbox"]:checked+label:after {
	opacity: 1;
}
.common-bg {
	padding: 10px;
	min-height:100px;
	margin: 4px;
	text-align: center;
	background: #white;
	border: 1px solid #F5F1F1;
	-webkit-box-shadow: 0px 0px 5px -2px rgb(0 0 0/ 75%);
	-moz-box-shadow: 0px 0px 5px -2px rgba(0, 0, 0, 0.75);
	box-shadow: 0px 0px 5px -2px rgb(0 0 0/ 75%);
}

.pull-left {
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

.counter{
    font-family: 'Poppins', sans-serif;
    text-align: center;
    padding: 0 20px 20px;
    position: relative;
    margin:20px;
    z-index: 1;
}
.counter:before{
    content: '';
    border: 3px solid #39AE82;
    border-radius: 20px;
    position: absolute;
    left: 0;
    top: 30px;
    bottom: 0;
    right: 0;
    z-index: -1;
    clip-path: polygon(0 0, 100% 0, 100% 50%, 100% 50%, 100% 100%, 0 100%);
}
.counter .counter-icon{
    color: #fff;
    background-color: #39AE82;
    font-size: 33px;
    line-height: 63px;
    width: 65px;
    height: 65px;
    margin: 0 auto 10px;
    border-radius: 50%;
    border: 2px solid #fff;
    box-shadow: 0 0 10px rgba(0,0,0,0.25);
}
.counter .counter-value{
    color: #39AE82;
    font-size: 35px;
    font-weight: 700;
    margin: 30px;
    display: block;
}
.counter h3{
    color: #555;
    font-size: 17px;
    font-weight: 600;
    text-transform: capitalize;
    letter-spacing: 0.5px;
    margin: 0;
}
.counter.green:before{ border-color: #4AB912; }
.counter.green .counter-icon{ background-color: #4AB912; }
.counter.green .counter-value{ color: #4AB912; }

@media screen and (max-width:990px){
    .counter{ margin-bottom: 40px; }
}   
</style>
<div class="l-box no-border">
	<div class="l-box l-spaced-bottom">

		<div class="l-spaced">

			<div class="resp-tabs-container">
				<div>
					<div class="l-row l-spaced-bottom">
							
							<div class="col-sm-12 l-box-body l-spaced">
								<div class="col-sm-3 round">
									<input type="checkbox" checked id="hypCheckbox" /> <label
										for="hypCheckbox"></label>
									<h4>High hsCRP levels (>2 mg/l)</h4>
									<input id = "hsCRP" style="display:none" value="Yes"/> 
								</div>
								<div class="col-sm-3 round">
									<input type="checkbox" id="diaCheckbox" /> <label
										for="diaCheckbox"></label>
									<h4>HbA1c > 7%</h4>
									<input id = "hba1c" style="display:none" value="No"/> 
								</div>
								<div class="col-sm-3 round">
									<input type="checkbox" id="dysCheckbox" /> <label
										for="dysCheckbox"></label>
									<h4>Microalbuminuria (urinary albumin - 30 to 300 mg/24 h)</h4>
									<input id = "urineAlb" style="display:none" value="No"/> 
								</div>
								<div class="col-sm-3 round">
									<input type="checkbox" id="hsCheckbox" /> <label
										for="hsCheckbox"></label>
									<h4>BMI > 25 kg/m2</h4>
								<input id = "bmi" style="display:none" value="No"/> 
								</div>
							
							 <div class="col-md-12 col-sm-12">
					            <div class="counter green">
					                <div class="counter-icon">
					                    <i class="fa fa-user"></i>
					                </div>
					                <span class="counter-value" id="outcomeCount"></span>
					                <h3>Total Patients : <span class="" id="outcomeCountPer"></span> % </h3>
					                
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
$('#hypCheckbox').click(function () {
    if ($(this).attr('checked')) {
    	document.getElementById("hsCRP").value = "Yes"
    } else {
    	document.getElementById("hsCRP").value = "No"
    }
    getFilterData()
})
$('#diaCheckbox').click(function () {
    if ($(this).attr('checked')) {
    	document.getElementById("hba1c").value = "Yes"
    } else {
    	document.getElementById("hba1c").value = "No"
    }
    getFilterData()
})
$('#dysCheckbox').click(function () {
    if ($(this).attr('checked')) {
    	document.getElementById("urineAlb").value = "Yes"
    } else {
    	document.getElementById("urineAlb").value = "No"
    }
    getFilterData()
})
$('#hsCheckbox').click(function () {
    if ($(this).attr('checked')) {
    	document.getElementById("bmi").value = "Yes"
    } else {
    	document.getElementById("bmi").value = "No"
    }
    getFilterData()
})
$(document).ready(function(){
    $('.counter-value').each(function(){
    	var dataNew = (${outcomeCount} / 7000) * 100;
		   document.getElementById("outcomeCount").innerText = ${outcomeCount};
		   document.getElementById("outcomeCountPer").innerText = dataNew.toFixed(2);
        $(this).prop('Counter',0).animate({
            Counter: $(this).text()
        },{
            duration: 1500,
            easing: 'swing',
            step: function (now){
                $(this).text(Math.ceil(now));
            }
        });
    });
});

function getFilterData(){
	
	 $.ajax({
		   url: 'dataAnalysisFilter',
		   type: 'GET',
		   data: 'hsCRP='+ document.getElementById("hsCRP").value + '&urineAlb='+ document.getElementById("urineAlb").value
		   + '&hba1c='+ document.getElementById("hba1c").value + '&bmi='+ document.getElementById("bmi").value,    		   
		   success: function(data) {
			   document.getElementById("outcomeCount").innerText = data;
			    var dataNew = (data / 7000) * 100;
				   document.getElementById("outcomeCountPer").innerText = dataNew.toFixed(2);

				    },
		   error: function(e) {
		   }
		 });  	 
}
	</script>
