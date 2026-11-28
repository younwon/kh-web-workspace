<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/WEB-INF/views/include/header.jsp" />

<div class="detail-box">
    <h2 style="margin-bottom: 24px;">게시글 작성</h2>

    <!-- 파일 업로드를 추가할 경우 enctype="multipart/form-data" 속성 추가 -->
    <form action="" method="post">
        <div class="form-group">
            <label for="category">카테고리</label>
            <select id="category" name="" class="form-control">
                <option value="">카테고리 선택</option>
                <option value="free">자유</option>
                <option value="qna">질문</option>
                <option value="info">정보</option>
            </select>
        </div>

        <div class="form-group">
            <label for="boardTitle">제목</label>
            <input type="text" id="boardTitle" name="" class="form-control" placeholder="제목을 입력하세요" required>
        </div>

        <div class="form-group">
            <label for="boardContent">내용</label>
            <textarea id="boardContent" name="" class="form-control" placeholder="내용을 입력하세요" required></textarea>
        </div>

        <div class="form-group">
            <label for="upfile">첨부파일</label>
            <input type="file" id="upfile" name="" class="form-control">
        </div>

        <div style="display: flex; justify-content: flex-end; gap: 10px;">
            <a href="#" class="btn btn-outline">취소</a>
            <button type="submit" class="btn btn-primary">등록하기</button>
        </div>
    </form>
</div>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />