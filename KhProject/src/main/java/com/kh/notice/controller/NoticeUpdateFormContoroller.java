package com.kh.notice.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.member.model.dto.MemberDto;
import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.service.NoticeService;

@WebServlet("/notice-update-form.do")
public class NoticeUpdateFormContoroller extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public NoticeUpdateFormContoroller() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String memberId;
		if (request.getSession().getAttribute("loginMember") != null) {
			memberId = ((MemberDto)request.getSession().getAttribute("loginMember")).getMemberId();
			if ("admin".equals(memberId)) {
				Long noticeNo =  Long.parseLong( request.getParameter("noticeNo"));
				System.out.println(noticeNo);
				
				NoticeDto notice = new NoticeService().selectNoticeForm(noticeNo);
				
				request.setAttribute("notice", notice);
				
				request.getRequestDispatcher("/WEB-INF/views/notice/notice_update_form.jsp").forward(request, response);
			}
		} else {
			request.setAttribute("msg", "공지 게시글 수정은 관리자만 작성 가능합니다");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
		}
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
