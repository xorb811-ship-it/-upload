package com.tk.el;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;

public class M {
    public static void calc(HttpServletRequest request) {

        String name = request.getParameter("n");
        double mid = Double.parseDouble(request.getParameter("m"));
        double last = Double.parseDouble(request.getParameter("f"));
        System.out.println(name);
        System.out.println(mid);
        System.out.println(last);

        double avg = (mid + last) / 2;

        String grade = "F";
        if (avg >= 90) {
            grade = "A";
        } else if (avg >= 80) {
            grade = "B";
        } else if (avg >= 70) {
            grade = "C";
        }

        Student s1 = new Student();
        s1.setName(name);
        s1.setMid(mid);
        s1.setLast(last);
        s1.setAvg(avg);
        s1.setGrade(grade);

        System.out.println(s1);
        request.setAttribute("s1", s1);

        request.setAttribute("a", "asdasd");
        request.setAttribute("b", 39);
        int[] ar = {3,6,9};
        request.setAttribute("c", ar);

        Student[] ss = new Student[2];
        ss[0] = s1;
        Student s2 = new Student();
        s2.setName("hongKillDong");
        s2.setMid(90);
        s2.setLast(100);
        s2.setAvg((90+100)/2);
        s2.setGrade("A");
        ss[1] = s2;

        request.setAttribute("ss", ss);

        ArrayList<Student> students = new ArrayList<>();
        students.add(s1);
        students.add(ss[0]);
        students.add(ss[1]);
        students.add(new Student("s2", 60, 70, 65 , "a"));
        request.setAttribute("sss", students);



    }
}
