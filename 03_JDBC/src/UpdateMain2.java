import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateMain2 {

	public static void main(String[] args) throws SQLException {
		// 일단 리스트업 !
		// pk을 입력하면 그 사람의 나이를 수정
		// + @ oo님의 나이가 00살로 수정되었습니다

		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		Scanner sc = new Scanner(System.in);

		try {
			String url = "jdbc:oracle:thin:@192.168.0.57:1521:XE";
			con = DriverManager.getConnection(url, "c##tg1004", "tg1004");
			System.out.println("connect!!");

			String selectSql = "select * from student_db order by s_no";
			String sql = "update student_db set s_age = ? where s_no = ?";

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

			pstmt = con.prepareStatement(sql);

			System.out.println("수정할 사람 pk?");
			int no = sc.nextInt();
			System.out.println("몇살로 바꾸시겠습니까?");
			int age = sc.nextInt();

			pstmt.setInt(1, age);
			pstmt.setInt(2, no);

			if (pstmt.executeUpdate() == 1) {
				System.out.println("수정 success!");
				String selectByPk = "select * from student_db where s_no = " + no;
				pstmt = con.prepareStatement(selectByPk);
				rs = pstmt.executeQuery();
				rs.next();

				System.out.printf("%s님의 나이가 %d로 수정되었습니다", rs.getString(2), age);
			}

		} catch (Exception e) {
			// TODO: handle exception
		} finally {
			pstmt.close();
			con.close();
		}

	}

}
