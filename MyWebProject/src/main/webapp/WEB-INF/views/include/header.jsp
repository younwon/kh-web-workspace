<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Web Project</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css">
</head>
<body>
    <header class="site-header">
        <div class="header-inner">
            <a href="${pageContext.request.contextPath}/" class="logo">DEV.BOARD</a>
            
            <nav class="gnb">
                <a href="${pageContext.request.contextPath}/">홈</a>
                <a href="http://127.0.0.1:8000/myweb/board.do">자유게시판</a>
                <a href="http://127.0.0.1:8000/myweb/notice.do">공지사항</a>
                <a href="http://127.0.0.1:8000/myweb/mypage.do">마이페이지</a>
            </nav>

            <!-- 로그인 전 / 후 영역 (추후 JSTL c:choose 등으로 분기 처리) -->
            <div class="auth-menu">
                <a href="http://127.0.0.1:8000/myweb/login.do" class="btn btn-outline">로그인</a>
                <a href="http://127.0.0.1:8000/myweb/join.do" class="btn btn-primary">회원가입</a>
            </div>
        </div>
    </header>

    <main class="container">