package com.kh.notice.model.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.dto.NoticePageInfo;

public class NoticeDao {

	public int selectNoticeCount(SqlSession session) {
		return session.selectOne("noticeMapper.selectNoticeCount");
	}

	public List<NoticeDto> selectNoticeList(SqlSession session, NoticePageInfo pageInfo) {
		return session.selectList("noticeMapper.selectNoticeList", pageInfo);
	}

	public int increaseCount(SqlSession session, Long noticeNo) {
		return session.update("noticeMapper.increaseCount", noticeNo);
	}

	public NoticeDto selectNotice(SqlSession session, Long noticeNo) {
		return session.selectOne("noticeMapper.selectNotice", noticeNo);
	}

	public int insertNotice(SqlSession session, NoticeDto notice) {
		return session.insert("noticeMapper.insertNotice", notice);
	}

	public int updateNotice(SqlSession session, NoticeDto notice) {
		return session.update("noticeMapper.updateNotice", notice);
	}

	public int deleteNotice(SqlSession session, Long noticeNo) {
		return session.update("noticeMapper.deleteNotice", noticeNo);
	}

}
