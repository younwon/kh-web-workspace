<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>AJAX</title>
</head>
<body>
	<jsp:include page="../include/header.jsp" />
	
	<h1>AJAX(매우중요 ★★★★★★★★★★★)</h1>
	
	<pre>
		AJAX == Asynchronous JavaScript And XML(eXtention Markup Language)
		
		"페이지를 새로고침 하지 않고 서버와 데이터를 주고 받을 수 있는 기술" => "비동기 통신 기술"
		
		동기방식 : 
		1. 사용자가 요청을 보냄
		2. 서버가 요청을 받아서 전체 HTML 데이터를 응답
		3. 브라우저가 응답받은 HTML데이터를 처음부터 끝까지 렌더링 -> 전체 페이지를 다시 로딩 -> 화면이 한 번 깜빡(SSR)
		
		비동기방식 : 
		1. 사용자가 요청을 보냄
		2. JavaScript 객체 형태의 데이터를 응답
		3. JavaScript를 이용해서 필요한 부분만 갱신 -> 부드럽고, 빠름(CSR)
		
		---------------------------------------------------------
		
		JSON == JavaScript Object Notation
		사람이 읽기 쉽고, 기계가 파싱하기 쉬운 데이터 교환형식 => 특징) 텍스트 기반이라 아주 가볍다
		
		* 진짜 자바스크립트 객체 X / 자바스크립트 객체 모양으로 문자열을 만든걸 => JSON형태 => 문법에 아주 엄격함
		
		JSON(무조건 이렇게 작성)
		{
			"name" : "유니",
			"makeId" : "gy****",
			"content" : "댓글내용"
		}
		
		장점 : 가독성이 좋다(XML과 비교해서), 데이터가 가볍다(XML 대비해서), 파싱속도 빠름, 언어 독립적, JavaScript 네이티브 지원
		단점 : 주석 불가, 날짜 타입 없음(문자열로 처리), 함수 불가능
		
		웹 개발의 표준 데이터 형식
		
		<hr>
		
		AJAX의 장점 : 사용자 경험(UX) 향상, 서버의 부하 감소, 네트워크 트래픽 절약
		
		SPA(Single Page Application) 유행 React, Vue, Angular => JavaScript기반의 라이브러리 / 프레임워크
		
		단점 : SEO 취약, 브라우저 히스토리 관리 복잡, JavaScript 의존성 향상, 보안 취약점 증가(XSS)
	</pre>
	
	
	
	<jsp:include page="../include/footer.jsp" />
</body>
</html>