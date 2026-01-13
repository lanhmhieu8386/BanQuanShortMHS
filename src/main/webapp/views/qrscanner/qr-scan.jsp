<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Quét QR Code</title>
    <script src="https://unpkg.com/html5-qrcode"></script>
    <style>
        body {
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
            background-color: #f5f5f5;
            font-family: Arial, sans-serif;
        }

        #camera-container {
            text-align: center;
        }

        #reader {
            width: 300px;
            height: 300px;
            border: 2px solid #333;
            margin-top: 10px;
        }
    </style>
</head>
<body>
<div id="camera-container">
    <h3>Nhìn vào đây haha</h3>
    <div id="reader"></div>
</div>

<script>
    function onScanSuccess(decodedText, decodedResult) {
        console.log("Đã quét: " + decodedText);
        // Redirect sang view chi tiết
        window.location.href = "/san-pham-chi-tiet/detail?maAoChiTiet=" + decodedText;
    }

    function onScanFailure(error) {
        // không cần xử lý
    }

    Html5Qrcode.getCameras().then(cameras => {
        if (cameras && cameras.length) {
            let cameraId = cameras[0].id;
            const html5QrCode = new Html5Qrcode("reader");
            html5QrCode.start(
                cameraId,
                {fps: 10, qrbox: 250},
                onScanSuccess,
                onScanFailure
            );
        } else {
            alert("Không tìm thấy camera!");
        }
    }).catch(err => console.error(err));
</script>
</body>
</html>
