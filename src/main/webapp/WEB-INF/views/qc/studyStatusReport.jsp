
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<head>
<script type="text/javascript" src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.7.2/Chart.js">\
</script>
</head>
<body>

<div class="col-md-12">
<h2> Study Status Report</h2>
<div class="col-md-6">
<canvas id="myChart" style="width:100%;"></canvas>
</div>

<div class="col-md-6">
<canvas id="myChart2" style="width:100%;"></canvas>
</div>
</div>

<script>
var ctx = document.getElementById("myChart").getContext('2d');
var myChart = new Chart(ctx, {
type: 'pie',

data: {
    labels: ["Expected Sites (700)","Sites Initiated (" + ${reportData.siteCount} + ")"],
    datasets: [{
        label: 'Sites Enrolled',
        data: [700, ${reportData.siteCount}],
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

var ctx = document.getElementById("myChart2").getContext('2d');
var myChart = new Chart(ctx, {
type: 'pie',

data: {
    labels: ["Expected Patients (7000)","Patients Initiated (" + ${reportData.patCount} + ")"],
    datasets: [{
        label: 'Patients Enrolled',
        data: [7000, ${reportData.patCount}],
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
</body>
