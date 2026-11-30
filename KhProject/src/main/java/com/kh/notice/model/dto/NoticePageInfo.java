package com.kh.notice.model.dto;

public class NoticePageInfo {
	private int listCount;
	private int currentPage;
	private int pageLimit;
	private int noticeLimit;
	private int maxPage;
	private int startPage;
	private int endPage;
	private int lastStartPage;
	private int offset;
	
	public NoticePageInfo(int listCount, int currentPage, int pageLimit, int noticeLimit, int maxPage, int startPage,
			int endPage, int lastStartPage, int offset) {
		super();
		this.listCount = listCount;
		this.currentPage = currentPage;
		this.pageLimit = pageLimit;
		this.noticeLimit = noticeLimit;
		this.maxPage = maxPage;
		this.startPage = startPage;
		this.endPage = endPage;
		this.lastStartPage = lastStartPage;
		this.offset = offset;
	}
	public int getListCount() {
		return listCount;
	}
	public void setListCount(int listCount) {
		this.listCount = listCount;
	}
	public int getCurrentPage() {
		return currentPage;
	}
	public void setCurrentPage(int currentPage) {
		this.currentPage = currentPage;
	}
	public int getPageLimit() {
		return pageLimit;
	}
	public void setPageLimit(int pageLimit) {
		this.pageLimit = pageLimit;
	}
	public int getNoticeLimit() {
		return noticeLimit;
	}
	public void setNoticeLimit(int noticeLimit) {
		this.noticeLimit = noticeLimit;
	}
	public int getMaxPage() {
		return maxPage;
	}
	public void setMaxPage(int maxPage) {
		this.maxPage = maxPage;
	}
	public int getStartPage() {
		return startPage;
	}
	public void setStartPage(int startPage) {
		this.startPage = startPage;
	}
	public int getEndPage() {
		return endPage;
	}
	public void setEndPage(int endPage) {
		this.endPage = endPage;
	}
	public int getLastStartPage() {
		return lastStartPage;
	}
	public void setLastStartPage(int lastStartPage) {
		this.lastStartPage = lastStartPage;
	}
	public int getOffset() {
		return offset;
	}
	public void setOffset(int offset) {
		this.offset = offset;
	}
	@Override
	public String toString() {
		return "NoticePageInfo [listCount=" + listCount + ", currentPage=" + currentPage + ", pageLimit=" + pageLimit
				+ ", noticeLimit=" + noticeLimit + ", maxPage=" + maxPage + ", startPage=" + startPage + ", endPage="
				+ endPage + ", lastStartPage=" + lastStartPage + ", offset=" + offset + "]";
	}
	
	
	
	
}
