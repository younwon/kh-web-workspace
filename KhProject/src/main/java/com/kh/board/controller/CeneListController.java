package com.kh.board.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.board.model.dto.BoardDto;
import com.kh.board.model.dto.CeneBoardDto;
import com.kh.board.model.service.BoardService;

@WebServlet("/cenelist.do")
public class CeneListController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public CeneListController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		List<BoardDto> list = new BoardService().selectCeneList();
		request.setAttribute("boards", list);
		
		request.getRequestDispatcher("/WEB-INF/views/img_board/rescene_board_list.jsp").forward(request, response);
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
