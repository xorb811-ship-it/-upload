import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DBMain3_insert {
	public static void main(String[] args) throws SQLException {
		// snack 과자 추가 하기
		// db =>껍 3종 rs x

		Scanner sc = new Scanner(System.in);

		Connection con = null;
		PreparedStatement st = null;

		while (true) {

			System.out.println("1: 추가하기, 2 종료");
			int select = sc.nextInt();
			if (select == 2) {
				break;
			}
			System.out.println("과자명 : ");
			String name = sc.next();
			System.out.println("가격 : ");
			int price = sc.nextInt();
			System.out.println("무게 : ");
			double weight = sc.nextDouble();
			System.out.println("회사명 : ");
			String com = sc.next();

			String url = "jdbc:oracle:thin:@192.168.0.57:1521:XE";
			try {

				con = DriverManager.getConnection(url, "c##tg1004", "tg1004");
				String sql = "insert into snack values(snack_seq.nextval,?,?,?,?,sysdate)";
				st = con.prepareStatement(sql);

				st.setString(1, name);
				st.setString(2, com);
				st.setDouble(3, weight);
				st.setInt(4, price);
				System.out.println(sql);
				int row = st.executeUpdate();
				if (row == 1) {
					System.out.println("regi good!");
				}

			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				st.close();
				con.close();
			}

		}
	}
}
