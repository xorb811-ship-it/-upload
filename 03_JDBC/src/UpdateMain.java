import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateMain {

	public static void main(String[] args) throws SQLException {
		// 사람 이름을 입력하면 그 사람의 나이를 수정
		Connection con = null;
		PreparedStatement pstmt = null;
		Scanner sc = new Scanner(System.in);

		try {
			String url = "jdbc:oracle:thin:@192.168.0.57:1521:XE";
			con = DriverManager.getConnection(url, "c##tg1004", "tg1004");
			System.out.println("connect!!");

			String sql = "update student_db set s_age = ? where s_name = ?";
			pstmt = con.prepareStatement(sql);

			System.out.println("나이를 수정할 녀석의 이름은?");
			String name = sc.next();
			System.out.println("몇살로 바꾸시겠습니까?");
			int age = sc.nextInt();

			pstmt.setInt(1, age);
			pstmt.setString(2, name);

//			int row = pstmt.executeUpdate();
			if (pstmt.executeUpdate() == 1) {
				System.out.println("수정 success!");
			} else if (pstmt.executeUpdate() >= 2) {
				System.out.println("수정 완료! (동명이인의 정보가 수정되었습니다");
			}

		} catch (Exception e) {
			// TODO: handle exception
		} finally {
			pstmt.close();
			con.close();
		}

	}

}
