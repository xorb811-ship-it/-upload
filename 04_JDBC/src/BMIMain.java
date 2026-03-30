import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class BMIMain {

	public static void main(String[] args) throws SQLException {
		// 이름, 키, 체중, bmi , status

		// db구축 , 저장

		// 1.조회(검사이력 조회) 2.검사실시

		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Scanner sc = new Scanner(System.in);

		try {
			String url = "jdbc:oracle:thin:@192.168.0.57:1521:XE";
			con = DriverManager.getConnection(url, "c##tg1004", "tg1004");
			System.out.println("connect!!");

			// sql 모음
			String selSql = "select * from bmi_test order by c_no asc";
			String insertSql = "insert into bmi_test values(bmi_test_seq.nextval , ? ,?,?,?,?)";
			// 1

			System.out.println("1.검사이력 조회  2.검사실시");
			int choose = sc.nextInt();
			if (choose == 1) {
				System.out.println("검사조회");
				pstmt = con.prepareStatement(selSql);
				rs = pstmt.executeQuery();
				while (rs.next()) {
					System.out.println("회원번호 : " + rs.getString(1));
					System.out.println("이름 :" + rs.getString(2));
					System.out.println("키 : " + rs.getString(3));
					System.out.println("몸무게 :" + rs.getString(4));
					System.out.println("BMI :" + rs.getString(5));
					System.out.println("상태 : " + rs.getString(6));
					System.out.println("--------------");

				}

			} else if (choose == 2) {
				System.out.println("검사를 실시");
				System.out.println("이름을 입력해주세요");
				String name = sc.next();
				System.out.println("키를 입력해주세요");
				double height = sc.nextDouble();
				System.out.println("무게를 입력해주세요");
				double weight = sc.nextDouble();
				double bmi = weight / (height * height);
				String status = null;
				if (bmi > 25) {
					status = "비만";
				} else if (bmi > 23) {
					status = "과체중";

				} else if (bmi > 20) {
					status = "정상";
				} else {
					status = "저체중";
				}

				pstmt = con.prepareStatement(insertSql);
				pstmt.setString(1, name);
				pstmt.setDouble(2, height);
				pstmt.setDouble(3, weight);
				pstmt.setDouble(4, bmi);
				pstmt.setString(5, status);
				if (pstmt.executeUpdate() == 1) {
					System.out.println("당신의 bmi는 :" + bmi);
					System.out.println("검사 후 저장완료 했습니다");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			rs.close();
			pstmt.close();
			con.close();
		}

	}

}
