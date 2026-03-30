package com.tk.board.review;

import com.tk.board.main.DBManager;
import com.tk.board.movie.MovieDTO;

import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

public class ReviewDAO {
    public static final ReviewDAO RDAO = new ReviewDAO();
    public Connection con = null;

    private ReviewDAO() {
        try {
            con = DBManager.connect();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public ArrayList<ReviewVO> showAllReview(HttpServletRequest request) {
//        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String sql = "select * from review_test order by r_date";

        try {
//            con = DBManager.connect();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            ArrayList<ReviewVO> reviewVO = new ArrayList<>();
            ReviewVO rv = null;
            while (rs.next()) {
                int no = rs.getInt("r_no");
                String title = rs.getString("r_title");
                String txt = rs.getString("r_txt");
                Date date = rs.getDate("r_date");
                rv = new ReviewVO();
                rv.setNo(no);
                rv.setTitle(title);
                rv.setTxt(txt);
                rv.setDate(date);
                reviewVO.add(rv);
            }
            return reviewVO;
//            request.setAttribute("reviewVO", reviewVO);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, rs);
        }
        return null;
    }

    public void addReview(HttpServletRequest request) {
//        Connection con = null;
        PreparedStatement ps = null;
        String sql = "insert into review_test values(review_test_seq.nextval,?,?,sysdate)";

        try {

//            con = DBManager.connect();
            ps = con.prepareStatement(sql);
            request.setCharacterEncoding("UTF-8");
            ps.setString(1, request.getParameter("title"));
            ps.setString(2, request.getParameter("txt"));
            if (ps.executeUpdate() == 1) {
                System.out.println("add success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, null);
        }
    }


    public void getReview(HttpServletRequest request) {
//        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String sql = "select * from review_test where r_no = ?";

        try {
//            con = DBManager.connect();
            ps = con.prepareStatement(sql);
            ps.setString(1, request.getParameter("pk"));
            rs = ps.executeQuery();
            ReviewVO rv = null;
            if (rs.next()) {
                int no = rs.getInt("r_no");
                String title = rs.getString("r_title");
                String txt = rs.getString("r_txt");
                Date date = rs.getDate("r_date");
                rv = new ReviewVO();
                rv.setNo(no);
                rv.setTitle(title);
                rv.setTxt(txt);
                rv.setDate(date);
            }
            request.setAttribute("review", rv);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, rs);
        }


    }

    public void updateReview(HttpServletRequest request) {
//        Connection con = null;
        PreparedStatement ps = null;
        String sql = "update review_test set r_title=?,r_txt=?,r_date=sysdate where r_no=?";

        try {
//            con = DBManager.connect();
            ps = con.prepareStatement(sql);
            request.setCharacterEncoding("UTF-8");
            ps.setString(1, request.getParameter("title"));
            ps.setString(2, request.getParameter("txt"));
            ps.setString(3, request.getParameter("no"));
            if (ps.executeUpdate() == 1) {
                System.out.println("update success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, null);
        }


    }

    public void deleteReview(HttpServletRequest request) {
//        Connection con = null;
        PreparedStatement ps = null;
        String sql = "delete from review_test where r_no=?";

        try {
//            con = DBManager.connect();
            ps = con.prepareStatement(sql);
            request.setCharacterEncoding("UTF-8");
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


    public void paging(int pageNum, HttpServletRequest request) {
        request.setAttribute("currentPage", pageNum);
        ArrayList<ReviewVO> reviews = showAllReview(request);
        int total = reviews.size();
        int cnt =4;

        //페이지수
        int totalPage = (int) Math.ceil((double) total / cnt);
        request.setAttribute("totalPage", totalPage);

        int start = total - (cnt * ( pageNum- 1));
        int end = (pageNum == totalPage) ? -1 : start - (cnt + 1);

        ArrayList<ReviewVO> items = new ArrayList<>();

        for (int i = start-1 ; i > end; i--) {
            items.add(reviews.get(i));
        }
        request.setAttribute("reviews", items);


    }
}
