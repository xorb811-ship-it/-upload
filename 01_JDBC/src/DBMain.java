import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBMain {
	public static void main(String[] args) {
		// db -> snack
		// java 로 뽑아내기
		// 껍데기 3개 con, st, rs
		String url = "jdbc:oracle:thin:@192.168.0.57:1521:XE";

		try {
			Connection con = (Connection) DriverManager.getConnection(url, "c##tg1004", "tg1004");
			System.out.println("연결 성공!");

			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("select * from snack");
//			rs.next();
//			System.out.println(rs.getString("s_name"));
//			System.out.println(rs.getInt(5));

			while (rs.next()) {
				int no = rs.getInt(1);
				int price = rs.getInt(5);
				String name = rs.getString("s_name");
				System.out.printf("%d] %s %d\n", no, name, price);
//				System.out.println("------------------------");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}
