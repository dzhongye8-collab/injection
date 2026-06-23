<%@ page contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@include file="header.jsp" %>

<h2>メニュー</h2>

<p>
ようこそ、
${sessionScope.user.login}
さん
</p>

<hr>

<h3>パスワード変更</h3>

<form action="password-change" method="post">

    新しいパスワード：
    <input type="password" name="password">

    <input type="submit" value="変更">

</form>

<%@include file="footer.jsp" %>

