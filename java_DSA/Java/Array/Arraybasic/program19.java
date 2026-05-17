//Fibonacci in Array



import java.io.*;
import java.math.*;

class Demo{
	
	static boolean isPerfectsquare(int num){

		int n = (int)(Math.sqrt(num));
		
		return (n*n==num);
	}

	static void checkfib(int arr[]){

		int count=0;
		for(int i=0;i<arr.length;i++){
			if(isPerfectsquare(5*arr[i]*arr[i]+4) || isPerfectsquare(5*arr[i]*arr[i]-4)){
				System.out.print(arr[i]+" ");
					count++;
			}
		}
		if(count ==0){
			System.out.println("No element presrnt");
		}
	}


	public static void main(String[] args)throws IOException{

                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

                System.out.println("Enter Size Of Array");
                int Size=Integer.parseInt(br.readLine());

                System.out.println("enter  Array");

                int[]  arr= new int[Size];

                for(int i =0;i<Size;i++){

                        arr[i]=Integer.parseInt(br.readLine());
                }


                 Demo obj = new Demo();

                  checkfib(arr);


        }

}

