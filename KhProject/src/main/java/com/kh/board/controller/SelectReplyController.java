package com.kh.board.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.kh.board.model.dto.ReplyDto;
import com.kh.board.model.service.BoardService;

@WebServlet("/reply.do")
public class SelectReplyController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public SelectReplyController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<ReplyDto> reply = new BoardService().selectReply(Long.parseLong(request.getParameter("boardNo")));
		
		response.setContentType("application/json; charset=UTF-8");
		new Gson().toJson(reply, response.getWriter());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
