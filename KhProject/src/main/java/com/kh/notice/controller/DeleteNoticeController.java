package com.kh.notice.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.member.model.dto.MemberDto;
import com.kh.notice.model.service.NoticeService;


@WebServlet("/delete-notice.do")
public class DeleteNoticeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public DeleteNoticeController() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		if (request.getSession().getAttribute("loginMember") == null) {
			request.setAttribute("msg", "공지 게시글은 관리자만 삭제 가능합니다");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
		}
		String memberId = ((MemberDto)request.getSession().getAttribute("loginMember")).getMemberId();
		if (!("admin".equals(memberId))) {
			request.setAttribute("msg", "공지 게시글은 관리자만 삭제 가능합니다");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
		}
		
		request.setCharacterEncoding("UTF-8");
		
		Long noticeNo = Long.parseLong(request.getParameter("noticeNo"));
		System.out.println(noticeNo);
		
		int result = new NoticeService().deleteNotice(noticeNo);
		
		if (result > 0) {
			response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
		} else {
			request.setAttribute("msg", "공지 게시글은 삭제에 실패했습니다");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
		}
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doGet(request, response);
	}

}
