package ex01;

import java.util.Scanner;

public class TestClass01 {
	public static void main(String[] args) {
		int select = 3;
		switch(select % 2) {
			case 1 :System.out.println("1입력"); break;
			case 2 : System.out.println("2입력"); break;
			default : System.out.println("그 외의값 입력"); //뒤에 break; 넣어도 되고 안 넣어도 됨
		}
		System.out.println("다음 문장들 실행...");
		
		String str = "안녕";
		switch(str) {
		case "안녕" : System.out.println("안녕 입력"); break;
		case "반갑" : System.out.println("반갑 입력"); break;
		}
		
		
	}

}
