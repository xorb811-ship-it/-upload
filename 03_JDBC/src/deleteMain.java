import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class deleteMain {

	public static void main(String[] args) throws SQLException {

		Connection con = null;
		PreparedStatement pstmt = null;
		Scanner sc = new Scanner(System.in);

		try {
			String url = "jdbc:oracle:thin:@192.168.0.57:1521:XE";
			con = DriverManager.getConnection(url, "c##tg1004", "tg1004");
			System.out.println("connect!!");

			String sql = "delete student_db where s_no = ? ";
			pstmt = con.prepareStatement(sql);

			System.out.println("삭제할 no은?");
			int no = sc.nextInt();

			pstmt.setInt(1, no);

//			int row = pstmt.executeUpdate();
			if (pstmt.executeUpdate() == 1) {
				System.out.println("delete success!");
			}

		} catch (Exception e) {
			// TODO: handle exception
		} finally {
			pstmt.close();
			con.close();
		}
	}

}
