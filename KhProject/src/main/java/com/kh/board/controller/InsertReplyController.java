package com.kh.board.controller;

import java.io.IOException;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.kh.board.model.dto.ReplyDto;
import com.kh.board.model.service.BoardService;
import com.kh.member.model.dto.MemberDto;


@WebServlet("/insert-reply.do")
public class InsertReplyController extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public InsertReplyController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Long boardNo = Long.parseLong(request.getParameter("boardNo"));
		String content = request.getParameter("replyContent");
		String memberId = ((MemberDto)request.getSession().getAttribute("loginMember")).getMemberId();
		
		ReplyDto rd = new ReplyDto();
		rd.setBoardNo(boardNo);
		rd.setReplyContent(content);
		rd.setReplyWriter(memberId);
		
		int result = new BoardService().insertReply(rd);
		
		// INSERT요청에 성공하면 성공코드100과 성공 메시지 보내기를 Front와 약속
		
		Map<String, String> responseData = Map.of("code", "100", "msg", "댓글 작성에 성공했습니다");
		
		response.setContentType("application/json; charset=UTF-8");
		new Gson().toJson(responseData, response.getWriter());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
