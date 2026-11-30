package com.kh.notice.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.service.NoticeService;


@WebServlet("/insert-notice.do")
public class InsertNoticeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public InsertNoticeController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		String noticeTitle = request.getParameter("noticeTitle");
		String noticeContent = request.getParameter("noticeContent");
		
		System.out.println("제목 : " + noticeTitle + "\n내용 : " + noticeContent);
		
		NoticeDto notice = new NoticeDto(noticeTitle, noticeContent);
		
		int result = new NoticeService().insertNotice(notice);
		
		if (result > 0) {
			response.sendRedirect(request.getContextPath() + "/notice-list.do?page=1");
		} else {
			request.setAttribute("msg", "공지 게시글 작성에 실패했습니다");
			request.getRequestDispatcher("WEB-INF/views/common/result.jsp").forward(request, response);
		}
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
