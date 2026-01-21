package ex03;

import java.util.ArrayList;
import java.util.Scanner;

public class quiz02 {
	public static void main(String[] args) {
		ArrayList<String> arrName = new ArrayList<String>();
		ArrayList<String> arrNumber = new ArrayList<String>();
		Scanner input = new Scanner(System.in);
		String inputName = null, inputNumber = null;
		
		
		for(;;) {
			System.out.println("1. 연락처 등록");
			System.out.println("2. 이름 검색");
			System.out.println("3. 연락처 삭제");
			System.out.println("4. 모든 연락처 보기");
			System.out.println("5. 종료");
			System.out.println(">>> : ");
			
			int num;
			
			num  = input.nextInt();
			
			switch(num){
			case 1 :
				System.out.println("이름 입력 : ");
				inputName = input.next();
				int i = 0;
				if(arrName.size() != 0) {
					for( ; i < arrName.size() ; i++ ) {
						if(inputName.equals(arrName.get(i))) {
							System.out.println("이미 있는 이름입니다");
							break;}
						}
					if(i == arrName.size()) {
					System.out.println("번호 입력 : ");
					inputNumber = input.next();
					arrName.add(inputName);
					arrNumber.add(inputNumber);
					System.out.println("등록 완료");
					}}else{System.out.println("번호 입력 : ");
					inputNumber = input.next();
					arrName.add(inputName);
					arrNumber.add(inputNumber);
					System.out.println("등록 완료");
					}
				break;
				
			case 2 :
				if(arrName.size() == 0) {
					System.out.println("등록된 회원이 없습니다."); 
				}else {
				System.out.println("이름 입력 : ");
				inputName = input.next();
				int j = 0;
				for( ; j < arrName.size(); j++) {
					if(inputName.equals(arrName.get(j))) {
						System.out.println("이름 : " + arrName.get(j));
						System.out.println("번호 : " + arrNumber.get(j));		
						break;
					}
				}
				if( j == arrName.size()){
					System.out.println("목록에 없는 이름입니다.");
				}}
				break;

			case 3 : 
				if(arrName.size() == 0) {
					System.out.println("등록된 회원이 없습니다."); 
				}else {
				System.out.println("삭제하고 싶은 연락처 : ");
				inputName = input.next();
				
				boolean isRemoved = false;
				
				int s = 0;
				for( ; s < arrName.size(); s++) {
					if(inputName.equals(arrName.get(s))) {
						System.out.println(arrName.remove(s) + " 님이 삭제되었습니다");
						arrNumber.remove(s);
						isRemoved = true;
						break;
					}}
				if(!isRemoved) {
					System.out.println("연락처에 없는 이름입니다.");
				}}break;
	
			case 4 :
				if(arrName.size() == 0) {
					System.out.println("등록된 회원이 없습니다."); 
				}else {
					for(int t = 0 ; t <arrName.size(); t++ ) {
						String z = arrName.get(t);
						String x = arrNumber.get(t);
						System.out.println( "이름 : " + z + ", 번호 : " + x );
					}
				}
			case 5 : break;
		}
			if(num == 5) {
				break;
			}
			
	}

}}
