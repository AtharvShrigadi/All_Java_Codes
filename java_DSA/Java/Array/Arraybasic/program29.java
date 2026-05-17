// From The Largest Number From Digits



import java.io.*;
import java.util.*;

class Demo{


	public int largestnum(int arr[]){

		Arrays.sort(arr);

		int x=arr[arr.length-1];


		for(int i=arr.length-2;i>=0;i--){
			x=x*10+arr[i];
		}

		return x;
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

                 int ret = obj.largestnum(arr);

                 System.out.println("largest No from digit is:"+ret);


        }
}

