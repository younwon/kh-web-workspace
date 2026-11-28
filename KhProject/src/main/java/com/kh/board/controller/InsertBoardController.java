package com.kh.board.controller;

import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.fileupload.servlet.ServletFileUpload;

import com.kh.board.model.dto.AttachmentDto;
import com.kh.board.model.dto.BoardDto;
import com.kh.board.model.service.BoardService;
import com.kh.common.MyRenamePolicy;
import com.kh.member.model.dto.MemberDto;
import com.oreilly.servlet.MultipartRequest;

@WebServlet("/insert-board.do")
public class InsertBoardController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public InsertBoardController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		// form태그 요청시 multipart/form-data형식으로 전송한 경우
		// request.getParameter로는 값을 뽑을 수 없음
		
		if(ServletFileUpload.isMultipartContent(request)) {
			//System.out.println("잘왔네");
			
			// 파일올리기 작업 1-1. 용량 제한
			int maxSize = 10 * 1024 * 1024;
			// 1-2. 저장경로
			// pageContext
			// HttpServletRequest
			// HttpSession
			// ServletContext
			ServletContext app = request.getServletContext();
			String path = app.getRealPath("/resources/board_upfiles");
			//System.out.println(path);
			
			// 여러 사용자가 같은 이름의 파일을 올리면 기존 파일이 덮어쓰워질수있다(a.jpg에서 a.jpg)
			// 파일 이름 바꾸기 규칙이 필요함
			// 생성자를 호출하면 자동으로 파일이 업로드
			MultipartRequest multiRequest = new MultipartRequest(request, path, maxSize, "UTF-8", new MyRenamePolicy());
			System.out.println("업로드성공");
			// 일반적으로 파일의 경우 반드시 파일명을 변경해서 업로드하는것이 관례
			// 똑같은 파일명을 방지하기 위해서 / 파일명에 한글, 특수문자, 공백문자 포함될 경우 서버에 따라 문제가 발생
			
			String boardTitle = multiRequest.getParameter("boardTitle");
			String boardContent = multiRequest.getParameter("boardContent");
			
			String memberId = ((MemberDto) request.getSession().getAttribute("loginMember")).getMemberId();
			System.out.println(memberId);
			
			BoardDto board = new BoardDto();
			board.setBoardTitle(boardTitle);
			board.setBoardContent(boardContent);
			board.setMemberId(memberId);
			
			AttachmentDto at = null;
			if(multiRequest.getOriginalFileName("upfile") != null) {
				at = new AttachmentDto();
				at.setOriginName(multiRequest.getOriginalFileName("upfile"));
				at.setChangeName(multiRequest.getFilesystemName("upfile"));
				at.setFilePath("resources/board_upfiles");
				at.setFileLevel(2);
				at.setBoardType(1);
			}
			
			int result = new BoardService().insertBoard(board, at);
			
			if (result > 0) {
				//request.getRequestDispatcher("WEB-INF/views/board/board_list.jsp").forward(request, response);
				
				response.sendRedirect(request.getContextPath() + "/boardlist.do?page=1");
				
			} else {
				request.setAttribute("msg", "게시글 작성에 실패했습니다");
				request.getRequestDispatcher("WEB-INF/views/common/result.jsp").forward(request, response);
			}
			
			
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
