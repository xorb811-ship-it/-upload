package com.tk.test;

import javax.servlet.http.HttpServletRequest;

public class Model {


    public static void interest(HttpServletRequest request) {
            String a = request.getParameter("age");
            int age = Integer.parseInt(a);
            String name = request.getParameter("name");
            String gender = request.getParameter("gender");
            String[] interests = request.getParameterValues("inter");
            String inter = " ";
        for (int i = 0; i < interests.length; i++) {
                   String ss = interests[i] ;
                   inter =  inter + ss + "/";
            }

//            request.setAttribute("interests", interests);
//            request.setAttribute("name", name);
//            request.setAttribute("gender", gender);
//            request.setAttribute("age", age);

            Information info = new Information();
            info.setGender(gender);
            info.setName(name);
            info.setAge(age);
            info.setInterest(inter);

            request.setAttribute("info", info);

    }
}
