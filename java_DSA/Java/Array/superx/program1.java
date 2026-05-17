//write a program the factorial of even nymuber in given number 




import java.io.*;
//import java.util.*;

class Demo{


	public void factorial(int num){
			

		int i=0;
		

		while(num>0){

			i=num%10;	
		
		        int mul=1;	
			if(i%2==0){ for(int j=1;j<=i;j++){
					mul= mul*j;
				}
				System.out.println(mul);
			}
			num=num/10;
		}
	}


 
	public static void main(String[] args)throws IOException{

		BufferedReader br= new BufferedReader(new InputStreamReader(System.in));


		System.out.println("Enter A no.");
		int num = Integer.parseInt(br.readLine());

		Demo obj= new Demo();

		obj.factorial(num);
	}
}


