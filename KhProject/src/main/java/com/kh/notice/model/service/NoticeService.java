package com.kh.notice.model.service;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.kh.common.Template;
import com.kh.notice.model.dao.NoticeDao;
import com.kh.notice.model.dto.NoticeDto;
import com.kh.notice.model.dto.NoticePageInfo;

public class NoticeService {
	
	NoticeDao nd = new NoticeDao();

	public int selectNoticeCount() {
		SqlSession session = Template.getSqlSession();
		int listCount = nd.selectNoticeCount(session);
		session.close();
		return listCount;
	}

	public List<NoticeDto> selectNoticeList(NoticePageInfo pageInfo) {
		SqlSession session = Template.getSqlSession();
		List<NoticeDto> notices = nd.selectNoticeList(session, pageInfo);
		session.close();
		return notices;
	}

	public NoticeDto selectNotice(Long noticeNo) {
		SqlSession session = Template.getSqlSession();
		NoticeDto notice = null;
		
		int result = nd.increaseCount(session, noticeNo);
		
		if (result > 0) {
			session.commit();
			System.out.println("조회수 증가 성공 : " + result);
			
			notice = nd.selectNotice(session, noticeNo);
			System.out.println("공지가져오기 성공 : " + notice);
		}
		session.close();
		
		return notice;
	}

	public int insertNotice(NoticeDto notice) {
		SqlSession session = Template.getSqlSession();
		int result = nd.insertNotice(session, notice);
		
		if (result > 0) {
			session.commit();
		} else {
			session.rollback();
		}
		
		session.close();
		return result;
		
	}

	public NoticeDto selectNoticeForm(Long noticeNo) {
		SqlSession session = Template.getSqlSession();
		NoticeDto notice = nd.selectNotice(session, noticeNo);
		session.close();
		return notice;
	}

	public int updateNotice(NoticeDto notice) {
		SqlSession session = Template.getSqlSession();
		int result = nd.updateNotice(session, notice);
		if (result > 0) {
			session.commit();
		}
		session.close();
		return result;
	}

	public int deleteNotice(Long noticeNo) {
		SqlSession session = Template.getSqlSession();
		int result = nd.deleteNotice(session, noticeNo);
		if (result > 0) {
			session.commit();
		}
		session.close();
		
		return result;
	}

}
