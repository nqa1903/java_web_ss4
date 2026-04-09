<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chi tiết Bàn</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .card { border: 1px solid #ddd; border-radius: 8px;
            padding: 24px; max-width: 400px; }
        .row { display: flex; justify-content: space-between;
            padding: 8px 0; border-bottom: 1px solid #eee; }
        .key { color: #888; }
        .val { font-weight: bold; }
        .error { color: red; }
        .btn-back { display: inline-block; margin-top: 20px;
            padding: 8px 16px; background: #2196F3;
            color: white; text-decoration: none; border-radius: 4px; }
    </style>
</head>
<body>

<h2>Chi tiết Bàn</h2>

<c:choose>
    <c:when test="${not empty errorMsg}">
        <%-- Bẫy: ID không tồn tại --%>
        <p class="error">⚠ ${errorMsg}</p>
    </c:when>
    <c:otherwise>
        <div class="card">
            <div class="row">
                <span class="key">ID:</span>
                <span class="val">${table.id}</span>
            </div>
            <div class="row">
                <span class="key">Tên bàn:</span>
                <span class="val">${table.name}</span>
            </div>
            <div class="row">
                <span class="key">Sức chứa:</span>
                <span class="val">${table.capacity} người</span>
            </div>
            <div class="row">
                <span class="key">Trạng thái:</span>
                <span class="val">${table.status}</span>
            </div>
        </div>
    </c:otherwise>
</c:choose>

<a href="../list" class="btn-back">← Quay lại danh sách</a>

</body>
</html>