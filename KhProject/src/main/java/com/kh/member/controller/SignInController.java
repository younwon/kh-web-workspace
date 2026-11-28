package com.kh.member.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.member.model.dao.MemberDao;
import com.kh.member.model.dto.MemberDto;
import com.kh.member.model.service.MemberService;

@WebServlet("/sign-in.do")
public class SignInController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public SignInController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		String memberId = request.getParameter("memberId");
		String memberPwd = request.getParameter("memberPwd");
		
		MemberDto member = new MemberDto();
		member.setMemberId(memberId);
		member.setMemberPwd(memberPwd);
		
		MemberDto loginMember = new MemberService().login(member);
		System.out.println(loginMember);
		
		// 로그인을 구현하는 방법 : 세션, 토큰
		// 로그인된 사용자의 정보를 어딘가에 담아두어야 한다 => 단, 응답이 끝난 뒤에도 사용할 수 있어야함
		if (loginMember != null) { //로그인 성공
			//로그인에 성공후 로그아웃 혹은 브라우저 종료전 까지 유지 => session
			HttpSession session = request.getSession();
			
			//request.setAttribute("loginMember", loginMember);
			//request.getRequestDispatcher("/index.jsp").forward(request, response);
			session.setAttribute("loginMember", loginMember);
			response.sendRedirect("/kh");
			
			
		} else { 
			request.setAttribute("msg", "로그인에 실패했습니다");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
		}
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
	
}
