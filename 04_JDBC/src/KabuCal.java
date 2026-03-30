import java.util.Scanner;

public class KabuCal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// 주가 , 상승률, 하락률, 결과적으로 기준 주가 대비 몇퍼센트 손해인지(risk)
		double rate = 0;
		double price = 0;
		double upRate = 0;
		double downRate = 0;
		System.out.println("이틀전의 주가를 입력");
		price = sc.nextDouble();
		System.out.println("어제 몇% 하락했나요");
		downRate = sc.nextDouble() / 100;
		System.out.println("오늘 몇 % 상승했나요");
		upRate = sc.nextDouble() / 100;

		double afterPrice = (price * (1 - downRate));

		double recoverRate = ((price / afterPrice) * 100) - 100;
		double lost = price - (price * (1 - downRate) * (1 + upRate));
		double riskRate = (lost / price) * 100;

		int choose = 0;
		System.out.println("1.손해액의 확인 2.회복하려면 몇 % 상승해야하는가..");
		choose = sc.nextInt();
		if (choose == 1) {
			System.out.printf("당신의 손해는 %.2f%% 입니다\n", riskRate);
			System.out.println("당신의 손해액은" + lost + "입니다");
			System.out.println("오늘의 손해액" + lost + "원");

		} else if (choose == 2) {
			System.out.printf("회복하려면,,, %.2f%% 의 상승이 필요해요....\n", recoverRate);

//			System.out.println("회복하려면,,,," + recoverRate + "%의 상승이 필요해요,,");
		}
	}

}
