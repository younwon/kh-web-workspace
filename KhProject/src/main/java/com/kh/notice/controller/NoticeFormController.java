package com.kh.notice.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.member.model.dto.MemberDto;
import com.kh.notice.model.dto.NoticeDto;

@WebServlet("/notice-form.do")
public class NoticeFormController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public NoticeFormController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String memberId;
		if (request.getSession().getAttribute("loginMember") != null) {
			memberId = ((MemberDto)request.getSession().getAttribute("loginMember")).getMemberId();
			if ("admin".equals(memberId)) {
				request.getRequestDispatcher("WEB-INF/views/notice/notice-form.jsp").forward(request, response);
			}
		} else {
			request.setAttribute("msg", "공지 게시글은 관리자만 작성 가능합니다");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
		}
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
