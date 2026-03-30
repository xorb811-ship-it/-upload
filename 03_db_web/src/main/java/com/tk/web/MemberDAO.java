package com.tk.web;

import javax.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDAO {
    public static ArrayList<MemberDTO> getAllMember() {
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
            return members;


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(conn, pstmt, rs);
        }


        return null;
    }

    public static void addMember(MemberDTO member) throws UnsupportedEncodingException {
        String name = member.getName();
        int age = member.getAge();


//        request.setCharacterEncoding("utf-8");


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

    public static void delMember(MemberDTO member) throws UnsupportedEncodingException {
        // 값받기,혹은 db
//        request.setCharacterEncoding("utf-8");
        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "delete from member_test where m_no=?";
        int no = member.getNo();
        try {
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, no);

            if (pstmt.executeUpdate() == 1) {
                System.out.println(no + " has been deleted successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(conn, pstmt, null);
        }


    }

    public static void updateMemberName(MemberDTO member) throws UnsupportedEncodingException {
        // 값받기 , db
//        request.setCharacterEncoding("utf-8");
        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "update member_test set m_name=? where m_no=?";


        int no = member.getNo();
        String name = member.getName();

        try {
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setInt(2, no);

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
