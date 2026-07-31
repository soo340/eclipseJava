package basic;

import java.util.Scanner;

public class Java09_operator {

	public static void main(String[] args) {
		Scanner a = new Scanner(System.in);
		
		System.out.print("이동거리 : ");
		int km = a.nextInt();
		int basefee = 4800;
		
		int pay = basefee + (km * 100);
		
		System.out.print("이동거리는 "+km+"km이고 택시요금은 "+pay+"원");
		
				
				
		
		
	}

}
