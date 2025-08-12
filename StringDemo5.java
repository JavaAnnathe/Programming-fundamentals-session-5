import java.util.Scanner;
public class StringDemo5 {

	public static void main(String[] args) {
		
		//char c[] ={'K','u','m','a','r'};
		char c[]=new char[5];
		Scanner s = new Scanner(System.in);
		for(int i=0; i<5; i++){
			System.out.println("Enter a char");
			s.next().charAt(i);			
		}
		
		
		String n=new String(c);
		System.out.println(n);
		
		
	}

}
