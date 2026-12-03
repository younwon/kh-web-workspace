package com.kh.board.model.dto;

import java.util.List;

public class CeneBoardDto {
	private Long boardNo;
	private String memberId;
	private String idolName;
	private String description;
	private String themeColor;
	private int count;
	private List<AttachmentDto> files;
	
	public CeneBoardDto() {
		super();
	}

	public CeneBoardDto(Long boardNo, String memberId, String idolName, String description, String themeColor,
			int count, List<AttachmentDto> files) {
		super();
		this.boardNo = boardNo;
		this.memberId = memberId;
		this.idolName = idolName;
		this.description = description;
		this.themeColor = themeColor;
		this.count = count;
		this.files = files;
	}

	public Long getBoardNo() {
		return boardNo;
	}

	public void setBoardNo(Long boardNo) {
		this.boardNo = boardNo;
	}

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public String getIdolName() {
		return idolName;
	}

	public void setIdolName(String idolName) {
		this.idolName = idolName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getThemeColor() {
		return themeColor;
	}

	public void setThemeColor(String themeColor) {
		this.themeColor = themeColor;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public List<AttachmentDto> getFiles() {
		return files;
	}

	public void setFiles(List<AttachmentDto> files) {
		this.files = files;
	}

	@Override
	public String toString() {
		return "CeneBoardDto [boardNo=" + boardNo + ", memberId=" + memberId + ", idolName=" + idolName
				+ ", description=" + description + ", themeColor=" + themeColor + ", count=" + count + ", files="
				+ files + "]";
	}


	
	
}
