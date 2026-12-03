<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
	/* 미리보기는 고른 사진이 잘리지 않게 contain */
	#insert-form img{
		object-fit : contain;
		background : #f3f6fa;
		border-radius : 12px;
	}

	/* 대표이미지 테두리 = 대표컬러 (색을 고르면 바로 바뀜) */
	#title-img{
		border : 4px solid #ff8fc7;
	}

	#member-color{
		width : 80px;
		height : 40px;
		padding : 3px;
	}
</style>
</head>
<body>

    <jsp:include page="../include/header.jsp" />

    <div class="outer">

        <h2 align="center">사진게시글 작성하기</h2>
        <br><br>

        <form action="http://127.0.0.1:8000/kh/insert.cene"
            enctype="multipart/form-data"
            method="post" id="insert-form" style="width:800px;margin:auto;">

            <div class="form-group">
                <label for="usr">멤버 이름</label>
                <input type="text" class="form-control" id="usr" name="boardTitle">
            </div>

            <div class="form-group">
                <label for="comment">소개</label>
                <textarea class="form-control" name="boardContent" rows="15" id="comment" style="resize:none;"></textarea>
            </div>

            <!-- type="color"는 고른 색을 #ff8fc7 같은 7글자 문자열로 보냄 -->
            <div class="form-group">
                <label for="member-color">대표컬러</label>
                <input type="color" class="form-control" id="member-color" name="themeColor"
                       value="#ff8fc7" list="color-list"
                       oninput="document.getElementById('title-img').style.borderColor = this.value;">
                <datalist id="color-list">
                    <option value="#ff8fc7"></option>
                    <option value="#f0483e"></option>
                    <option value="#ff9f43"></option>
                    <option value="#ffd93d"></option>
                    <option value="#5ecb7b"></option>
                    <option value="#6ec6ff"></option>
                    <option value="#3d7dff"></option>
                    <option value="#a66bff"></option>
                </datalist>
            </div>

            <div class="form-group" align="center" >
                <label>대표이미지</label><br>
                <img width="210" id="title-img" height="280" src="https://kh-academy.co.kr/resources/images/main/logo.svg" alt="대표이미지">
            </div>
            <div class="form-group" align="center" style="display:inline-block; margin-left:110px;">
                <label>상세이미지-1</label><br>
                <img width="180" id="sub-img1" height="240" src="https://kh-academy.co.kr/resources/images/main/logo.svg" alt="상세이미지1">
            </div>
            <div class="form-group" align="center" style="display:inline-block; margin-left:19px;">
                <label>상세이미지-2</label><br>
                <img width="180" id="sub-img2" height="240" src="https://kh-academy.co.kr/resources/images/main/logo.svg" alt="상세이미지2">
            </div>
            <div class="form-group" align="center" style="display:inline-block; margin-left:19px;">
                <label>상세이미지-3</label><br>
                <img width="180" id="sub-img3" height="240" src="https://kh-academy.co.kr/resources/images/main/logo.svg" alt="상세이미지3">
            </div>

            <div id="file-area">
                <input type="file" name="file1" id="file1" required onchange="loadImg(this, 1);" >
                <input type="file" name="file2" id="file2" onchange="loadImg(this, 2);" >
                <input type="file" name="file3" id="file3" onchange="loadImg(this, 3);" >
                <input type="file" name="file4" id="file4" onchange="loadImg(this, 4);" >
            </div>
            
            <script>
            	$(function(){
            		$("#file-area").hide();
            		
            		$('#title-img').click(() => {
            			$("#file1").click();
            		});
            		
            		$('#sub-img1').click(() => {
            			$("#file2").click();
            		});
            		
            		$('#sub-img2').click(() => {
            			$("#file3").click();
            		});
            		
            		$('#sub-img3').click(() => {
            			$("#file4").click();
            		});
            	});
            </script>
            
            <script>
            	function loadImg(e, num){
            		console.log(num);
            		console.log(e.files); // 파일 내용 출력
            		if(e.files.length === 1){
            			// 파일의 내용을 읽어서 이미지 띄우는 URL
            			// FileReader
            			const reader = new FileReader();
            			
            			// 파일을 읽어서 URL로 만드는 메소드
            			reader.readAsDataURL(e.files[0]);
            			
            			// 파일 읽기가 완료되면 실행할 이벤트 핸들러를 정의
            			reader.onload = function(e){
            				const url = e.target.result;
            				//console.log(url);
            				//document.querySelector("#title-img").src = url;
            				
            				switch(num){
            				case 1 : $('#title-img').attr('src', url); break;
            				case 2 : $('#sub-img1').attr('src', url); break;
            				case 3 : $('#sub-img2').attr('src', url); break;
            				case 4 : $('#sub-img3').attr('src', url); break;
            				}
            			}
            		}
            		
            	}
            </script>


            <div align="center" style="margin-top:20px">
                <button type="submit" class="btn btn-sm btn-info">등록하기</button>
                <button type="button" class="btn btn-sm btn-secondary"
                onclick="">뒤로가기</button>
            </div>

        </form>

    </div>

	<jsp:include page="../include/footer.jsp" />

</body>
</html>
    