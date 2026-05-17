//move all negative numbers to begaining and positive numbers at the end



import java.io.*;
import java.util.*;

class Demo{

        public void  move(int arr[]){

	        int j=0;
		for(int i=0;i<arr.length;i++){
			if(arr[i]<0){
				if(i!=j){
				  int temp=arr[i];
				  arr[i]=arr[j];
				  arr[j]=temp;
				}
			      j++;
			}
		}

		
		System.out.println("new Array is:");
		for(int e: arr){
			System.out.print(e+" ");
		}
		System.out.println("");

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

                  obj.move(arr);
        }

}

