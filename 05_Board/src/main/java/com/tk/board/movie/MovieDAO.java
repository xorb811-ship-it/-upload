package com.tk.board.movie;

import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;
import com.tk.board.main.DBManager;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MovieDAO {

    public static final MovieDAO MDAO = new MovieDAO();

    private MovieDAO() {

    }

    private ArrayList<MovieDTO> movies ;


    public void selectAllMovie(HttpServletRequest request) {
        //1. 값 받기,  혹은 db 셋팅

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = DBManager.connect();
            String sql = "select * from movie_test";
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            MovieDTO dto = null;
            movies = new ArrayList<>();
            while (rs.next()) {
                dto = new MovieDTO();
                dto.setNo(rs.getInt("m_no"));
                dto.setTitle(rs.getString("m_tilte"));
                dto.setActor(rs.getString("m_actor"));
                dto.setImg(rs.getString("m_img"));
                dto.setStory(rs.getString("m_story"));
                movies.add(dto);
            }
            System.out.println(movies);
            request.setAttribute("movies", movies);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, rs);
        }


    }

    public void addMovie(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBManager.connect();
            String sql = "insert into movie_test values(movie_test_seq.nextval,?,?,?,?)";
            ps = con.prepareStatement(sql);
//            String path = request.getServletContext().getRealPath("/movieFile");
            String path = "/Users/tk/dbws_intellij/upload/movieFile";
            MultipartRequest mr = new MultipartRequest(request, path, 1024 * 1024 * 20, "utf-8", new DefaultFileRenamePolicy());
            String title = mr.getParameter("title");
            String actor = mr.getParameter("actor");
            String story = mr.getParameter("story");
            String fileName = mr.getFilesystemName("file");
            System.out.println(title);
            System.out.println(actor);
            System.out.println(story);
            System.out.println(fileName);
            ps.setString(1, title);
            ps.setString(2, actor);
            ps.setString(3, fileName);
            ps.setString(4, story);
            if (ps.executeUpdate() == 1) {
                System.out.println("add success!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, null);
        }
    }

    public void delMovie(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBManager.connect();
            String sql = "delete from movie_test where m_no = ?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(request.getParameter("no")));
            if (ps.executeUpdate() == 1) {
                System.out.println("delete success!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, null);
        }

    }

    public void getMovie(HttpServletRequest request) {

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = DBManager.connect();
            String sql = "select * from movie_test where m_no = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, request.getParameter("no"));
            rs = ps.executeQuery();
            MovieDTO dto = null;
            if (rs.next()) {
                dto = new MovieDTO();
                dto.setNo(rs.getInt("m_no"));
                dto.setTitle(rs.getString("m_tilte"));
                dto.setActor(rs.getString("m_actor"));
                dto.setImg(rs.getString("m_img"));
                dto.setStory(rs.getString("m_story"));
            }
            System.out.println(dto);
            request.setAttribute("movie", dto);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, rs);
        }
    }

    public void updateMovie(HttpServletRequest request) throws UnsupportedEncodingException {
        request.setCharacterEncoding("UTF-8");
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBManager.connect();
            String sql = "update movie_test set m_tilte=?, m_actor=?, m_story=? where m_no = ?";
            ps = con.prepareStatement(sql);

            String title = request.getParameter("title");
            String actor = request.getParameter("actor");
            String story = request.getParameter("story");
            String no = request.getParameter("no");
            story = story.replaceAll("\r\n", "<br>");
            System.out.println(title);
            System.out.println(actor);
            System.out.println(story);
            System.out.println(no);

            ps.setString(1, title);
            ps.setString(2, actor);
            ps.setString(3, story);
            ps.setString(4, no);

            if (ps.executeUpdate() == 1) {
                System.out.println("update success!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, null);
        }
    }

    public void updateMovie2(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBManager.connect();
            String sql = "update movie_test set m_tilte=?, m_actor=?, m_story=?, m_img=? where m_no = ?";
            ps = con.prepareStatement(sql);
//            String path = request.getServletContext().getRealPath("/movieFile");
            String path = "/Users/tk/dbws_intellij/upload/movieFile";
            MultipartRequest mr = new MultipartRequest(request, path, 1024 * 1024 * 20, "utf-8", new DefaultFileRenamePolicy());
            String title = mr.getParameter("title");
            String actor = mr.getParameter("actor");
            String story = mr.getParameter("story");
            String newImg = mr.getFilesystemName("newImg");
            String oldImg = mr.getParameter("oldImg");
            String no =mr.getParameter("no");
            String img = newImg;
            if(newImg == null){
                img = oldImg;
            }


            System.out.println(title);
            System.out.println(actor);
            System.out.println(story);
            System.out.println(img);
            ps.setString(1, title);
            ps.setString(2, actor);
            ps.setString(3, story);
            ps.setString(4, img);
            ps.setString(5, no);

            request.setAttribute("noo", no);


            if (ps.executeUpdate() == 1) {
                System.out.println("edit success!");
                if(newImg != null){
                    File f = new File(path + "/" + oldImg);
                    f.delete();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, null);
        }

    }




    public void paging(int pageNum, HttpServletRequest request) {
        request.setAttribute("currentPage", pageNum);

        System.out.println("test"+ movies.size());
        int total = movies.size();
        int cnt =3;

        //페이지수
        int totalPage = (int) Math.ceil((double) total / cnt);
        request.setAttribute("totalPage", totalPage);

        int start = total - (cnt * ( pageNum- 1));
        int end = (pageNum == totalPage) ? -1 : start - (cnt + 1);

        ArrayList<MovieDTO> items = new ArrayList<>();

        for (int i = start-1 ; i > end; i--) {
            items.add(movies.get(i));
        }
    request.setAttribute("movies", items);


    }

}
