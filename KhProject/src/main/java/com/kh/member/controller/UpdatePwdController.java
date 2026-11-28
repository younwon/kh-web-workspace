package com.kh.member.controller;

import java.io.IOException;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.member.model.dto.MemberDto;
import com.kh.member.model.service.MemberService;


@WebServlet("/update-pwd.do")
public class UpdatePwdController extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public UpdatePwdController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		HttpSession session = request.getSession();
		
		String originPwd = request.getParameter("originPwd");
		String changePwd = request.getParameter("changePwd");
		System.out.println(originPwd + changePwd);
		
		MemberDto member =(MemberDto)session.getAttribute("loginMember");
		
		if (member == null) {
			response.sendRedirect(request.getContextPath());
		}
		
		String memberId = member.getMemberId();
		
		Map<String, String> map = Map.of("memberId", memberId,
										 "originPwd", originPwd,
										 "changePwd", changePwd);
		
		int result = new MemberService().updatePwd(map);
		System.out.println("비밀번호 수정후 도착");
		
		if (result > 0) {
			response.sendRedirect(request.getContextPath());
		} else {
			request.setAttribute("msg", "비밀번호 수정에 실패했습니다");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
