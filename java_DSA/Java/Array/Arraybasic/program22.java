
//check if pair with given sum exist in array

import java.io.*;
import java.util.*;

class Demo{

	public boolean pairsum(int arr[],int sum){

		Arrays.sort(arr);
		int i=0,j=arr.length-1;

		while(i<j){

			if(arr[i]+arr[j]==sum){
				return true;
			}else if(arr[i]+arr[j]<sum){
				i++;
			}else{
				j--;
			}
		}
		return false;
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
                
		
		System.out.println("Enter Sum");
                int Sum=Integer.parseInt(br.readLine());

                 Demo obj = new Demo();

                boolean ret = obj.pairsum(arr,Sum);
		
		if(ret==true){
                System.out.println("yes");
		}else{
			System.out.println("No");
		}



        }

}



