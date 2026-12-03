package com.kh.board.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.kh.board.model.dto.BoardDto;
import com.kh.board.model.service.BoardService;


@WebServlet("/json.do")
public class JsonResponseController extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public JsonResponseController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<BoardDto> boards = new BoardService().selectCeneList();
		
		//list랑 map으로 직접 구현하면 복잡함
	
		response.setContentType("application/json; charset=UTF-8");
		response.getWriter().println(new Gson().toJson(boards));
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
