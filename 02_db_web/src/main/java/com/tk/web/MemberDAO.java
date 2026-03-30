package com.tk.web;

import javax.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDAO {
    public static void getAllMember(HttpServletRequest request) {
        //1 값받기 혹은 db셋팅

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select * from member_test";
        try {
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            int no, age;
            String name;
            MemberDTO memberDTO;
            ArrayList<MemberDTO> members = new ArrayList<>();
            while (rs.next()) {
                no = rs.getInt(1);
                name = rs.getString(2);
                age = rs.getInt(3);
                memberDTO = new MemberDTO(no, name, age);
                members.add(memberDTO);
            }
            System.out.println(members);
            request.setAttribute("members", members);


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(conn, pstmt, rs);
        }


    }

    public static void addMember(HttpServletRequest request) throws UnsupportedEncodingException {
        request.setCharacterEncoding("utf-8");
        String name = request.getParameter("n");
        int age = Integer.parseInt(request.getParameter("a"));


        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "insert into member_test values(member_test_seq.nextval,?,?)";
        try {
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            if (pstmt.executeUpdate() == 1) {
                System.out.println(name + " has been added successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(conn, pstmt, null);
        }


    }

    public static void delMember(HttpServletRequest request) throws UnsupportedEncodingException {
        // 값받기,혹은 db
        request.setCharacterEncoding("utf-8");
        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "delete from member_test where m_no=?";
        String no = request.getParameter("num");
        try {
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, no);

            if (pstmt.executeUpdate() == 1) {
                System.out.println(no + " has been deleted successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(conn, pstmt, null);
        }


    }

    public static void updateMemberName(HttpServletRequest request) throws UnsupportedEncodingException {
        // 값받기 , db
        request.setCharacterEncoding("utf-8");
        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "update member_test set m_name=? where m_no=?";
        String no = request.getParameter("num");
        String name = request.getParameter("name");

        try {
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, no);

            if (pstmt.executeUpdate() == 1) {
                System.out.println(name + " has been updated successfully");
            }


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(conn, pstmt, null);
        }

    }
}
