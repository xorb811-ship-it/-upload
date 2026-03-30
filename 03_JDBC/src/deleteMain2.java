import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class deleteMain2 {

	public static void main(String[] args) throws SQLException {
		// 사람이름으로 삭제
		Connection con = null;
		PreparedStatement pstmt = null;
		Scanner sc = new Scanner(System.in);

		try {
			String url = "jdbc:oracle:thin:@192.168.0.57:1521:XE";
			con = DriverManager.getConnection(url, "c##tg1004", "tg1004");
			System.out.println("connect!!");

			String sql = "delete student_db where s_name = ? ";
			pstmt = con.prepareStatement(sql);

			System.out.println("삭제할 사람의 이름은?");
			String name = sc.next();

			pstmt.setString(1, name);

//			int row = pstmt.executeUpdate();
			if (pstmt.executeUpdate() >= 1) {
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
