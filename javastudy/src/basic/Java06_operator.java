package basic;

public class Java06_operator {

	public static void main(String[] args) {
		// 연산자(operator) : 연산자란 데이터를 계산하거나 비교하거나 논리적으로 판단할 때 사용하는 기호
		// 연산자의 종류 
		// 1. 산술연산자 : +, -, *, / , % (사칙연산)
		// 2. 대입연산자 : =, +=, -=, *=, /=, %= (값을 저장)
		// 3. 비교연산자 : ==(같다), !=(같지않다), >(크다), <(작다), >=, <= (크기 비교 - 결과는  boolean표기)
		// 4. 논리연산자 : &&(and), ||(or), !(not)
		// 5. 증감연산자 : ++, -- ( 1씩 증/감 )
		// 6. 상함연산자 : (조건) ? "참":"거짓" ( 조건에 맞게 참 과 거짓을 처리하는 연산자)
		
		// *연산우선순위*
		// ( ) -> 산술연산(*, /, -, +, -) -> 관계연산(왼쪽부터) -> 논리연산(not, and, or)
		
		int a = 10;
		int b = 3;
		int result1 = a + b;
		int result2 = a - b;
		int result3 = a * b;
		int result4 = a / b;
		int result5 = a % b;
		
		System.out.println("10+3 = "+result1);
		System.out.println("10-3 = "+result2);
		System.out.println("10*3 = "+result3);
		System.out.println("10%3 = "+result4);
		System.out.println("10/3 = "+result5);
		System.out.println();
		
			
		// 증감연산
		
		// 누적공식
		int c = 5;
		c = c + 1; 
		System.out.println("c = "+c);
		c = c + 1;
		System.out.println("c = "+c);
		System.out.println();
		
		int d = 5;
		d++; // d = d + 1;
		System.out.println("d = "+d);
		d--; // d = d - 1;
		System.out.println("d = "+d);
		d++;
		System.out.println("d = "+d);
		
		// * 전위연산, 후위연산 주의 사항 *
		
		int k = 10;
		int result = k++; // 후위연산(++을 뒤에 쓸 경우) : k 값을 result에 저장 후 k값이 증가된다.
		System.out.println("후위연산 결과 = "+result);
		System.out.println("후위연산 후 k = ="+k);
		System.out.println();
		
		int r = 10;
		int front = ++r; // 전위연산 (++을 앞에 쓸 경우) : r 값을 증가 후 front에 저장한다
		System.out.println("전위연산 결과 = "+front);
		System.out.println("전위연산 후 r = "+r);
		System.out.println();
		
		// 대입연산자
		
		double n = 10;
		System.out.println("n = "+n);
		n = n + 5;
		System.out.println("n = "+n);
		n += 5; // -> n = n + 5; 와 같다
		System.out.println("n = "+n);
		n = n -5;
		System.out.println("n = "+n);
		n -= 5 ; // -> n = n - 5; 와 같다
		System.out.println("n = "+n);
		n = n * 5;
		System.out.println("n = "+n);
		n *= 5; // -> n = n * 5; 와 같다
		System.out.println("n = "+n);
		n = n / 5;
		System.out.println("n = "+n);
		n /= 5; // -> n = n / 5; 와 같다
		System.out.println("n = "+n);
		n = n % 3;
		System.out.println("n = "+n);
		n %= 3; // -> n = n % 5; 와 같다
		System.out.println("n = "+n);
		System.out.println();
		
		// 연산자 우선순위
		int r1 = 2 + 3 * 4;
		System.out.println("r1 = "+r1);
		int r2 = (2+3) * 4;
		System.out.println("r2 = "+r2);
		int r3 = 10 - 4 / 2 + 1;
		System.out.println("r3 = "+r3);
		System.out.println();
		
		
		
		
		
		
		
		
		
		

	}

}
