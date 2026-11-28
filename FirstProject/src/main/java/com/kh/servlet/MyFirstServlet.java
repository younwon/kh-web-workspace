package com.kh.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/a")
public class MyFirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    // init() => service() => doGet()/doPost() => destroy() => 서블릿 생명주기
	// 웹 서버가 요청을 받으면 외부 프로그램을 실행하고 출력값을 응답으로 보내줌
	// 소켓 연결, HTTP파싱, 스레드 관리, 서블릿의 생명주기 관리 => 톰캣 => 싱글톤패턴으로 객체 하나만 만들어서 사용
	// 웹 개발자는 컨테이너가 만들어준거 가지고 doGet / doPost 채우기

    public MyFirstServlet() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// System.out.println("Get방식으로 URL요청을 보냄");
		// 요청 보낸 쪽 => View
		// URL => Get방식 요청 시 doGet()가 호출됨
		/*
		 * 첫 번째 매개변수 : HttpServletRequest 타입에는 요청 시 전달된 내용들이 담김
		 * => 요청 전송 방식, 요청 URL, 요청한 사용자의 정보, 사용자가 input요소에 입력한 값 등...
		 * 
		 * 두 번째 매개변수 : HttpServletResponse 타입은 요청 처리 후 응답할 때 사용하는 타입
		 * 
		 */
		
		String value = request.getParameter("keyword");
		//System.out.println(value);
		
		if ("user01".equals(value)) {
			response.setContentType("text/html; charset=UTF-8");
			PrintWriter pw = response.getWriter();
			pw.println("<html>");
			pw.println("<head>");
			pw.println("<title>회원 페이지</title>");
			pw.println("</head>");
			pw.println("<body>");
			pw.println("<p>" + value + " 환영합니다</p>");
			pw.println("</body>");
			pw.println("</html>");
		} 
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
