
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<head>
<script type="text/javascript" src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.7.2/Chart.js">\
</script>
</head>
<body>
<div class="col-md-12">
<div class="col-md-6">
<canvas id="myChart" style="width:80%;"></canvas>
</div>
<div class="col-md-6">
<canvas id="myChart2" style="width:50%;"></canvas>
</div>
</div>
<div class="col-md-12">
<canvas id="myChart3" style="width:100%;"></canvas>
</div>
<script>
var ctx = document.getElementById("myChart").getContext('2d');
var myChart = new Chart(ctx, {
type: 'doughnut',
data: {
    labels: ["East", "West", "North", "South"],
    datasets: [{
        label: '# of Votes',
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
    var activePoints = myChart.getElementsAtEvent(e);
    var selectedIndex = activePoints[0]._index;
/*     alert(this.data.datasets[0].data[selectedIndex]);
 */
    resetChart();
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
        label: '# of Votes',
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
/*     alert(this.data.datasets[0].data[selectedIndex]);
 */    resetChart();
}
}
});
</script>

<script>
var resetChart = function(){
var ctx = document.getElementById("myChart3").getContext('2d');
var myChart = new Chart(ctx, {
type: 'bar',
data: {
    labels: ["Andaman and Nicobar (UT)","Andhra Pradesh","Arunachal Pradesh","Assam","Bihar","Chandigarh (UT)","Chhattisgarh",
        "Dadra and Nagar Haveli (UT)","Daman and Diu (UT)","Delhi","Goa","Gujarat","Haryana","Himachal Pradesh","Jammu and Kashmir","Jharkhand","Karnataka",
        "Kerala","Lakshadweep (UT)","Madhya Pradesh","Maharashtra","Manipur","Meghalaya","Mizoram","Nagaland","Orissa","Puducherry (UT)","Punjab","Rajasthan",
        "Sikkim","Tamil Nadu","Telangana","Tripura","Uttar Pradesh","Uttarakhand","West Bengal"],
    datasets: [{
        label: 'Patients Enrolled',
        data: [12, 19, 3, 5, 1, 2, 4, 5, 6, 0, 1, 2, 3, 5, 4, 3, 1, 5, 1, 2, 12, 6, 1, 19, 3, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1],
        backgroundColor: getRandomColorforEach(35),
        borderWidth: 1
    }]
},
options: {
    title: {
        display: true,
        text: "State Wise Report"
      },
onClick:function(e){
    var activePoints = myChart.getElementsAtEvent(e);
    var selectedIndex = activePoints[0]._index;
    alert(this.data.datasets[0].data[selectedIndex]);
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
