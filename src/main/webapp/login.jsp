<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head><meta charset="UTF-8"><title>ログイン</title></head>
<body>
  <h1>ログイン</h1>
  <% String error = (String) request.getAttribute("error"); %>
  <% if (error != null) { %>
      <p style="color:red;"><%= error %></p>
  <% } %>
  <form action="login" method="post">
    ID：    <input type="text"     name="userId"  ><br>
    パスワード：<input type="password" name="password"><br>
    <input type="submit" value="ログイン">
  </form>
  <p><a href="register.jsp">新規登録はこちら</a> / 
     <a href="edit_search.jsp">情報修正はこちら</a></p>
</body>
</html>
