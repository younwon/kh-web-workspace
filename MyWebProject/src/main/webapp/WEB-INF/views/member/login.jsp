<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/WEB-INF/views/include/header.jsp" />

<div class="form-box">
    <h2>로그인</h2>
    <form action="" method="post">
        <div class="form-group">
            <label for="userId">아이디</label>
            <input type="text" id="userId" name="" class="form-control" placeholder="아이디를 입력하세요" required>
        </div>

        <div class="form-group">
            <label for="userPwd">비밀번호</label>
            <input type="password" id="userPwd" name="" class="form-control" placeholder="비밀번호를 입력하세요" required>
        </div>

        <button type="submit" class="btn btn-primary btn-full">로그인</button>
    </form>

    <div class="form-footer">
        아직 계정이 없으신가요? <a href="#">회원가입</a>
    </div>
</div>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />