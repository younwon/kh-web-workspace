<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>참고를 잘하자</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link href="https://fonts.googleapis.com/css2?family=Jua&display=swap" rel="stylesheet">
<style>
   
    .idol-detail{
        --c : #ff8fc7;
        --c-soft : color-mix(in srgb, var(--c) 16%, white);
        --c-mid : color-mix(in srgb, var(--c) 48%, white);
        --ink : #33284a;

        padding : 48px 16px 72px;
        color : var(--ink);
        font-family : 'Pretendard', 'Apple SD Gothic Neo', 'Malgun Gothic', sans-serif;

        background-color : #fff;
        background-image :
            linear-gradient(90deg, color-mix(in srgb, var(--c) 13%, transparent) 50%, transparent 50%),
            linear-gradient(color-mix(in srgb, var(--c) 13%, transparent) 50%, transparent 50%);
        background-size : 40px 40px;
    }

    .idol-sheet{
        max-width : 980px;
        margin : 0 auto;
        padding : 40px;
        background : #fff;
        border : 3px solid var(--ink);
        border-radius : 28px;
        box-shadow : 10px 10px 0 var(--c-mid);
    }

    .idol-main{
        display : grid;
        grid-template-columns : minmax(0, 340px) minmax(0, 1fr);
        gap : 44px;
    }

    /* ---------- 포토카드 ---------- */
    .idol-hero{
        position : relative;
    }

    .idol-card{
        position : relative;
        overflow : hidden;
        border : 3px solid var(--ink);
        border-radius : 22px;
        background : var(--c-soft);
        box-shadow : 7px 7px 0 var(--c);
    }

    .idol-card img{
        display : block;
        width : 100%;
        aspect-ratio : 3 / 4;
        object-fit : cover;
        object-position : top;
    }


    .idol-hero .idol-card::after{
        content : '';
        position : absolute;
        inset : 0;
        background : linear-gradient(115deg,
            transparent 35%,
            rgba(255, 255, 255, 0.65) 46%,
            rgba(255, 190, 240, 0.40) 50%,
            rgba(170, 230, 255, 0.40) 54%,
            transparent 65%);
        background-size : 260% 100%;
        background-repeat : no-repeat;
        animation : idol-shine 4.5s ease-in-out infinite;
        pointer-events : none;
    }

    @keyframes idol-shine{
        0%        { background-position : 170% 0; }
        45%, 100% { background-position : -70% 0; }
    }

    .idol-sparkle{
        position : absolute;
        width : 26px;
        height : 26px;
        background : var(--c);
        clip-path : polygon(50% 0, 61% 39%, 100% 50%, 61% 61%, 50% 100%, 39% 61%, 0 50%, 39% 39%);
        animation : idol-twinkle 1.8s ease-in-out infinite alternate;
    }

    .idol-sparkle.s1{ top : -16px;    left : -18px;  width : 38px; height : 38px; background : #ffd84a; }
    .idol-sparkle.s2{ top : 22px;     right : -22px; animation-delay : 0.5s; }
    .idol-sparkle.s3{ bottom : 70px;  left : -28px;  width : 24px; height : 24px; animation-delay : 0.9s; }
    .idol-sparkle.s4{ bottom : -18px; right : 18px;  width : 34px; height : 34px; background : #ffd84a; animation-delay : 0.3s; }
    .idol-sparkle.s5{ bottom : -4px;  right : -24px; width : 20px; height : 20px; animation-delay : 1.2s; }

    @keyframes idol-twinkle{
        from { transform : scale(0.55) rotate(0deg);  opacity : 0.35; }
        to   { transform : scale(1.1)  rotate(20deg); opacity : 1; }
    }

    .idol-info{
        display : flex;
        flex-direction : column;
        align-items : flex-start;
    }

    .idol-no{
        display : inline-block;
        padding : 3px 16px;
        border : 2.5px solid var(--ink);
        border-radius : 999px;
        background : var(--c-soft);
        font-family : 'Jua', sans-serif;
        font-size : 1rem;
    }

    .idol-name{
        margin : 14px 0 22px;
        font-family : 'Jua', sans-serif;
        font-size : 3.2rem;
        font-weight : 400;
        line-height : 1.25;
        letter-spacing : 0;
        text-transform : none;
        word-break : keep-all;
    }

    .idol-name span{
        padding : 0 8px;
        background : linear-gradient(transparent 58%, var(--c-mid) 58%);
        -webkit-box-decoration-break : clone;
        box-decoration-break : clone;
    }

    .idol-intro{
        flex : 1;
        align-self : stretch;
        min-height : 150px;
        padding : 20px 22px;
        border : 2.5px dashed var(--c);
        border-radius : 18px;
        background : var(--c-soft);
        font-size : 1.02rem;
        line-height : 1.85;
        white-space : pre-line;     
        word-break : break-word;
    }

    /* ---------- 상세 이미지 ---------- */
    .idol-sub{
        margin : 52px 0 30px;
        font-family : 'Jua', sans-serif;
        font-size : 1.6rem;
        font-weight : 400;
        letter-spacing : 0;
        text-transform : none;
        text-align : center;
    }

    .idol-photos{
        display : flex;
        flex-wrap : wrap;
        justify-content : center;
        gap : 34px;
    }

    .idol-photo{
        position : relative;
        width : calc((100% - 68px) / 3);   /* 한 줄에 3장 (간격 34px 두 번) */
        margin : 0;
        transition : transform 0.2s;
    }

    .idol-photo:nth-child(odd) { transform : rotate(-2.2deg); }
    .idol-photo:nth-child(even){ transform : rotate(1.8deg); }
    .idol-photo:hover{ transform : rotate(0deg) translateY(-6px); }

    .idol-photo::before{
        content : '';
        position : absolute;
        top : -13px;
        left : 50%;
        z-index : 1;
        width : 92px;
        height : 26px;
        background : var(--c-mid);
        opacity : 0.9;
        transform : translateX(-50%) rotate(-3deg);
    }

    .idol-photo figcaption{
        margin-top : 14px;
        font-family : 'Jua', sans-serif;
        font-size : 1.05rem;
        text-align : center;
    }

    /* ---------- 목록 버튼 ---------- */
    .idol-bottom{
        margin-top : 48px;
        text-align : center;
    }

    .idol-back{
        display : inline-block;
        padding : 10px 40px;
        border : 3px solid var(--ink);
        border-radius : 999px;
        background : #fff;
        box-shadow : 5px 5px 0 var(--c);
        color : var(--ink);
        font-family : 'Jua', sans-serif;
        font-size : 1.15rem;
        text-decoration : none;
        transition : transform 0.1s, box-shadow 0.1s;
    }

    .idol-back:hover{
        transform : translate(3px, 3px);
        box-shadow : 2px 2px 0 var(--c);
        color : var(--ink);
        text-decoration : none;
    }

    @media (max-width : 768px){
        .idol-sheet{ padding : 24px 18px; }
        .idol-main{ grid-template-columns : 1fr; gap : 30px; }
        .idol-hero{ max-width : 300px; margin : 0 auto; }
        .idol-name{ font-size : 2.3rem; }
        .idol-photos{ gap : 26px 20px; }
        .idol-photo{ width : calc((100% - 20px) / 2); }
    }

    @media (prefers-reduced-motion : reduce){
        .idol-sparkle{ animation : none; }
        .idol-hero .idol-card::after{ display : none; }
        .idol-photo, .idol-back{ transition : none; }
    }
</style>
</head>
<body>
<br/><br/>
    <jsp:include page="../include/header.jsp" />

    <div class="outer">

        <div class="idol-detail" style="--c:${ board.themeColor };">
            <div class="idol-sheet">

                <div class="idol-main">

                    <div class="idol-hero">
                        <div class="idol-card">
                            <img src="${ board.files.get(0).filePath }/${ board.files.get(0).changeName }" alt="대표 이미지">
                        </div>
                        <span class="idol-sparkle s1"></span>
                        <span class="idol-sparkle s2"></span>
                        <span class="idol-sparkle s3"></span>
                        <span class="idol-sparkle s4"></span>
                        <span class="idol-sparkle s5"></span>
                    </div>

                    <div class="idol-info">
                        <span class="idol-no">No. ${ board.boardNo }</span>
                        <h1 class="idol-name"><span>${ board.idolName }</span></h1>
                        <div class="idol-intro">${ board.description }</div>
                    </div>

                </div>

				<c:if test="${ board.files.size() > 1 }">
	                <h2 class="idol-sub">상세 이미지</h2>
	
	                <div class="idol-photos">
						
						<c:forEach var="file" items="${ board.files }" begin="1" varStatus="s">
		                    <figure class="idol-photo">
		                        <div class="idol-card">
		                            <img src="${ file.filePath }/${ file.changeName }" alt="상세 이미지">
		                        </div>
		                        <figcaption>${ s.count }번</figcaption>
		                    </figure>
						</c:forEach>
	
	                </div>
				</c:if>

                <div class="idol-bottom">
                    <a class="idol-back" href="게시글목록매핑값">목록</a>
                </div>

            </div>
        </div>

    </div>

    <jsp:include page="../include/footer.jsp" />
</body>
</html>
    