package com.kh.board.model.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.board.model.dto.AttachmentDto;
import com.kh.board.model.dto.BoardDto;
import com.kh.board.model.dto.CeneBoardDto;
import com.kh.board.model.dto.ReplyDto;

public class BoardDao {

	public int insertBoard(SqlSession session, BoardDto board) {
		return session.insert("boardMapper.insertBoard", board);
	}
	
	public int insertAttachment(SqlSession session, AttachmentDto at) {
		return session.insert("boardMapper.insertAttachment", at);
	}
	
	public int selectBoardCount(SqlSession session) {
		return session.selectOne("boardMapper.selectBoardCount");
	}
	
	public List<BoardDto> selectBoardList(SqlSession session, Map<String, Integer> pageInfo) {
		return session.selectList("boardMapper.selectBoardList", pageInfo);
	}
	
	public int increaseCount(SqlSession session, Long boardNo) {
		return session.update("boardMapper.increaseCount", boardNo);
	}
	
	public BoardDto selectBoard(SqlSession session, Long boardNo) {
		return session.selectOne("boardMapper.selectBoard", boardNo);
	}
	
	public AttachmentDto selectAttachment(SqlSession session, Long boardNo) {
		return session.selectOne("boardMapper.selectAttachment", boardNo);
	}

	public int insertCeneBoard(SqlSession session, CeneBoardDto cbd) {
		return session.insert("boardMapper.insertCeneBoard", cbd);
	}

	public List<BoardDto> selectCeneList(SqlSession session) {
		return session.selectList("boardMapper.selectCeneList");
	}

	public CeneBoardDto selectCene(SqlSession session, Long boardNo) {
		return session.selectOne("boardMapper.selectCene", boardNo);
	}

	public int insertReply(SqlSession session, ReplyDto rd) {
		return session.insert("boardMapper.insertReply", rd);
	}

	public List<ReplyDto> selectReply(SqlSession session, Long boardNo) {
		return session.selectList("boardMapper.selectReply", boardNo);
	}
}
