package com.kh.member.model.service;

import org.apache.ibatis.session.SqlSession;

import com.kh.common.Template;
import com.kh.member.model.dao.MemberDao;
import com.kh.member.model.dto.MemberDto;

public class MemberService {
	MemberDao md = new MemberDao();
	
	public int insertMember(MemberDto member) {
		SqlSession session = Template.getSqlSession();
		System.out.println("session받기 성공");
		
		int result = md.insertMember(session, member);
		
		if (result > 0) {
			session.commit();
		}
		session.close();
		
		return result;
	}

}
