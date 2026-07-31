package basic;

import java.util.Scanner;

public class Java26_loop {

	public static void main(String[] args) {
		// 가위(1), 바위(2), 보(3)
		
		Scanner sc = new Scanner(System.in);
		
		
		
		for(;;) {
			int com =(int) (Math.random()*3+1);
			System.out.print("가위(1),바위(2),보(3) 선택 : ");
			int me = sc.nextInt();
			if(me==com) {
				System.out.println("비겼습니다");
			}
			else if((me==1 && com==3) || (me==2 && com==1) || (me==3 && com==2))				
			{
				System.out.println("사용자 승");
			}else {
				System.out.println("컴퓨터 승");
			}
			System.out.print("한판더(1), 종료(0) : ");
			int yesno = sc.nextInt();
			if(yesno == 0) {
				break;
			}else {
				continue;
			}
		}
		
		
		
		
		
		
		
		
		
		
		

	}

}
