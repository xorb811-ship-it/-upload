import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SelectMain4 {

	public static void main(String[] args) throws SQLException {
		// 나이조
		// 1. 이상 , 2. 이상

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		Scanner sc = new Scanner(System.in);

		try {

			String url = "jdbc:oracle:thin:@192.168.0.57:1521:XE";
			con = DriverManager.getConnection(url, "c##tg1004", "tg1004");
			System.out.println("connect!!");
			String sql = "select * from student_db where s_age";
			String sql2 = "select * from student_db where";

			System.out.println("조회할 나이를 입력해주세요");
			System.out.println("1.이상 2.이하");
			int choose = sc.nextInt();

			System.out.println("나이를 입력하세요");
			if (choose == 1) {
				st = con.prepareStatement(sql);
				sql += ">= ?";

			} else if (choose == 2) {
				st = con.prepareStatement(sql2);
				sql += "<= ?";
			}
			st.setInt(1, sc.nextInt());

			rs = st.executeQuery();

			while (rs.next()) {
				System.out.println(rs.getInt(1));
				System.out.println(rs.getString("s_name"));

			}

		} catch (Exception e) {
		} finally {
			rs.close();
			st.close();
			con.close();
		}

	}

}