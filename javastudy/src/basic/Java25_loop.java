package basic;

import java.util.Scanner;

public class Java25_loop {

	public static void main(String[] args) {
		// up,down game
		// Math.random() : 0.0<=M < 1.0 작은 무작위 숫자를 만드는 메서드 (Math 는 수학관련 메서드로 객체생성 없이 가능하다.)
		
		for(int i=1; i<=5; i++) {
			
			System.out.println(Math.random());
		}
		for(int i=1; i<=6; i++) {
			
		System.out.print((int)(Math.random()*6+1)+",");
		}
		System.out.println();
		for(int i=1; i<=6; i++) {
		System.out.print((int)(Math.random()*45+1)+",");
		}
		System.out.println();
		Scanner sc = new Scanner(System.in);
		
		
		int com = (int)(Math.random()*100+1);
		System.out.println(com); // 정답
		int count = 0; // 맞은 횟수 카운트
		for(;;) { // 무한한복 : while(true){ } , for(;;){ }
			System.out.print("입력 : ");
			int me = sc.nextInt();
			count = count + 1;
			if(com == me) {
				System.out.println(count+"번째 정답");
				break;
			}else if (com < me) {
				System.out.println("down");
			}else if (com > me) {
				System.out.println("up");
			}
			
			
		}
			

	}

}
