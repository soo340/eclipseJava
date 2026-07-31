package basic;

import java.util.Arrays;

public class Java32_array {

	public static void main(String[] args) {
		// 배열에 저장된 데이터 출력 및 합계와 평균을 출력하시오
		int[] score = {15,25,33,54,67};  // 같은 행을 사용하는 배열을 *1차원 배열*이라 한다.
		// Arrays.toString(배열이름) : 배열 출력 객체생성 없이 가능
		System.out.println("Arrays toString()");
		System.out.println("Arrays toString() : "+Arrays.toString(score));
		
		
		System.out.println(score[0]);
		System.out.println(score[1]);
		System.out.println(score[2]);
		System.out.println(score[3]);
		System.out.println(score[4]);
		System.out.println();
		
		// for(반복문)출력
		System.out.println("===for===");
		for(int i=0; i<=4; i++) { // i= 0,1,2,3,4,5
			System.out.print(score[i]+" ");
		}
		
		int sum=0; // 합계
		sum = sum + score[0];
		sum = sum + score[1];
		sum = sum + score[2];
		sum = sum + score[3];
		sum = sum + score[4];
		System.out.println("\n"+"sum : "+sum);
		// 평균
		double ave = sum /5.;
		System.out.println("ave : "+ave);
		
		sum = 0;
		
		for(int i=0; i<score.length; i++) { // socre.length = 5 , i= 0,1,2,3,4,5
			sum = sum+score[i];
		} //for
		
		System.out.println("sum : "+sum);
		ave =(double)sum / score.length;
		
		System.out.println("legth ave : "+ave);
		
		// 초기값, 조건, 증감없이 for문 을 작성하는 방법 (확장형 for문)
		System.out.println("===확장형 for문===");
		sum=0;
		ave=0;
		for(int s : score) { // 배열을 먼저 선언해야 사용 가능.
			// score배열에 저장된 값을 자동으로 순서대로 가져와서 int s 변수에 저장한다.
			sum = sum +s;
			
		} //for
		
		ave= (double)sum/ score.length;
		System.out.println("sum : "+sum);
		System.out.println("ave : "+ave);
		
		
		

	} //main

} //class
