<%@ page contentType="text/html; charset=UTF-8" %>
<%
    String userName = (String) request.getAttribute("userName");
%>
<html>
<head><meta charset="UTF-8"><title>ようこそ</title></head>
<body>
  <h1><%= userName %> さん、ログインに成功しました</h1>
  <p><a href="login.jsp">ログイン画面に戻る</a></p>
</body>
</html>
