package com.kh.board.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.servlet.ServletFileUpload;

import com.kh.board.model.dto.AttachmentDto;
import com.kh.board.model.dto.CeneBoardDto;
import com.kh.board.model.service.BoardService;
import com.kh.common.MyRenamePolicy;
import com.kh.member.model.dto.MemberDto;
import com.oreilly.servlet.MultipartRequest;


@WebServlet("/insert.cene")
public class InsertCeneBoardController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public InsertCeneBoardController() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		if (ServletFileUpload.isMultipartContent(request)) {
			int maxSize = 10000000;
			String path = request.getServletContext().getRealPath("/resources/img_upfiles");
			// 객체 받아오기 : new 생성자(); , 매개변수.메소드();
			
			MultipartRequest multipartRequest = new MultipartRequest(request, path, maxSize, "UTF-8", new MyRenamePolicy());
			
			String boardTitle = multipartRequest.getParameter("boardTitle");
			String boardContent = multipartRequest.getParameter("boardContent");
			String themeColor = multipartRequest.getParameter("themeColor");
			
			// 로그인은 했다고 가정
			HttpSession session = request.getSession();
			MemberDto member = (MemberDto)session.getAttribute("loginMember");
			if (member == null) {
				session.setAttribute("msg", "로그인을 먼저 진행하세요");
				response.sendRedirect(request.getContextPath() + "/fail.do");
				return;
			}
			String memberId = member.getMemberId();
			
			// Attachment
			// 최소 한 개 ~ 최대 네 개
			AttachmentDto at1 = null;
			AttachmentDto at2 = null;
			AttachmentDto at3 = null;
			AttachmentDto at4 = null;
			
			List<AttachmentDto> files = new ArrayList<AttachmentDto>();
			for (int i = 1; i <= 4; i++) {
				String key = "file" + i;
				if (multipartRequest.getOriginalFileName(key) != null) {
					AttachmentDto at = new AttachmentDto();
					at.setOriginName(multipartRequest.getOriginalFileName(key));
					at.setChangeName(multipartRequest.getFilesystemName(key));
					at.setFilePath("resources/img_upfiles");
					at.setBoardType(2);
					
					at.setFileLevel(i == 1 ? 1 : 2);
					files.add(at);
				}
			}
			
			CeneBoardDto cbd = new CeneBoardDto();
			cbd.setMemberId(memberId);
			cbd.setIdolName(boardTitle);
			cbd.setDescription(boardContent);
			cbd.setThemeColor(themeColor);
			cbd.setFiles(files);
			
			int result = new BoardService().insertCeneBoard(cbd);
			
			if (result > 0) {
				response.sendRedirect(request.getContextPath() + "/cenelist.do");
			} else {
				session.setAttribute("msg", "멤바 등록에 실패했습니다");
				//request.getRequestDispatcher("/WEB-INF/views/common/result.jsp").forward(request, response);
				response.sendRedirect(request.getContextPath() + "/fail.do");
			}
		}
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
