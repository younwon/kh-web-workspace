package com.kh.member.controller;

import java.io.IOException;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.member.model.dto.MemberDto;
import com.kh.member.model.service.MemberService;

@WebServlet("/update-member.do")
public class UpdateMemberController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public UpdateMemberController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		String memberName = request.getParameter("memberName");
		String email = request.getParameter("email");
		System.out.println(memberName);
		System.out.println(email);
		
		MemberDto member = (MemberDto)request.getSession().getAttribute("loginMember");
		
		if (member == null) {
			response.sendRedirect(request.getContextPath());
		}
		
		String memberId = member.getMemberId();
		
		// MemberDTO로 가는것이 좋지만 다른 방법
		
		Map<String, String> map = Map.of("memberId", memberId,
										 "email", email,
										 "memberName", memberName);
		
		int result = new MemberService().updateMember(map);
		System.out.println("다시 contoroller 도착");
		
		if (result > 0) {
			// Update를 성공했는데 session loginMember키값에는 로그인 당시 값들이 담겨 있기 때문에 Update수행 전 값들이 마이페이지에서 출력됨
			
			//request.getRequestDispatcher("/WEB-INF/views/member/mypage.jsp").forward(request, response);
			
			response.sendRedirect(request.getContextPath() + "/mypage.do");
		} else {
			request.setAttribute("msg", "정보수정에 실패했습니다. 잠시 후 다시 시도하세요");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
		}
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
