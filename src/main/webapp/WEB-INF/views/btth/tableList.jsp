<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Quản lý Bàn</title>
  <style>
    body { font-family: Arial, sans-serif; margin: 30px; }
    table { border-collapse: collapse; width: 100%; margin-top: 20px; }
    th, td { border: 1px solid #ddd; padding: 10px; text-align: center; }
    th { background: #4CAF50; color: white; }
    tr:nth-child(even) { background: #f9f9f9; }
    .error  { color: red;    margin: 8px 0; }
    .success { color: green; margin: 8px 0; }
    .btn { padding: 5px 12px; border: none; border-radius: 4px;
      cursor: pointer; font-size: 13px; }
    .btn-blue   { background: #2196F3; color: white; }
    .btn-orange { background: #FF9800; color: white; }
    .btn-red    { background: #f44336; color: white; }
    .badge-empty { color: green; font-weight: bold; }
    .badge-busy  { color: red;   font-weight: bold; }
  </style>
</head>
<body>

<h2>🍽 Danh sách Bàn Nhà hàng</h2>

<%-- Form lọc theo sức chứa --%>
<form action="list" method="get">
  Lọc sức chứa tối thiểu:
  <input name="cap" type="number" value="${cap}" placeholder="Nhập số người" />
  <button type="submit" class="btn btn-blue">Tìm</button>
  <a href="list"><button type="button" class="btn">Xem tất cả</button></a>
</form>

<%-- Hiển thị lỗi nếu có --%>
<c:if test="${not empty errorCap}">
  <p class="error">⚠ ${errorCap}</p>
</c:if>
<c:if test="${not empty errorMsg}">
  <p class="error">⚠ ${errorMsg}</p>
</c:if>

<%-- Bảng danh sách bàn --%>
<table>
  <tr>
    <th>ID</th>
    <th>Tên bàn</th>
    <th>Sức chứa</th>
    <th>Trạng thái</th>
    <th>Hành động</th>
  </tr>

  <c:forEach var="t" items="${tables}">
    <tr>
      <td>${t.id}</td>
      <td>${t.name}</td>
      <td>${t.capacity} người</td>
      <td>
        <c:choose>
          <c:when test="${t.status == 'Trống'}">
            <span class="badge-empty">✔ Trống</span>
          </c:when>
          <c:otherwise>
            <span class="badge-busy">✖ Đang dùng</span>
          </c:otherwise>
        </c:choose>
      </td>
      <td>
          <%-- Nút Xem chi tiết --%>
        <a href="view/${t.id}">
          <button class="btn btn-blue">Chi tiết</button>
        </a>

          <%-- Nút đổi trạng thái --%>
        <c:choose>
          <c:when test="${t.status == 'Trống'}">
            <form action="update-status" method="post" style="display:inline">
              <input type="hidden" name="id"     value="${t.id}">
              <input type="hidden" name="status" value="Đang dùng">
              <button type="submit" class="btn btn-orange">Nhận bàn</button>
            </form>
          </c:when>
          <c:otherwise>
            <form action="update-status" method="post" style="display:inline">
              <input type="hidden" name="id"     value="${t.id}">
              <input type="hidden" name="status" value="Trống">
              <button type="submit" class="btn btn-blue">Trả bàn</button>
            </form>
          </c:otherwise>
        </c:choose>

          <%-- Nút Xóa (giả lập DELETE qua POST) --%>
        <form action="delete/${t.id}" method="post" style="display:inline">
          <button type="submit" class="btn btn-red"
                  onclick="return confirm('Xóa bàn ${t.name}?')">
            Xóa
          </button>
        </form>
      </td>
    </tr>
  </c:forEach>
</table>

</body>
</html>