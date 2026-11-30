package com.kh.board.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.board.model.dto.BoardDto;
import com.kh.board.model.service.BoardService;

@WebServlet("/boardlist.do")
public class BoardListController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public BoardListController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// -페이징처리-
		int listCount;   // 현재 게시판의 총 게시글의 개수
		// => TB_BOARD테이블에서 COUNT(*) (STATUS = 'N')조회
		int currentPage; // 현재 요청 페이지
		// request.getParameter("page")
		int pageLimit;  // 페이지 하단에 버튼을 몇 개 보여줄 것인지
		int boardLimit; // 한 페이지에 보여질 게시글의 최대 개수
		
		int maxPage;   // 가장 마지막 페이지(총 페이지의 개수)
		int startPage; // 페이지 하단에 보여질 페이징바의 시작 값
		int endPage;   // 페이지 하단에 보여질 페이징바의 끝 값
		
		listCount = new BoardService().selectBoardCount();
		currentPage = Integer.parseInt(request.getParameter("page")); //문자열 정수로 바꾸기 원래는 예외처리 필요
		pageLimit = 3;
		boardLimit = 5;
		
		// maxPage : listCount, boardLimit에 영향을 받음
		// => 실수로 나눗셈의 결과를 올림처리하면 maxPage가 나옴
		maxPage = (int)Math.ceil((double)listCount / boardLimit);
		
		// startPage : 하단에 보여지는 페이징 버튼의 시작 값
		// n * pageLimit + 1 : 0,1,2,3..을 startPage값으로 바꾸기
		// n = (currentPage - 1) / pageLimit : 현재페이지를 기준으로 0,1,2,3..을 구하는 공식
		startPage = (currentPage - 1) / pageLimit * pageLimit + 1;
		
		// endPage : 페이지 하단에 보여질 페이징 버튼의 끝 수
		// startPage, pageLimit에 영향을 받음(maxPage도 영향을 끼침)
		endPage = startPage + pageLimit -1;
		if (endPage > maxPage) {
			endPage = maxPage;
		}
		
		int offset = (currentPage -1) * boardLimit; //몇개의 게시물을 건너뛰기할지
		
		Map<String, Integer> pageInfo = Map.of("listCount", listCount,
											   "currentPage", currentPage,
											   "pageLimit", pageLimit,
											   "boardLimit", boardLimit,
											   "startPage", startPage,
											   "endPage", endPage,
											   "maxPage", maxPage,
											   "offset", offset); // pageInfo DTO를 만드는게 더 좋다
		
		List<BoardDto> boards = new BoardService().selectBoardList(pageInfo);
		
		request.setAttribute("boards", boards); //boards를 외부로 보내기 위한 작업
		request.setAttribute("pageInfo", pageInfo);
		
		request.getRequestDispatcher("/WEB-INF/views/board/board_list.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
