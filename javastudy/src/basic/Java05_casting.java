package basic;

public class Java05_casting {

	public static void main(String[] args) {
		// 형변환 ( type casting) - 하나의 자료형을 다른 자료형으로 바꾸는 것
		// ex) int -> double , double -> int 
		// 형변환 방법
		// 1. 자동형 변환(묵시적 형변환) - 작은타입 -> 큰 타입으로 변환시 자동 변환
		// ex) int(4byte) -> double(8byte)
		int i = 100;
		System.out.println("int i  = "+i);
		double b = i;
		System.out.println("int->double : "+b);
		// 정수형 i(100)가 실수형 b(100.0)로 변환시 소숫점이 붙는다.
		
		
		// 2. 강제 형변환(명시적 형변환)
		// 큰 타입 -> 작은 타입으로 변환시 직접 명시해야 한다.
		// 데이터 손실이 발생할 수 있다.
		// ex)
		double d = 3.99;
		System.out.println("double d ="+d);
		int a = (int)d; // 강제 변환(*(int)d*) -> 3  (소수점 버림)
		System.out.println("int a = "+a);
		
		// 3. 문자 -> 숫자형 변환(char -> int)
		// 아스키코드 ( A - 65 , a - 97 , 0 - 48 )
		
		char c = 'A';
		System.out.println("A= "+c);
		int ci = (int)c;
		System.out.println("A -> int = "+ci);
		int bi = 66;
		char cbi = (char)bi;
		System.out.println("66 -> char = "+cbi);
		
		// 문자열 -> int형 변환( String"숫자" -> 정수 전환 )
		String str = "100";
		int si = Integer.parseInt(str); // 문자("숫자")를 숫자로 전환하는 방법 *암기 필*
		System.out.println("문자열 - > int = "+si);
		
		// int -> String *숫자를 문자열("숫자") 변환
		int num = 200;
		String s = String.valueOf(si); // 숫자를 문자("숫자") 로 변환하는 방법 *암기*
		
		// 나눗셈 
		
		int aa = 5;
		int bb = 2;
		System.out.println("int 나눗셈 = "+(aa/bb));
		// 연산시 2.5가 아닌 2가 출력된다.
		// ㄴ> 정수-정수 연산시 정수로, 정수-실수 연산시 실수로 처리된다.
		
		double result = aa/bb;
		System.out.println("double 나눗셈 = "+result);
		// 강제 형변환
		double result1 = (double)aa/bb;
		System.out.println("double 나눗셈 = "+result1);
		
		
	}

}
