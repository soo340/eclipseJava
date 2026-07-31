package basic;

import java.util.Scanner;

public class Java19_loop {

	public static void main(String[] args) {
		// 반복문 : 특정 코드를 조건이 만족하는 동안 반복해서 실행하는 문장이다.
		// 같은 코드를 여러번 작성하지 않고 효율적으로 처리할 수 있다.
		// 반복몬 종류 : for, while, do-while,중첩for
		// break : 반복문 즉시 종료.
		// continue : 현재 반복 건너뛰고 다음코드 실행.
		
		// for
		System.out.println("for");
		for(int i=2; i<=10; i+=2) { // 초기값(int i=1), 조건(i<=5), 증감(i++) 으로 구성되어 있다. // 증감은 ++,--,+=,-+,*=도 가능
			System.out.println(i); // 반드시 { }안에 넣어야 함.
		}
		
		// while
		System.out.println("while");
		int i=1; // 초기값 변수를 따로 만들어줘야 함.
		while(i<=5) { // 조건이(i<=5) 참일 경우 {} 안 수식을 반복한다.
			System.out.println("i= "+i);
			i++;
		}
		
		
		// do-while
		System.out.println("do-while");
		int j = 1; 
		do {  // do {} 안에 내용을 무조건 한번 실행한다.
			System.out.println("j= "+j);
			j++;
		}while (j<=5); // 조건이 참일 경우 do을 반복한다. 거짓일 경우 다음 수식으로 넘어간다.
		
		// 중첩 for
		System.out.println("중첩 for");
		for(int x=1; x<=5; x++ ) { // 바깥 for문은 세로로 실행하는 공식이 쓰이고
			for(int y=1; y<=5; y++){ // 안쪽 for문은 가로로 실행하는 공식이 쓰인다.
				System.out.print("*");				
			}
			System.out.println(1);
		} // for()
		
		// 문제1
		// 숫자 n을 입력받아 1부터 N 까지 합계를 출력하시오
		
		Scanner sc = new Scanner(System.in);
		System.out.print("숫자 N 입력 : ");
		int n = sc.nextInt();
		
		
		int sum=0;
		
		for(int x=1; x<=n; x++) {
			sum = sum + x;
		}
		System.out.println("1~"+n+"합계 = "+sum);
		
		// 문제 2
		// 단수를 입력받아 구구단을 작성하시오.
		System.out.println("단수 입력(2~9) : ");
		int dan = sc.nextInt();
		System.out.println("==="+dan+"단 ===");
		for(int x=1; x<=9; x++) {
			System.out.println(dan+"*"+x+"="+(dan*x));
			
		}
		
		// 문제3
		// 1부터 Z까지 짝수만 골라서 합계를 출력하시오 문제에 조건이(참,거짓)이 있을경우 for - if 를 사용한다.
		
		System.out.print("z값 입력 : ");
		int z = sc.nextInt();
		sum = 0;
		for(int x=1; x<=z; x++) {
			if(x%2 ==0) {
				sum = sum + x;
				
			}
		}
		System.out.println("1~"+z+" 까지 짝수의 합계 ="+sum);
		
		// 문제4 숫자를 큰 수부터 반대로 출력할 경우
		for(int x=5; x>=1; x--) {
			System.out.print(x+"");
		}
		System.out.println();
		System.out.println("발사~🚀🚀🚀🚀🚀🚀🚀"); // win+. 이모
		
		

	} // main()

} // class()
