<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>JSTL</h1>
	
	<p>
		Jakarta Server Page Standard Tag Library의 약어
		JSP에서 사용할 수 있는 커스텀 액션 태그 =><br>
		공통적으로 사용해야하는 코드들의 집합을 보다 쉽게 사용할 수 있도록 태그화해서 표준으로 제공하는 라이브러리(클래스 모읍집)
	</p>
	
	<ol>
		<li>톰캣 사이트 접속</li>
		<li>Standard-1.2.5.jar파일 4개다 다운받기</li>
		<li>WEB-INF/lib폴더에 넣어두기</li>
	</ol>
	
	<c:if test="${ redFruit eq 'apple' }">
		<p style = "color : red; font-size : 50px">사과다잉</p>
	</c:if>
	
	<hr>
	
	<c:choose>
		<c:when test="${ yellowFruit eq 'banana' }">
			<p style="color : yellow; font-size : 50px">바나나</p>
		</c:when>
		<c:otherwise>
			<p>안바나나</p>
		</c:otherwise>
	</c:choose>
	
	<hr>
	
	<table border = "1">
		<thead>
			<tr>
				<th>이름</th>
				<th>주소지</th>
			</tr>
		</thead>
		<tbody>
			<c:choose>
				<c:when test="${ empty list }">
					<tr>
						<th colspan="2">조회결과 없음</th>
					</tr>
				</c:when>
				<c:otherwise>
					<c:forEach var="p" items="${ list }">
						<tr>
							<td>${ p.name }</td>
							<td>${ p.address }</td>
						</tr>
					</c:forEach>
				</c:otherwise>
			</c:choose>
		</tbody>
	</table>
	
	<c:forEach var="i" begin="1" end="6">
		<h${i}>이런것도 가능</h${i}>
	</c:forEach>
	
	
	${ redFruit }
	<c:remove var="redFruit"/>
	${ redFruit }
	
	
	
	
	
</body>
</html>