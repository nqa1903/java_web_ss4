<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Danh sach san pham</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
            max-width: 400px;
            background-color: #f9f9f9;
        }
        .label { color: #888; font-size: 13px; }
        .value { font-size: 18px; font-weight: bold; color: #333; }
        .message { color: green; margin-top: 10px; }
    </style>
</head>
<body>

<h2>Ket qua tim kiem san pham</h2>

<div class="card">
    <p class="label">Loai mon an (category):</p>
    <p class="value">${category}</p>   <%-- Lấy từ key "category" trong ModelMap --%>

    <p class="label">So luong hien thi (limit):</p>
    <p class="value">${limit}</p>      <%-- Lấy từ key "limit" trong ModelMap --%>

    <p class="message">✔ ${message}</p> <%-- Lấy từ key "message" trong ModelMap --%>
</div>

</body>
</html>