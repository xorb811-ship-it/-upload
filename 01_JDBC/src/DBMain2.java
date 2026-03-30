import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBMain2 {
	public static void main(String[] args) {

		// db =>껍데기 3종
		// interface. con, st, rs

		String url = "jdbc:oracle:thin:@192.168.0.57:1521:XE";
		String sql = "select * from snack";
		try {
			Connection con = DriverManager.getConnection(url, "c##tg1004", "tg1004");
			System.out.println("connect success!");

			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(sql);

			while (rs.next()) {

				System.out.println(rs.getString("s_name"));
				System.out.println(rs.getInt(5));

			}
			;

		}

		catch (SQLException e) {
			e.printStackTrace();
		}

	}

}
