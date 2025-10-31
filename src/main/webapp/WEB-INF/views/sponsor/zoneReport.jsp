
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<head>
<script type="text/javascript" src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.7.2/Chart.js">\
</script>
</head>
<body>
<div class="col-md-12">
<div class="col-md-6">
<canvas id="myChart1" style="width:50%;"></canvas>
</div>
<div class="col-md-6">
<canvas id="myChart2" style="width:50%;"></canvas>
</div>
</div>
<div class="col-md-12">
<canvas id="myChart3" style="width:100%;"></canvas>
</div>

<script>
var ctx = document.getElementById("myChart1").getContext('2d');
var myChart1 = new Chart(ctx, {
type: 'doughnut',
data: {
    labels: ["East", "West", "North", "South"],
    datasets: [{
        label: '# of Sites',
        data: [${reportData.eastSiteCount}, ${reportData.westSiteCount}, ${reportData.northSiteCount}, ${reportData.southSiteCount}],
        backgroundColor: [
        	 '#1e88e5',
             '#ffb22b',
             '#00ad45',
             '#7460ee'
        ]
    }]
},
options: {
    title: {
        display: true,
        text: "Site Report"
      },
onClick:function(e){
    var activePoints = myChart1.getElementsAtEvent(e);
    var selectedIndex = activePoints[0]._index;
    getZoneWiseSiteData(this.data.labels[selectedIndex]);
}
}
});
</script>

<script>
var ctx = document.getElementById("myChart2").getContext('2d');
var myChart = new Chart(ctx, {
type: 'doughnut',
data: {
    labels: ["East", "West", "North", "South"],
    datasets: [{
        label: '# of Patients',
        data: [${reportData.eastPatientCount}, ${reportData.westPatientCount}, ${reportData.northPatientCount}, ${reportData.southPatientCount}],
        backgroundColor: [
            'rgba(255, 99, 132, 0.9)',
            'rgba(54, 162, 235, 0.9)',
            'rgba(255, 206, 86, 0.9)',
            'rgba(255, 159, 64, 0.9)'
        ]
    }]
},
options: {
    
    title: {
        display: true,
        text: "Patient Report"
      },
onClick:function(e){
    var activePoints = myChart.getElementsAtEvent(e);
    var selectedIndex = activePoints[0]._index;
    getZoneWisePatientData(this.data.labels[selectedIndex]);
    
}
}
});
</script>
<script>
function getZoneWiseSiteData(select){
	 $.ajax({
		   url: 'zoneReportFilter',
		   type: 'GET',
		   data: 'zoneName='+select + '&category=Site',  		   
		   success: function(data) {
			   resetChart(data, "Sites")
		   },
		   error: function(e) {
		   }
		 });  	 
}
</script>

<script>
function getZoneWisePatientData(select){
	 $.ajax({
		   url: 'zoneReportFilter',
		   type: 'GET',
		   data: 'zoneName='+select + '&category=Patient',  	   		   
		   success: function(data) {
			   resetChart(data, "Patients")
		   },
		   error: function(e) {
		   }
		 });  	 
}
</script>

<script>
var resetChart = function(data, element){
	var canvas = document.getElementById('myChart3');
	var context = canvas.getContext('2d');
	context.clearRect(0, 0, canvas.width, canvas.height); //clear html5 canvas

	if(window.bar != undefined) 
		window.bar.destroy(); 
		window.bar = new Chart(context, {
type: 'bar',
data: {
    labels: data.stateList,
    datasets: [{
        label: element + ' Added',
        data: data.countList,
        backgroundColor: getRandomColorforEach(35),
        borderWidth: 1
    }]
},
options: {
    title: {
        display: true,
        text: "State Wise Report"
      },
      scales: {
          yAxes: [{
              ticks: {
                  beginAtZero: true
              }
          }]
      }

}
});
};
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
</body>
