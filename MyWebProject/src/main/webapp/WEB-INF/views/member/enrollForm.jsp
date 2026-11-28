<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/WEB-INF/views/include/header.jsp" />

<div class="form-box">
    <h2>회원가입</h2>
    <form action="http://127.0.0.1:8000/myweb/insert-member.do" method="post">
        <div class="form-group">
            <label for="enrollId">아이디</label>
            <input type="text" id="enrollId" name="memberId" class="form-control" placeholder="영문, 숫자 조합 4~12자" required>
        </div>

        <div class="form-group">
            <label for="enrollPwd">비밀번호</label>
            <input type="password" id="enrollPwd" name="memberPwd" class="form-control" placeholder="비밀번호 입력" required>
        </div>

        <div class="form-group">
            <label for="enrollPwdCheck">비밀번호 확인</label>
            <input type="password" id="enrollPwdCheck" class="form-control" placeholder="비밀번호 재입력" required>
        </div>

        <div class="form-group">
            <label for="userName">이름</label>
            <input type="text" id="userName" name="memberName" class="form-control" placeholder="이름을 입력하세요" required>
        </div>

        <div class="form-group">
            <label for="email">이메일</label>
            <input type="email" id="email" name="email" class="form-control" placeholder="example@email.com">
        </div>

        <button type="submit" class="btn btn-primary btn-full">가입하기</button>
    </form>

    <div class="form-footer">
        이미 계정이 있으신가요? <a href="#">로그인</a>
    </div>
</div>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />