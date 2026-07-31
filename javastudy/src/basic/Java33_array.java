package basic;

import java.util.Scanner;

public class Java33_array {

	public static void main(String[] args) {
		// 정수형 배열 5개를 키보드로 입력 받아 배열에 저장 후 평균, 합계를 구하고 출력
		// 1.배열생성 2.Scanner 객체 생성 3. 데이터 입력(입력 받은 값은 즉시 배열에 저장) 4. 입력자료 출력 5.총점,평균계산 후 출력
		
		int [] score = new int[5];
		Scanner sc = new Scanner(System.in);
		int sum = 0; //총점
	
		for(int i=0; i<score.length; i++) {
			System.out.print("입력 : ");
			int s = sc.nextInt();
			score[i]=s;   // 왜?
			sum = sum+s;
		} //for
		System.out.print("입력자료 출력 : ");
		for (int s : score) {
			System.out.print(s+" ");
		}
		System.out.println();
		System.out.println("총점 : "+sum);
		System.out.println("평균 : "+(double)sum/score.length);
		
			
		

	} // main

} // class
