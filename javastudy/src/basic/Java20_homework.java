package basic;

import java.util.Scanner;

public class Java20_homework {

	public static void main(String[] args) {
		// 택시 심야 할증 계산기
		// 이동거리(km)와 이동시간(시)를 입력받아 택시 기본요금을 계산하시오.
		// 기본요금4800원, km당 100원
		// 밤12시(0시) ~ 오전 4시 사이는 요금 20%가 할증이 된다
		
		Scanner sc = new Scanner(System.in);
		System.out.print("이동거리(km) : ");
		int km = sc.nextInt();
		System.out.print("탑승시간(time) : ");
		int time = sc.nextInt();
		
		
		int price = 4800 + km*100;
		
		if(time<=4) {
			price = (int)(price*1.2);
		}
		System.out.println("택시요금 : "+price+"원");
		
		

	}

}
