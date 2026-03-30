package com.tk.sc;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class Model {

//parameter - View 에서 만든값 (html,jsp,get요청 만든 문자열, form -> input name
    //String, String[] _chkbox - req에 실려서 전송
    // 값을 읽을때 : java에서는 request.getParameter("이름")
    // 값 읽을 때 : El로 쓰고 싶을 때 , ${param.이름}

//attribute - java(주로 model.java)에서 만든 값
    // 결국 이녀석은 object
    //req에 실려서 전송
    // 값을 읽을때 : java에서는 request.Attribute("이름")
    // 값 읽을 때 : ${이름}


    public static void printSC(HttpServletRequest request) {
        /*
            session.attr - java(Model , C) < 서버--클라이언트 연결상테에 따라 변화
             자료형 : object  / 시간제한은 기본 30분

             -값 읽을 때
               java : request.getSession().getAttribute("이름")
               EL   : ${이름} , ${sessionScope.이름}

        */

       //HttpSession hs = request.getSession();
      Object session = request.getSession().getAttribute("c");
        System.out.println(session);

        /*
        * cookie - java에서 만든 값
            값 읽을 떄
            EL : ${cookie.쿠키이름.value}
            java :
        *
        * */
        Cookie[] cookies= request.getCookies();
        for (Cookie cookie : cookies) {
            System.out.println(cookie.getName());
            if(cookie.getName().equals("d")){
                System.out.println(cookie.getValue());
            }
        }


    }
    public static void make(HttpServletRequest request, HttpServletResponse response) {
        String bbb = "zzzz";
        request.setAttribute("b", bbb);
        request.getParameter("a");

           //param, attr
        //param 과 attr 은 특성 상 third 페이지에서 못씀.

        //session, cookie
        String ccc = "세션~~~!";
       HttpSession hs =  request.getSession();
       hs.setAttribute("c", ccc);
       hs.setMaxInactiveInterval(10); // 10초 의믜

        //서버와 클라이언트 연결상태 (접속한거)
        // 연결만 살아있으면 이 사이트 어디에서든 사용가능
        // 연결 끊어지면 못씀(접속 종료 / 브라우저 다 닫은거 )
        //세션 유지시간 (기본 30분)
        //유지시간 이내에 '요청'등이 일어나지 않으면 죽음
        // 시간내에 '요청' 등 작업을 하면 갱신됨 (유지시간 초기화)



        //cookie
            // 이 친구는 사용자 컴퓨터에 파일로 저장됨
            // 브라우저를 꺼도 , 접속을 끊어도, 컴퓨터 재부팅을 해도 살아있음!
            // 시간제한 걸 수 있음.

        String ddd = "쿠키";
        Cookie coo = new Cookie("d",ddd);
        coo.setMaxAge(5*60);

        response.addCookie(coo);




    }
}
