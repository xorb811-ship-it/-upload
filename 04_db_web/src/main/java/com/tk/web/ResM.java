package com.tk.web;

import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ResM {


    public static void showAllRes(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = DBManager.connect();
            String sql = "select * from restaurant_test";
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            ResVO resVO = null;
            ArrayList<ResVO> restaurants = new ArrayList<>();
            while (rs.next()) {
                resVO = new ResVO();
                resVO.setNo(rs.getInt("r_no"));
                resVO.setName(rs.getString("r_name"));
                resVO.setPlace(rs.getString("r_place"));
                resVO.setImg(rs.getString("r_img"));
                restaurants.add(resVO);
            }
            request.setAttribute("restaurants", restaurants);


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, rs);
        }


    }

    public static void addRes(HttpServletRequest request) {
        //1. 값 받기 혹은 디비
        String savePath = request.getSession().getServletContext().getRealPath("upload");
        Connection con = null;
        PreparedStatement ps = null;
        try {

            MultipartRequest mr = new MultipartRequest(request, savePath, 1024 * 1024 * 20, "utf-8", new DefaultFileRenamePolicy());
            con = DBManager.connect();
            String sql = "insert into restaurant_test values(restaurant_test_seq.nextval,?,?,?)";
            ps = con.prepareStatement(sql);
            String name = mr.getParameter("name");
            String place = mr.getParameter("place");
            String img = mr.getFilesystemName("img");
            if (img == null) {
                img = "default";
            }
            ps.setString(1, name);
            ps.setString(2, place);
            ps.setString(3, img);
            if (ps.executeUpdate() == 1) {
                System.out.println("success");
            }


        } catch (IOException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBManager.close(con, ps, null);
        }


    }


    public static void delRes(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBManager.connect();
            String sql = "delete from restaurant_test where r_no=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, request.getParameter("no"));
            if (ps.executeUpdate() == 1) {
                System.out.println("delete success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, null);
        }


    }

    public static void upResName(HttpServletRequest request) {

        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBManager.connect();
            String sql = "update restaurant_test set r_name=? where r_no=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, request.getParameter("n"));
            ps.setString(2, request.getParameter("pk"));

            if (ps.executeUpdate() == 1) {
                System.out.println("update success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, null);
        }


    }
}
