import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class insertMain {

	public static void main(String[] args) throws SQLException {
		Connection con = null;
		PreparedStatement pstmt = null;
		Scanner sc = new Scanner(System.in);

		try {
			String url = "jdbc:oracle:thin:@192.168.0.57:1521:XE";

			con = DriverManager.getConnection(url, "c##tg1004", "tg1004");
			System.out.println("connect!!");

			String sql = "insert into student_db values(student_db_seq.nextval,?,?,?)";
			pstmt = con.prepareStatement(sql);

			System.out.println("name : ");
			String name = sc.next();
			System.out.println("age : ");
			int age = sc.nextInt();
			System.out.println("addr : ");
			String addr = sc.next();

			pstmt.setString(1, name);
			pstmt.setInt(2, age);
			pstmt.setString(3, addr);

//			int row = pstmt.executeUpdate();
			if (pstmt.executeUpdate() == 1) {
				System.out.println("regist success!");
			}

		} catch (Exception e) {
			// TODO: handle exception
		} finally {
			pstmt.close();
			con.close();
		}
	}

}
