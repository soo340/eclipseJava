package basic;

import java.util.Scanner;
	// import 개발된 class 불러오기

public class Java07_operate {
	// class 아래쪽 멤버변수, 생성자, 메서드 생성 가능하다.

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in); // Scanner 객체 생성
		// Scanner : 데이터형 , s : 메모리에 Scaner 객체가 생성된 주소 참조
		// new : class 생성하기 전 객체를 생성하는 방법
		// Scanner(class) : 키보드로 입력받는 방법? = consloe 창에 글씨 입력가능
		// System.out : console 출력장치, System.in : 키보드 입력 장치
		
		// Scaner 객체 생성후 사용 메서드
		// 문자입력 -> next()
		// 정수입력 -> nextInt()
		// 실수입력 -> nextDouble()
		
		System.out.print("번호입력 : ");
		int idx = s.nextInt(); // 키보드로 부터 정수값을 입력
		System.out.print("이름입력 : ");
		String name = s.next();
		System.out.print("국어입력 : ");
		int kor = s.nextInt();
		System.out.print("영어입력 : ");
		int eng = s.nextInt();
		System.out.print("수학입력 : ");
		int mat = s.nextInt();
		int tot = kor+eng+mat;
		double ave = (double)tot / 3;
		System.out.println("학번\t이름\t국어\t영어\t수학\t총점\t평균\t학점");
		//System.out.println(idx+"\t"+name+"\t"+kor+"\t"+eng+"\t+"mat+"\t"+tot+"\t"+ave");
		
		


	}

}
