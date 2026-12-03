<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
	.list-area{
		text-align : center;
	}

	.thumbnail{
		box-shadow : 1px 1px 2px #0000002e;
		width : 240px;
		padding : 12px;
		margin : 15px;
		display : inline-block;
		vertical-align : top;
		background-color: #ffffffb0;
		color:#000000b0;
		font-weight: bold;
		border-radius: 12px;
	}

	/* 세로 사진용 : 3:4 틀을 잡고, 찌그러뜨리지 않고 채움(cover), 잘릴 땐 위쪽(얼굴)을 남김 */
	.thumbnail > img{
		width : 100%;
		aspect-ratio : 3 / 4;
		object-fit : cover;
		object-position : top;
		margin-bottom : 8px;
		border : 4px solid #d9e6f5;   /* 대표컬러가 없을 때의 기본 테두리색 */
		border-radius: 12px;
		background : #f3f6fa;
	}

	.thumbnail:hover{
		cursor:pointer;
		opacity:0.8;
	}


</style>
</head>
<body>

	<jsp:include page="../include/header.jsp" />

	<div class="outer">

		<div style="margin-top : 15px; width : 1200px; height : 450px; margin:auto;">
		

<iframe width="100%" height="100%" src="https://www.youtube.com/embed/LSOE3OKjybs" title="[#MMA2026] RESCENE - With + Deja Vu + LOVE ATTACK (4K) | #RESCENE #리센느 #20261114" frameborder="0" allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share" referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
		</div>

			<div style="align:right;" >
				<a class="btn btn-sm btn-primary"
				   style="background:rgb(193 229 255); border:none; width:100%"
				   href="http://127.0.0.1:8000/kh/cene-form.do"
				>글작성</a>
			</div>

		<div class="list-area">

			<br>

			<c:choose>
				<c:when test="${ empty boards }">
					등록괸 멤버가 존재하지 않습니다 <br/>
				</c:when>
				<c:otherwise>
					<c:forEach var="board" items="${ boards }">
						<div id="${ board.boardNo }" class="thumbnail" align="center" onclick="detail(this.id)">
							<img src="${ board.src }" alt="대표이미지" style="border-color:${ board.themeColor }">
							<p>
								<label>No. ${ board.boardNo }</label> / <span>${ board.boardTitle }</span> <br>
								<label>조회수</label> : <span>${ board.count }</span>
							</p>
						</div>
					</c:forEach>
				</c:otherwise>			
			</c:choose>
			
			<script>
				function detail(boardNo){
					location.href = `http://127.0.0.1:8000/kh/\${boardNo}`;
					location.href = `http://127.0.0.1:8000/kh/cene-detail.do?boardNo=\${boardNo}`;
				}
			</script>

			

		</div>



	</div>

	<jsp:include page="../include/footer.jsp" />


</body>
</html>
    