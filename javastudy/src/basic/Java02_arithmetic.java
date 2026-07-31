package basic;

public class Java02_arithmetic {
	
	// 산술연산자 : +, -, *, /, %
	
	public static void main(String[] args) {
		
		// String[] args 는 매개변수라고 부른다.
		System.out.println("\t\t계산기 출력 예제");
		System.out.println("더한 값 = "+(10+20));
		System.out.println("뺀 값 = "+(10-20));
		System.out.println("곱 = "+(10*20));
		System.out.println("나누기 = "+(20/10));
		System.out.println("나머지 = "+(12%3));
		//문자열과 숫자를 + 연결하면 덧셈이 아닌 문자열로 출력이 된다.
		
		System.out.println("\t\t계산기 출력 예제");
		System.out.println("더한 값 = +10+20");
		System.out.println("뺀 값 = "+(10-20));
		System.out.println("곱 = "+(10*20));
		System.out.println("나누기 = "+(20/10));
		System.out.println("나머지 = "+(12%3));
	}
}


