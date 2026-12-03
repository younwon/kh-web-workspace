package com.kh.board.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.board.model.dto.CeneBoardDto;
import com.kh.board.model.service.BoardService;


@WebServlet("/cene-detail.do")
public class CeneDetailController extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public CeneDetailController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Long boardNo = Long.parseLong(request.getParameter("boardNo"));
		
		CeneBoardDto cbd = new BoardService().selectCene(boardNo);
		//System.out.println(cbd);
		
		request.setAttribute("board", cbd);
		request.getRequestDispatcher("/WEB-INF/views/img_board/cene-detail.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
