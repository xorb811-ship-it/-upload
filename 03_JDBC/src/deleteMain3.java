import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class deleteMain3 {

	public static void main(String[] args) throws SQLException {
		// 삭제할때 일단 누굴 지울 수 있는지 리스트업(pk) !
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		Scanner sc = new Scanner(System.in);

		try {
			String url = "jdbc:oracle:thin:@192.168.0.57:1521:XE";
			con = DriverManager.getConnection(url, "c##tg1004", "tg1004");
			System.out.println("connect!!");

			String selectSql = "select * from student_db order by s_no";
			String deleteSql = "delete student_db where s_no = ? ";
			pstmt = con.prepareStatement(selectSql);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				int no = rs.getInt(1);
				String name = rs.getString(2);
				int age = rs.getInt(3);
				String addr = rs.getString(4);
				System.out.printf("%d] name: %s age: %d addr: %s\n", no, name, age, addr);
			}
			System.out.println("---------------------");

			pstmt = con.prepareStatement(deleteSql);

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
