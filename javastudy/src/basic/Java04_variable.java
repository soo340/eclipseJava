package basic;

public class Java04_variable {
	// 설계도의 구성 : 멤버변수, 생성자, 메서드

	public static void main(String[] args) {
		
		// 각 데이터형의 활용
		
		// boolean - 논리형
		boolean result = true;
		System.out.println(result);
		result = false;
		System.out.println(result);
		
		// byte, short, int, long - 정수형
		byte b = 127; // byte 는 -127~ 128 까지 저장가능 
		short s = 32000;
		System.out.println(s);
		// s = 42000; 2bit 크기로 감당할 수 없음 
		int i = 1000000;
		long l = 999999999999999l; // l 생략가능
		
		// float, double - 실수형
		float f = 3.14f; // f 필수
		double d = 3.14d; // d 생략가능
		
		// char - 문자형
		char a = 'A'; // '' 가 반드시 필요하고 문자 하나만 저장가능하다
		
		// 위 8개를 제외한 나머지는 참조형이라 한다.
		
		// String, 배열 - 참조형
		String str="Hi"; // ""가 필요하고 문자열 저장 가능
		int [] arr = {1,2,3,4,5}; // 배열
		
		
		
		
		
		
		
		
		

	}

}
