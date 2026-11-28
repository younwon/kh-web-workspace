<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/WEB-INF/views/include/header.jsp" />

<div class="error-box">
    <div class="error-badge">!</div>
    <h2>요청을 처리할 수 없습니다</h2>

    <!-- 서블릿에서 포워딩 시 넘겨줄 속성명(예: errorMsg)에 맞춰 변경 -->
    <p class="error-msg">
        ${not empty errorMsg ? errorMsg : '일시적인 오류가 발생했습니다. 잠시 후 다시 시도해 주세요.'}
    </p>

    <div class="error-actions">
        <button type="button" class="btn btn-outline" onclick="history.back();">이전 페이지</button>
        <a href="${pageContext.request.contextPath}/" class="btn btn-primary">메인으로</a>
    </div>
</div>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />