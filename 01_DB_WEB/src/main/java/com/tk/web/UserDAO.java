package com.tk.web;

import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class UserDAO {
    public static void showAllPeople(HttpServletRequest request) {
        //1. 값 or db 껍데기 3종.. con,pstmt, rs

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String url = "jdbc:oracle:thin:@10.1.82.127:1521:XE";
        String sql = "select * from name_age_test";


        try {
            con = DBManager.connect();
            System.out.println("connected to database successfully!!");
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            ArrayList<Human> humans = new ArrayList<>();
            while (rs.next()) {
                Human human = new Human(rs.getString("n_name"), rs.getInt("n_age"));
                humans.add(human);
            }
            System.out.println(humans);
            request.setAttribute("humans", humans);


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, rs);
        }


    }

    public static void addPeople(HttpServletRequest request) {
        // 1. 값 or db
        Connection con = null;
        PreparedStatement ps = null;

        try {
            String name = request.getParameter("n");
            String age = request.getParameter("a");

            con = DBManager.connect();
            System.out.println("connected to database successfully!!");
            ps = con.prepareStatement("insert into name_age_test values(?,?)");
            ps.setString(1, name);
            ps.setString(2, age);

            if (ps.executeUpdate() ==1) {
                System.out.println("inserted successfully!");
            }


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, null);
        }

    }
}
