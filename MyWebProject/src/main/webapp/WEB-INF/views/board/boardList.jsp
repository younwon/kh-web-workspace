<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/WEB-INF/views/include/header.jsp" />

<div class="section-header">
    <h2>자유게시판</h2>
</div>

<div class="board-top">
    <form action="" method="get" class="search-form">
        <select name="">
            <option value="title">제목</option>
            <option value="writer">작성자</option>
            <option value="content">내용</option>
        </select>
        <input type="text" name="" placeholder="검색어를 입력하세요">
        <button type="submit" class="btn btn-outline">검색</button>
    </form>

    <a href="#" class="btn btn-primary">글쓰기</a>
</div>

<table class="board-table">
    <thead>
        <tr>
            <th style="width: 10%;">번호</th>
            <th style="width: 50%;">제목</th>
            <th style="width: 15%;">작성자</th>
            <th style="width: 15%;">작성일</th>
            <th style="width: 10%;">조회수</th>
        </tr>
    </thead>
    <tbody>
        <!-- 추후 JSTL c:forEach로 반복 출력할 영역 -->
        <tr>
            <td>3</td>
            <td class="title-col"><a href="#">JSP 게시판 퍼블리싱 샘플 게시글입니다.</a></td>
            <td>홍길동</td>
            <td>2026-11-25</td>
            <td>42</td>
        </tr>
        <tr>
            <td>2</td>
            <td class="title-col"><a href="#">Tomcat 톰캣 연동 테스트 완료</a></td>
            <td>김개발</td>
            <td>2026-11-24</td>
            <td>19</td>
        </tr>
        <tr>
            <td>1</td>
            <td class="title-col"><a href="#">첫 번째 게시글입니다.</a></td>
            <td>관리자</td>
            <td>2026-11-23</td>
            <td>105</td>
        </tr>
    </tbody>
</table>

<div class="pagination">
    <a href="#" class="page-link">&laquo;</a>
    <a href="#" class="page-link active">1</a>
    <a href="#" class="page-link">2</a>
    <a href="#" class="page-link">3</a>
    <a href="#" class="page-link">&raquo;</a>
</div>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />