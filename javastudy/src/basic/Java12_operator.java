package basic;

import java.util.Scanner;

public class Java12_operator {

	public static void main(String[] args) {
		// 논리연산자
		// !(not), &&(and), ||(or)
		
		Scanner sc = new Scanner(System.in);
		
		// 놀이기구 탑승 조건
		System.out.print("나이 입력 : ");
		int age = sc.nextInt();
		System.out.print("키 입력(cm) : ");
		int height = sc.nextInt();
		
		// 나이10세이상, 키 130cm 이상이면 탑승 가능
		
		boolean canRide = age >= 10 &&  height >= 130;
		System.out.println("탑승 가능 여부 : "+canRide);
		
		
		// 아이디 입력 : abcd = id
		// 비밀번호 입력 : abc5678 = pw
		// 로그인 성공 여부 : true
		
		String id = "abcd";
		String pw = "abc5678";
		
		System.out.print("아이디 입력 : ");
		String inputId = sc.next();
		System.out.print("비밀번호 입력 : ");
		String inputPw = sc.next();
		
		boolean isLogin = id.equals(inputId) && pw.equals(inputPw);
		System.out.println("로그인 성공 여부 : "+isLogin);
		
		

	}

}
