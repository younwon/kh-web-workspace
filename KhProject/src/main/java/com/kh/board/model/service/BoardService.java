package com.kh.board.model.service;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.board.model.dao.BoardDao;
import com.kh.board.model.dto.AttachmentDto;
import com.kh.board.model.dto.BoardDto;
import com.kh.board.model.dto.CeneBoardDto;
import com.kh.board.model.dto.ReplyDto;
import com.kh.board.model.vo.BoardResponse;
import com.kh.common.Template;

public class BoardService {
	private BoardDao bd = new BoardDao();
	
	public int insertBoard(BoardDto board, AttachmentDto at) {
		SqlSession session = Template.getSqlSession();
		int result = bd.insertBoard(session, board);
		
		if (at != null) {
			at.setRefBno(board.getBoardNo());
			result *= bd.insertAttachment(session, at);			
		}
		
		// 트랜잭션 처리
		if (result > 0) {
			session.commit();
		} else {
			session.rollback();
		}
		
		session.close();
		
		return result;
	}
	
	public int selectBoardCount() {
		SqlSession session = Template.getSqlSession();
		int listCount = bd.selectBoardCount(session);
		session.close();
		return listCount;
	}
	
	public List<BoardDto> selectBoardList(Map<String, Integer> pageInfo) {
		SqlSession session = Template.getSqlSession();
		List<BoardDto> boards = bd.selectBoardList(session, pageInfo);
		session.close();
		return boards;
	}
	
	public BoardResponse selectBoard(Long boardNo) {
		SqlSession session = Template.getSqlSession();
		BoardResponse br = null;
		// DB에 최소 한 번(UPDATE실패하면) / 아니면 세 번 간다
		// 상세조회임 => BOARD 조회, ATTACHMENT 조회,  BOARD 조회수 증가 UPDATE
		
		int result = bd.increaseCount(session, boardNo);
		
		if (result > 0) {
			session.commit();
			
			BoardDto board = bd.selectBoard(session, boardNo);
			AttachmentDto at = bd.selectAttachment(session, boardNo);
			
			br = new BoardResponse(board, at);
		}
		session.close();
		
		return br;
	}

	public int insertCeneBoard(CeneBoardDto cbd) {
		SqlSession session = Template.getSqlSession();
		int result = 0;
		try {
			result = bd.insertCeneBoard(session, cbd);
			
			if (result > 0) {
				// 게시글 작성에 성공 > 첨부파일의 정보를 INSERT > 첨부파일의 개수만큼
				List<AttachmentDto> files = cbd.getFiles();
				for (AttachmentDto file : files) {
					file.setRefBno(cbd.getBoardNo());
					
					result = bd.insertAttachment(session, file);
					
					if (result == 0) {
						throw new RuntimeException();
					}
				}
			}
			
		} catch (Exception e) {
			session.rollback();
			result = 0;
		} finally {
			if (result > 0) {
				session.commit();
			}
			session.close();
		}
		
		return result;
	}

	public List<BoardDto> selectCeneList() {
		SqlSession session = Template.getSqlSession();
		List<BoardDto> boards = bd.selectCeneList(session);
		session.close();
		return boards;
	}

	public CeneBoardDto selectCene(Long boardNo) {
		SqlSession session = Template.getSqlSession();
		CeneBoardDto cbd = bd.selectCene(session, boardNo);
		session.close();
		return cbd;
	}

	public int insertReply(ReplyDto rd) {
		SqlSession session = Template.getSqlSession();
		int result = bd.insertReply(session, rd);
		if (result > 0) {
			session.commit();
		}
		session.close();
		return result;
	}

	public List<ReplyDto> selectReply(Long boardNo) {
		SqlSession session = Template.getSqlSession();
		List<ReplyDto> reply = bd.selectReply(session, boardNo);
		session.close();
		return reply;
	}
	
	
}






