package com.kh.notice.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.service.NoticeService;


@WebServlet("/update-notice.do")
public class UpdateNoticeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public UpdateNoticeController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		Long noticeNo = Long.parseLong(request.getParameter("noticeNo"));
		String noticeTitle = request.getParameter("noticeTitle");
		String noticeContent = request.getParameter("noticeContent");
		System.out.println(noticeNo + "번 \n수정한 제목 : " + noticeTitle + "\n수정한 내용 : " + noticeContent);
		
		NoticeDto notice = new NoticeDto(noticeTitle, noticeContent);
		notice.setNoticeNo(noticeNo);
		
		int result = new NoticeService().updateNotice(notice);
		
		if (result > 0) {
			System.out.println("변경성공");
			response.sendRedirect(request.getContextPath() + "/notice-detail.do?noticeNo=" + noticeNo);
		} else {
			request.setAttribute("msg", "공지사항 수정에 실패했습니다");
			request.getRequestDispatcher("WEB-INF/views/common/result.jsp").forward(request, response);
		}
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
