package practice;

import java.util.Scanner;

public class Practice02 {

	public static void main(String[] args) {
		// 3개의 정수를 입력받아서 최댓값, 중간값, 최솟값을 구하시오
		// 숫자 : 20, 10, 30
		// 최댓값 : 30 , 중간값 : 20, 최솟값 : 10
		// 변수 생성 : 20=a,10=b,30=c, 최댓값=max, 중간값=mid, 최솟값=min
		
		
		Scanner sc = new Scanner(System.in);
		
		int a,b,c,max,mid,min;
		
		System.out.print("숫자 입력 : ");
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();
		
		if(a>=b && a>=c) {
			max =  a;
		}else if(b>=a && b>=c) {
			max = b;
		}else {
			max = c;
		}
		if(a<=b && a<=c) {
			min =  a;
		}else if(b<=a && b<=c) {
			min = b;
		}else {
			min = c;
		}
		if(a!=max && a!=min) {
			mid = a;
		}else if (b!=max && b!= min){
			mid = b;
		}else {
			mid = c;
		}
		System.out.println("최댓값 : "+max);
		System.out.println("중간값 : "+mid);
		System.out.println("최솟값 : "+min);
		

	}

}
