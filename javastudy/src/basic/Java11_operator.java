package basic;

import java.util.Scanner;

public class Java11_operator {

	public static void main(String[] args) {
		// 비교 연산자
		// 나이 : 20
		// 성인여부 : true
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("age : ");
		int age = sc.nextInt();
		
		boolean result = age >=20;
		System.out.println("성인여부 : "+result);
		System.out.println();
		
		System.out.print("시험점수 입력 : ");
		int score = sc.nextInt();
		
		boolean ispass = score >= 60;
		System.out.println("합격여부 : "+ispass);
		System.out.println();
		
		System.out.print("현재 내돈 : ");
		int balance = sc.nextInt();
		System.out.print("물건 가격 : ");
		int price = sc.nextInt();
		
		boolean cnaBuy = balance >= price;
		System.out.println("구매가능여부 : "+cnaBuy);
		System.out.println();
		
		int pass = 1234;
		
		System.out.print("숫자 패스워드 : ");
		int pw = sc.nextInt(); // 문자열을 입력하면 예외(Exception)가 발생된다.
		
		boolean pwResult = pass == pw; // 숫자 비교 ==
		System.out.println("비밀번호 일치 여부 : "+pwResult);
		
		
		String pw1 = "1234";
		System.out.print("문자 패스워드 : ");
		String pw2 = sc.next(); // 숫자 1234을 입력하면 문자열 "1234" 로 인식한다
		
		boolean strpass = pw1.equals(pw2); // 문자열이 같은지 비교할 때 equals() 사용.
		System.out.println("비밀번호 일치 여부 : "+strpass);
		
		System.out.println("숫자 a 입력 : ");
		int a = sc.nextInt();
		System.out.println("숫자 b 입력 : ");
		int b = sc.nextInt();
		System.out.println("a > b"+(a>b));
		System.out.println("a > b"+(a<b));
		System.out.println("a > b"+(a>=b));
		System.out.println("a > b"+(a<=b));
		System.out.println("a > b"+(a==b));
		System.out.println("a > b"+(a!=b));
		

		
		
		
		

	}

}
