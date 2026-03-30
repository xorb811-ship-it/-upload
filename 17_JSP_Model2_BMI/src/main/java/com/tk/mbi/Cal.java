package com.tk.mbi;

import javax.servlet.http.HttpServletRequest;

public class Cal {
    public static void bmi(HttpServletRequest request) {
        String name = request.getParameter("name");
        int weight = Integer.parseInt(request.getParameter("weight"));
        int forheight = Integer.parseInt(request.getParameter("height"));
        double height = (double) forheight /100;
        int age = Integer.parseInt(request.getParameter("age"));
        double forbmi = weight / (height * height);
        String bmi = String.format("%.1f", forbmi);
        String result;

        if (forbmi < 18.5) {
            result = "저체중";
        } else if (forbmi < 23) {
            result = "정상";
        } else if (forbmi < 25) {
            result = "과체중";
        } else if (forbmi < 30) {
            result = "비만 (1단계)";
        } else {
            result = "고도비만";
        }

        Person p1 = new Person(name, weight, height, age, bmi, result);
        request.setAttribute("p1", p1);

        System.out.println(p1.getBmi());


    }
}
