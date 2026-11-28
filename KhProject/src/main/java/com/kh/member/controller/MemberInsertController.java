package com.kh.member.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.member.model.dto.MemberDto;
import com.kh.member.model.service.MemberService;


@WebServlet("/join.do")
public class MemberInsertController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	// 꼭 필요한게 아닌 이상 필드를 만들지말자
    
	
    public MemberInsertController() {
        super();

    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. POST은 인코딩 설정을 해야한다
		request.setCharacterEncoding("UTF-8");
		// 2. 요청 시 전달 값 (Request Parameter)
		String memberId = request.getParameter("memberId");
		String memberPwd = request.getParameter("memberPwd");
		String memberName = request.getParameter("memberName");
		String email = request.getParameter("email");
		
		// 3. DTO로 가공
		MemberDto member = new MemberDto();
		member.setMemberId(memberId);
		member.setMemberPwd(memberPwd);
		member.setMemberName(memberName);
		member.setEmail(email);
		
		// 4. 요청처리 => 서비스로 전달
		int result = new MemberService().insertMember(member);
		
		// 5. 회원가입에 성공했는지 실패했는지에 따라서 응답화면을 다르게 지정
		if (result > 0) {
			//request.getRequestDispatcher("/index.jsp").forward(request, response);
			
			// sendRedirect방식 : forwarding 했을때 요청 url이 남는 문제를 해결
			response.sendRedirect("/kh");
			
			// sendRedirect : Client에게 URL을 다시 요청하게 함
			// response객체를 이용
			// response.sendRedirect("/다시 요청 보내게할 URL경로");
		} else {
			request.setAttribute("msg", "회원가입에 실패하셨습니다.");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
		}
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
