
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<head>
<script type="text/javascript"
	src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.7.2/Chart.js">\
</script>
<style>
.common-bg {
	padding: 10px;
	min-height: 100px;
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
	margin-top: 6px;
	height: 66px;
	text-align: center;
	line-height: 66px;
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
	background-color: #089526;
}

.investigations i {
	background-color: #ffb22b;
}

.red-color i {
	background-color: #ff3f2b;
}
</style>
</head>
<body>

	<div class="col-md-12">
		<h2>Study Status Report</h2>
		<div class="col-md-6">
			<canvas id="myChart" style="width: 100%;"></canvas>
		</div>

		<div class="col-md-6">
			<canvas id="myChart2" style="width: 100%;"></canvas>
		</div>
	</div>

	<div class="col-sm-6 l-box-body l-spaced">
		<div class="col-sm-12 demographic common-bg">
			<i class="pull-left fa fa-tasks"></i>
			<p>Sites Activated</p>
			<h3 id="totSiteIntCount">${reportData.siteCount}</h3>
		</div>
		<div class="col-sm-6 treatment common-bg">
			<i class="pull-left fa fa-tasks"></i>
			<p>Logged In </p>
			<h3 id="siteLogCount">${reportData.activeCount}</h3>
		</div>
		<div class="col-sm-6 red-color common-bg">
			<i class="pull-left fa fa-tasks"></i>
			<p>Not Logged In </p>
			<h3 id="siteLogCount">${reportData.inActiveCount}</h3>
		</div>

	</div>
	<script>
var dataNew = (${reportData.siteCount} / 15) * 100;

var ctx = document.getElementById("myChart").getContext('2d');
var myChart = new Chart(ctx, {
type: 'pie',

data: {
    labels: ["Expected Sites (15","Sites Activated (" + ${reportData.siteCount} + " - ("+ dataNew.toFixed(2)  + " %) )"],
    datasets: [{
        label: 'Sites Enrolled',
        data: [15, ${reportData.siteCount}],
        backgroundColor: ['#ffb22b',
        	 '#00ad45'],
        borderWidth: 1
    }]
},
options: {
    title: {
        display: true,
        text: "Sites"
      },
onClick:function(e){
    var activePoints = myChart.getElementsAtEvent(e);
    var selectedIndex = activePoints[0]._index;
    alert(this.data.datasets[0].data[selectedIndex]);
}
}
});
var dataPat = (${reportData.patCount} / 145) * 100;

var ctx = document.getElementById("myChart2").getContext('2d');
var myChart = new Chart(ctx, {
type: 'pie',

data: {
    labels: ["Expected Patients (145)","Patients Initiated (" + ${reportData.patCount} + " - ("+ dataPat.toFixed(2)  + " %) )"],
    datasets: [{
        label: 'Patients Enrolled',
        data: [145, ${reportData.patCount}],
        backgroundColor: [ 'rgba(255, 159, 64, 0.9)',
        	'#00ad45'],
        borderWidth: 1
    }]
},
   
options: {
    title: {
        display: true,
        text: "Patients"
      },
onClick:function(e){
    var activePoints = myChart.getElementsAtEvent(e);
    var selectedIndex = activePoints[0]._index;
    alert(this.data.datasets[0].data[selectedIndex]);
}
}
});
function getRandomColorforEach(count) {
    var data =[];
    for (var i = 0; i < count; i++) {
        data.push(getRandomColor());
    }
    return data;
}
function getRandomColor() {
    var letters = '0123456789ABCDEF'.split('');
    var color = '#';
    for (var i = 0; i < 6; i++ ) {
        color += letters[Math.floor(Math.random() * 16)];
    }
    return color;
}
</script>
<script>

$(function() {
 
  
  var lengthText = 3;
  var text = $('#test').text();
  var shortText = $.trim(text).substring(0, lengthText).split(" ").slice(0, -1).join(" ") + "...";
  
  $('#test').prop("title", text);
  $('#test').text(shortText);
  
   $('[data-toggle="tooltip"]').tooltip();
})</script>
</body>
