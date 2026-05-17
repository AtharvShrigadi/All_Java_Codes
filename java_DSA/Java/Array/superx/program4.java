// Write A program to reverse number and put succesive number sum into an array and print it




import java.io.*;

class Demo{

       
	public void reverse(int num){

		int oldno=0;
		int newno=0;
		int count=1;

		while(num>0){

		      newno=num%10;
		  
		      if(count>1){
			      
		            int  sum=oldno+newno;
			     System.out.print(sum);
		      }
		      count++;
		      oldno=newno;
		      num=num/10;
		}

		System.out.print(newno);


	}



	public static void main(String[] args)throws IOException{
                BufferedReader br= new BufferedReader(new InputStreamReader(System.in));


                System.out.println("Enter A no.");
                int num = Integer.parseInt(br.readLine());

                Demo obj= new Demo();

               obj.reverse(num);

        }
}

