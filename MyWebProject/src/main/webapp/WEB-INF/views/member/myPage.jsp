<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/WEB-INF/views/include/header.jsp" />

<div class="mypage-wrap">
    <div class="section-header" style="margin-bottom: 0;">
        <h2>마이페이지</h2>
    </div>

    <!-- 1. 기본 정보 수정 -->
    <section class="mypage-section">
        <h3>기본 정보 수정</h3>
        <form action="" method="post">
            <div class="form-group">
                <label for="myId">아이디</label>
                <!-- 추후 value="${sessionScope.loginUser.userId}" 등으로 바인딩 -->
                <input type="text" id="myId" name="" class="form-control" value="hong123" readonly>
            </div>

            <div class="form-group">
                <label for="myName">이름</label>
                <input type="text" id="myName" name="" class="form-control" value="홍길동" required>
            </div>

            <div class="form-group">
                <label for="myEmail">이메일</label>
                <input type="email" id="myEmail" name="" class="form-control" value="hong@example.com">
            </div>

            <div style="display: flex; justify-content: flex-end;">
                <button type="submit" class="btn btn-primary">정보 수정</button>
            </div>
        </form>
    </section>

    <!-- 2. 비밀번호 변경 -->
    <section class="mypage-section">
        <h3>비밀번호 변경</h3>
        <form action="" method="post">
            <div class="form-group">
                <label for="currentPwd">현재 비밀번호</label>
                <input type="password" id="currentPwd" name="" class="form-control" placeholder="현재 비밀번호 입력" required>
            </div>

            <div class="form-group">
                <label for="newPwd">새 비밀번호</label>
                <input type="password" id="newPwd" name="" class="form-control" placeholder="새 비밀번호 입력" required>
            </div>

            <div class="form-group">
                <label for="newPwdCheck">새 비밀번호 확인</label>
                <input type="password" id="newPwdCheck" name="" class="form-control" placeholder="새 비밀번호 재입력" required>
            </div>

            <div style="display: flex; justify-content: flex-end;">
                <button type="submit" class="btn btn-outline">비밀번호 변경</button>
            </div>
        </form>
    </section>

    <!-- 3. 회원 탈퇴 -->
    <section class="mypage-section danger-section">
        <h3>회원 탈퇴</h3>
        <p class="danger-desc">탈퇴 시 계정 정보는 복구할 수 없습니다. 본인 확인을 위해 비밀번호를 입력해 주세요.</p>
        <form action="" method="post">
            <div class="form-group">
                <label for="deletePwd">비밀번호 확인</label>
                <input type="password" id="deletePwd" name="" class="form-control" placeholder="비밀번호를 입력하세요" required>
            </div>

            <div style="display: flex; justify-content: flex-end;">
                <button type="submit" class="btn btn-danger">회원 탈퇴</button>
            </div>
        </form>
    </section>
</div>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />