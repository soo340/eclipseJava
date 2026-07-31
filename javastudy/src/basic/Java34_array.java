package basic;

public class Java34_array {

	public static void main(String[] args) {
		// 배열에 저장된 값중 최댓값과 최솟값을 구하시오
		// 최댓값 : 100 / 최솟값 : 11

		int num[] = {44,22,100,66,33,11,88};
		
		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;
		if(max>num[0]) {
			max =num[0];
		}else if(max>num[1]) {
			max =num[1];
		}else if(max>num[2]) {
			max =num[2];
		}else if(max>num[3]) {
			max =num[3];
		}else if(max>num[4]) {
			max =num[4];
		}else if(max>num[5]) {
			max =num[5];
		}else {
			max =num[6];
		}
		if(min<num[0]) {
			min = num[0];
		}else if(min<num[1]) {
			min = num[1];
		}else if(min<num[2]) {
			min = num[2];
		}else if(min<num[3]) {
			min = num[3];
		}else if(min<num[4]) {
			min = num[4];
		}else if(min<num[5]) {
			min = num[5];
		}else if(min<num[6]) {
			min = num[6];
		}
		
		for(int n : num) {
			if(n>max) {
				max = n;
			}else if(n<min) {
				min = n;
			}
		}

	} //main

} //class
