package ex02;

import java.util.Scanner;

public class quiz01 {
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		String saveId=null, savePwd=null, inputId=null, inputPwd=null;
		int num;
		
		for(;;) {	
			System.out.println("1. 로그인");
			System.out.println("2. 회원가입");
			System.out.println("3. 나가기");
			System.out.print(">>>> : ");
			
			num = input.nextInt();
			
			switch(num) {
			case 1: 
				if(saveId == null) {
					System.out.println("회원가입 먼저 하세요");
				}else {
					System.out.print("id 입력 : ");
					inputId = input.next();
					System.out.print("비밀번호 입력 : ");
					inputPwd = input.next();
						if(inputId.equals(saveId) && inputPwd.equals(savePwd)) {
							System.out.println("로그인 성공");
						}else {
							if(inputId.equals(saveId) != true ) {
								System.out.println("없는 ID 입니다.");
							}else if( inputId.equals(saveId) && inputPwd.equals(savePwd) != true ){
								System.out.println("비밀번호를 확인하세요.");
							}
						}
				}
			break;
			
			case 2 :
			if(saveId ==null) {	
			System.out.print("new id 입력 : ");
			saveId = input.next();
			System.out.print("new pwd 입력 : ");
			savePwd = input.next();
			System.out.println("회원가입 완료");
			}else {
				String saveId2 = saveId;
				System.out.print("new id 입력 : ");
				saveId = input.next();
				if(saveId.equals(saveId2)) {
					System.out.println("이미 있는 ID 입니다");
				}else {
					System.out.print("new pwd 입력 : ");
					savePwd = input.next();
					System.out.println("회원가입 완료");
				}
			}
			break;
			
			case 3 : inputId = null; inputPwd = null;
				break;
			}
			if(num==3)
				break;
		}
	}
}
