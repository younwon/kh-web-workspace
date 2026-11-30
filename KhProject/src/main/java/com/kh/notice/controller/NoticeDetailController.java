package com.kh.notice.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.board.model.service.BoardService;
import com.kh.member.model.dto.MemberDto;
import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.service.NoticeService;


@WebServlet("/notice-detail.do")
public class NoticeDetailController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public NoticeDetailController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String memberId;
		if (request.getSession().getAttribute("loginMember") != null) {
			memberId = ((MemberDto)request.getSession().getAttribute("loginMember")).getMemberId();
		} else {
			memberId = null;
		}
		
		Long noticeNo = Long.parseLong(request.getParameter("noticeNo"));
		System.out.println("선택한 공지사항 : " + noticeNo);
		
		NoticeDto nd = new NoticeService().selectNotice(noticeNo);
		
		if (nd != null) {
			request.setAttribute("notice", nd);
			request.setAttribute("memberId", memberId);
			request.getRequestDispatcher("/WEB-INF/views/notice/notice-detail.jsp").forward(request, response);			
		} else {
			request.setAttribute("msg", "공지 게시글 조회 실패");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
		}
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
