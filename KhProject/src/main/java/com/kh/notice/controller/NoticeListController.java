package com.kh.notice.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.jasper.compiler.PageInfo;

import com.kh.board.model.service.BoardService;
import com.kh.member.model.dto.MemberDto;
import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.dto.NoticePageInfo;
import com.kh.notice.model.service.NoticeService;


@WebServlet("/notice-list.do")
public class NoticeListController extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public NoticeListController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String memberId;
		if (request.getSession().getAttribute("loginMember") != null) {
			memberId = ((MemberDto)request.getSession().getAttribute("loginMember")).getMemberId();
		} else {
			memberId = null;
		}
		
		
		int listCount;
		int currentPage;
		int pageLimit;
		int noticeLimit;
		int maxPage;
		int startPage;
		int endPage;
		int lastStartPage;
		
		System.out.println("cotroller도착");
		listCount = new NoticeService().selectNoticeCount();
		System.out.println("행 : " + listCount);
		
		currentPage = Integer.parseInt(request.getParameter("page"));
		pageLimit = 5;
		noticeLimit = 3;
		
		maxPage = (int)Math.ceil((double)listCount/noticeLimit);
		
		startPage = (currentPage - 1) / pageLimit * pageLimit + 1;
		
		endPage = startPage + pageLimit - 1;
		if (endPage > maxPage) {
			endPage = maxPage;
		}
		
		lastStartPage = ((maxPage -1) / pageLimit) * pageLimit + 1;
		
		int offset = (currentPage - 1) * noticeLimit;
		
		NoticePageInfo pageInfo = new NoticePageInfo(listCount, currentPage, pageLimit, noticeLimit, maxPage, startPage, endPage, lastStartPage, offset);
		
		List<NoticeDto> notices = new NoticeService().selectNoticeList(pageInfo);
		
		System.out.println("조회결과 : " +  notices);
		
		request.setAttribute("notices", notices);
		request.setAttribute("pageInfo", pageInfo);
		request.setAttribute("memberId", memberId);
		
		System.out.println(memberId);
		
		request.getRequestDispatcher("WEB-INF/views/notice/notice_list.jsp").forward(request, response);
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
