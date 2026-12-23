import java.util.Scanner;
//import java.util.random;
public class Main {
	public static void main(String[] args) {
	int n=(int)(Math.random()*1000);
	//System.out.println(n);
	System.out.println("hey user start guessing the numner between 0 and 1000,but you can enter -1 to quit");
	Scanner obj=new Scanner(System.in);
	int count=0;
	while(true){
		//Scanner obj=new Scanner(System.in);
		int m=obj.nextInt();
		count++;
		//System.out.println(m);
		if(m==n){
			System.out.println("you guessed the number");
			System.out.println("the number is "+m);
			System.out.println("you have guessed the number "+count+" attempts");
			break;
		}
		else if(m==-1){
			System.out.println("i am exausted at guessing");
			break;
		}
		else if(n<m){
			System.out.println("random number is less than the one you guessed");
		}
		else if(n>m){
			System.out.println("random number is greater than the one you guessed");
		}
		
}
}
}