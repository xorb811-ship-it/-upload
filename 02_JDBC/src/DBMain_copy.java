import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DBMain_copy {
	public static void main(String[] args) {

		// db => 3종
		// db_test
		// select (R) < CRUD중
		// insert (C) <creat table 이 아님! / update(U) , delete(D) - rs필요없음
		// 왜요?조회할 결과가 없으니까요.

		// st.excuteQuery() => rs
		// st.excuteUpdata() = ??

		String url = "jdbc:oracle:thin:@192.168.0.57:1521:XE";
		String sql = "insert into db_test values(db_test_seq.nextval, ? , ?)";
		Connection con = null;
		PreparedStatement st = null;
		Scanner sc = new Scanner(System.in);
		try {
			con = DriverManager.getConnection(url, "c##tg1004", "tg1004");
			System.out.println("connect success!!");

			st = con.prepareStatement(sql);

			System.out.println("이름 :");
			String name = sc.next();
			System.out.println("나이 :");
			int age = sc.nextInt();
			// 물음표채우기
			st.setString(1, name);
			st.setInt(2, age);

			int row = st.executeUpdate();

			if (row == 1) {
				System.out.println("regist success!");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// 사용 역순으로 닫아주기.!
			try {
				st.close();
				con.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}
}
