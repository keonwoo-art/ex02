package ex03;

import java.util.Scanner;

public class quiz01 {
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		String saveId=null, savePwd=null, inputId=null, inputPwd=null;
		String[] id = new String[5];
		String[] pwd = new String[5];

		int num;
		
		for(;;) {	
			System.out.println("1. 로그인");
			System.out.println("2. 회원가입");
			System.out.println("3. 모든 회원보기");
			System.out.println("4. 종료");
			System.out.print(">>>> : ");
			
			num = input.nextInt();
			boolean loginSuccess = false;
			boolean idExists = false;
			boolean already = false;
			
			switch(num) {
			case 1: 
				if( id[0] == null) {
					System.out.println("가입된 회원이 없습니다.");
				}else {
					System.out.print("id 입력 : ");
					inputId = input.next();
					System.out.print("비밀번호 입력 : ");
					inputPwd = input.next();
					
						for( int i = 0 ; i<id.length; i++) {
							if(id[i] ==null)break;
							
							if(inputId.equals(id[i])) {
								idExists = true;
								if(inputPwd.equals(pwd[i])) {
									loginSuccess = true;
							}
							break;
						}
					}	
						if(loginSuccess) {
							System.out.println("로그인성공");
						}else if(idExists) {
							System.out.println("비밀번호가 틀렸습니다.");
						}else {
							System.out.println("없는 ID입니다.");
						}
				}
			break;
			
			
			case 2 :
				int k = 0;
				for( ; k < id.length ; k++) {
					if(id[k]==null) break;}
				
				if( k == id.length) {	
				System.out.println("더 이상 등록이 불가능합니다.");
				}else {
						System.out.print("new id 입력 : ");
						inputId = input.next();
						System.out.print("가입 비밀번호 입력 : ");
						inputPwd = input.next();
						int i = 0;
						for( ; i < id.length ; i++) {
							if(inputId.equals(id[i])) {
								System.out.println("동일 id 존재");
								break;}}
						
						
						if(i == id.length) {
								id[k] = inputId;
								pwd[k] = inputPwd;
								System.out.println("회원가입 완료");
								break;
							}
						}
					
			break;
			
			case 3 : 
				for(int i = 0 ; i < 5 ; i++) {
					if(id[i] == null) {
						for( int s = 0 ; s < i ; s++) {
							System.out.println("id : " + id[s] + "  pwd : " + pwd[s] ); 
						}
						break;
					}
				}
				
			case 4 :
				break;
			}	
			if(num == 4) break;
		}
	}
	}
		