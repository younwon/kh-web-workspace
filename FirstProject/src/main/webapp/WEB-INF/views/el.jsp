<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>EL 및 JSTL 공부하기</title>
</head>
<body>
	<h1>열심히 만들기</h1>
	
	<hr>
	
	<h3>EL구문 사용해보기</h3>
	
	학생의 이름 : ${ student.name } <br/>
	학생의 주소 : ${ student.address } <br/>
	<!-- 
		EL 구문의 동작 원리
		.name => getName()
		내부적으로 getter메소드를 찾아서 호출해서 값을 출력해주는 구조
		
		student => value가 Person타입 객체
		Person객체의 필드값을 출력하고자 할 때 키값.필드명을 작성하면
		해당 필드에 네이밍컨벤션에 부합하는 getter를 찾아서 호출해줌
	 -->
	 
	 <button onclick="hwang()">황비홍 버튼</button>
	 
	 <script>
	 	function hwang(){
		 	const name = "황비홍";
		 	const str = "점심밥";
		 	alert(`문자열은 : \${str}`) // 템플릿리터널을 사용하려면 \을 붙임
	 	}
	 </script>
	 
	 <p>없는 키값 출력하는 경우</p>
	 <%--
	 	<p>출력식을 씀 : <% asdfadsf %></p> 이건 에러
	 --%>
	 <p>EL구문을 사용 : ${ asdfasf }</p> <%--이건 그냥 빈 문자열 --%>
	 
	 num : ${ num } <br>
	 str : ${ str } <br>
	 list : ${ list } <br>
	 
	 <hr>
	 기존 자바문법 산술연산, 비교연산 모두 가능하지만 <br>
	 EL구문에서는 키워드로 하는걸 권장한다 <br>
	 
	 나눗셈 => ${ 10 div 3 } <br>
	 모듈러 => ${ 10 mod 3 } <br>
	 
	 <h4>대소비교</h4>
	 
	 ${ 10 gt 3 } <br>
	 ${ 10 lt 3 } <br>
	 ${ 10 ge 3 } <br>
	 ${ 10 le 3 } <br>
	 
	 <h4>동등비교</h4>
	 
	 ${ 10 eq 3 } <br>
	 ${ 10 ne 3 } <br>
	 
	 ${ "안녕" eq '안녕' || false or true} 또는 ${ "안녕" == '안녕' && true and true }
	 
	 <hr>
	 
	 ${ !empty list } <br>
	 ${ student ne null } <br>
	 
</body>
</html>