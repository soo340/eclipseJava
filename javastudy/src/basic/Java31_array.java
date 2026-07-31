package basic;

public class Java31_array {

	public static void main(String[] args) {
		// 배열 : 같은 데이터형타입의 여러개의 기억장소를 만들어주는 방법.
		// 배열을 이용하면 한번에 여러개의 메모리 공간을 할당할 수 있다.
		// 인덱스(index)를 사용하여 데이터 접근을 한다.
		// index번호는 0부터 시작한다.
		// 배열이 초기화 되지 않을 경우 묵시적인 값으로 자동 할당된다.
		int a=10,b=20,c=30,d=40,e=50;
		
		
		// 1차원 배열의 선언과 할당 (선언과 할당은 같은 데이터타입만 가능)
		int[] arr1; // 배열변수는 첫번째 요소의 위치(주소)를 저장하는 변수. 데이터(값)을 저장하진 않음.
		int arr2[];
		char[] arr3;
		char arr4[];
		String[] arr5;
		String arr6[];
		
		// 배열의 할당
		arr1 = new int[5];
		arr2 = new int[10];
		arr3 = new char[4];
		arr4 = new char[10];
		arr5 = new String[5];
		arr6 = new String[10];
		
		// 배열이 할당되면 묵시적인 값으로 자동 초기화 된다.
		
		System.out.println("int array"+arr1);
		System.out.println("char array"+arr3);
		System.out.println(arr1[0]);
		System.out.println(arr3[0]);
		
		// 배열의 선언과 동시에 할당 및 초기화 {} 사용시 가능
		int[] arr = {10,20,30,40,50};
		char[] ch = {'a','b','c','d'};
		String[] st = {"홍길동","김길동","차길동"};
		
		System.out.println(arr[0]);
		System.out.println(arr1[1]);
		System.out.println(ch[2]);
		// System.out.println(st[3]); ->java.lang.ArrayIndexOutOfBoundsException (예외발생)
		System.out.println(st[1]);
		
		// 배열의 길이 : length
		System.out.println("arr 배열길이 : "+arr.length);
		System.out.println("ch 배열길이 : "+ch.length);
		System.out.println("st 배열길이 : "+st.length);
		
		
		
		

	} // main

} // class
