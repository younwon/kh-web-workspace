<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/WEB-INF/views/include/header.jsp" />

<div class="detail-box">
    <div class="detail-header">
        <span class="card-tag">자유</span>
        <h2>JSP 게시판 퍼블리싱 샘플 게시글입니다.</h2>
        <div class="detail-meta">
            <span>작성자: 홍길동</span>
            <span>작성일: 2026-11-25</span>
            <span>조회수: 42</span>
        </div>
    </div>

    <div class="detail-content">
이 영역에 DB에서 조회해 온 게시글 본문이 출력됩니다.
CSS에 white-space: pre-line 속성이 들어가 있어 줄바꿈이 그대로 유지됩니다.
    </div>

    <div class="detail-actions">
        <a href="#" class="btn btn-outline">목록으로</a>
        <div style="display: flex; gap: 8px;">
            <a href="#" class="btn btn-primary">수정</a>
            <form action="" method="post" style="display: inline;">
                <input type="hidden" name="" value="">
                <button type="submit" class="btn btn-danger">삭제</button>
            </form>
        </div>
    </div>
</div>

<!-- 댓글 영역 -->
<div class="comment-box">
    <h3 style="margin-bottom: 16px;">댓글</h3>

    <form action="" method="post" class="comment-form">
        <input type="hidden" name="" value="">
        <input type="text" name="" class="form-control" placeholder="댓글을 입력하세요" required>
        <button type="submit" class="btn btn-primary" style="white-space: nowrap;">등록</button>
    </form>

    <div class="comment-list">
        <div class="comment-item">
            <div>
                <span class="comment-writer">김개발</span>
                <span class="comment-date">2026-11-25 22:10</span>
            </div>
            <p style="margin-top: 6px; font-size: 0.93rem;">깔끔하게 잘 구성되었네요!</p>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />