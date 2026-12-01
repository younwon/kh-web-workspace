<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>공지사항 수정</title>
<style>
	form {
		width : 90%;
		margin : auto;
	}
</style>
</head>
<body>
	<jsp:include page="../include/header.jsp" />
	
	<div class="outer">

        <h2 align="center">${ notice.noticeNo }번 공지사항 수정하기</h2>
        <br><br> 
		
        <form action="http://127.0.0.1:8000/kh/update-notice.do" method="post" id="update-form">
            <!-- 수정할 공지사항 번호를 서버로 함께 전송 -->
            <input type="hidden" name="noticeNo" value="${ notice.noticeNo }">

            <div class="form-group">
                <label for="usr">제목</label>
                <input type="text" class="form-control" id="usr" name="noticeTitle" value="${ notice.noticeTitle }" required>
            </div>

            <div class="form-group">
                <label for="comment">내용</label>
                <textarea class="form-control" name="noticeContent" rows="15" id="comment" style="resize:none;" required>${ notice.noticeContent }</textarea>
            </div>

            <div align="center">
                <button type="submit" class="btn btn-sm btn-info">수정하기</button>
                <button type="button" class="btn btn-sm btn-secondary"
                onclick="">뒤로가기</button>
            </div>

        </form>
        
    </div>
    
    <jsp:include page="../include/footer.jsp" />

</body>
</html>