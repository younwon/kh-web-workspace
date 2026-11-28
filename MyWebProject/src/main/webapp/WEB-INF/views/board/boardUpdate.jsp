<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/WEB-INF/views/include/header.jsp" />

<div class="detail-box">
    <h2 style="margin-bottom: 24px;">게시글 수정</h2>

    <!-- 파일 업로드를 처리할 경우 enctype="multipart/form-data" 추가 -->
    <form action="" method="post">
        <!-- 수정 대상 게시글 번호(PK) 전달용 -->
        <input type="hidden" name="" value="">

        <div class="form-group">
            <label for="updateCategory">카테고리</label>
            <select id="updateCategory" name="" class="form-control">
                <!-- 추후 기존 카테고리 값에 따라 selected 속성 부여 -->
                <option value="free" selected>자유</option>
                <option value="qna">질문</option>
                <option value="info">정보</option>
            </select>
        </div>

        <div class="form-group">
            <label for="updateTitle">제목</label>
            <input type="text" id="updateTitle" name="" class="form-control" value="JSP 게시판 퍼블리싱 샘플 게시글입니다." required>
        </div>

        <div class="form-group">
            <label for="updateContent">내용</label>
            <textarea id="updateContent" name="" class="form-control" required>이 영역에 기존 게시글 본문이 채워져 출력됩니다.
수정 후 저장 버튼을 누르면 업데이트 요청이 전송됩니다.</textarea>
        </div>

        <div class="form-group">
            <label for="updateFile">첨부파일</label>
            <!-- 기존 첨부파일이 있을 때만 출력 (추후 JSTL c:if로 분기) -->
            <div class="current-file">
                <span>현재 파일: sample_document.pdf</span>
                <label style="margin: 0; font-weight: 500; font-size: 0.85rem; cursor: pointer;">
                    <input type="checkbox" name="" value="Y"> 기존 파일 삭제
                </label>
            </div>
            <!-- 기존 파일 유지 시 참조할 hidden 필드 필요하면 활용 -->
            <input type="hidden" name="" value="">
            <input type="file" id="updateFile" name="" class="form-control">
        </div>

        <div style="display: flex; justify-content: flex-end; gap: 10px;">
            <a href="#" class="btn btn-outline">취소</a>
            <button type="submit" class="btn btn-primary">수정 완료</button>
        </div>
    </form>
</div>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />