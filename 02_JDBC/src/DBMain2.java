import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBMain2 {

	public static void main(String[] args) {
		// 3종 select
		String url = "jdbc:oracle:thin:@192.168.0.57:1521:XE";
		Connection con = null;
		Statement st = null;
		ResultSet rs = null;

		try {
			con = (Connection) DriverManager.getConnection(url, "c##tg1004", "tg1004");
			System.out.println("연결 성공!");

			st = con.createStatement();
			rs = st.executeQuery("select * from db_test");

			while (rs.next()) {
				int no = rs.getInt(1);
				String name = rs.getString("d_name");
				int age = rs.getInt(3);
				System.out.printf("%d] %s ---- %d\n", no, name, age);
				System.out.println("------------------------");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				rs.close();
				st.close();
				con.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

}
