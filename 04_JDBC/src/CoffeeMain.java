import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class CoffeeMain {

	public static void main(String[] args) throws SQLException {
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {

			// 등록 수정 삭제
			String url = "jdbc:oracle:thin:@192.168.0.57:1521:XE";
			con = DriverManager.getConnection(url, "c##tg1004", "tg1004");
			System.out.println("connect!!");

			Scanner sc = new Scanner(System.in);
			String selSql = "select * from coffee_test";
			String regSql = "insert into coffee_test values(coffee_test_seq.nextval, ?,?,?)";
			String updateSql = "update coffee_test set c_name = ? where c_no = ?";
			String deleteSql = "delete coffee_test where c_no = ? ";

			pstmt = con.prepareStatement(selSql);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				System.out.println(rs.getString(1));
				System.out.println(rs.getString(2));
				System.out.println(rs.getString(3));
			}
			System.out.println("---------------");

			System.out.println("1. 등록 2. 수정 3. 삭제");
			int choose = sc.nextInt();
			if (choose == 1) {
				pstmt = con.prepareStatement(regSql);
				System.out.println("커피명 :");
				pstmt.setString(1, sc.next());
				System.out.println("가격 :");
				pstmt.setInt(2, sc.nextInt());
				System.out.println("원산지 :");
				pstmt.setString(3, sc.next());
				if (pstmt.executeUpdate() == 1) {
					System.out.println("등록완료!");
				}
			} else if (choose == 2) {
				pstmt = con.prepareStatement(updateSql);
				System.out.println("수정하고 싶은 커피 pk입력하세요");
				pstmt.setInt(2, sc.nextInt());
				System.out.println("이름을 입력하세요");
				pstmt.setString(1, sc.next());
				if (pstmt.executeUpdate() == 1) {
					System.out.println("수정완료!");
				}
			} else if (choose == 3) {
				pstmt = con.prepareStatement(deleteSql);
				System.out.println("삭제할 커피의 pk를 입력하세요");
				pstmt.setInt(1, sc.nextInt());
				if (pstmt.executeUpdate() == 1) {
					System.out.println("삭제완료!");
				}
			}

		} catch (Exception e) {
			// TODO: handle exception
		} finally {
			rs.close();
			pstmt.close();
			con.close();
		}

	}

}
