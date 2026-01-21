package ex01;

import java.util.Scanner;

public class quiz01 {
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		int num;
		String msg = null;
		String msg2 = null;
		
		for( ;  ; ) {
			System.out.println("1. 우리집 등록");
			System.out.println("2. 회사 등록");
			System.out.println("3. 등록 보기");
			System.out.println(">>>> : ");
			
			
			num = input.nextInt();
						
			switch(num) {
			case 1 : System.out.println("우리집 입력 : ");
			msg = input.next();
			System.out.println("등록 성공");
			break;
			case 2 : System.out.println("회사 입력 : ");
			msg2 = input.next();
			System.out.println("등록 성공");
			break;
			case 3 : System.out.println("등록 기록");
			System.out.println("우리 집 : " + msg);
			System.out.println("회사 : " + msg2);
			break;
			}
			
		}
	}

}
