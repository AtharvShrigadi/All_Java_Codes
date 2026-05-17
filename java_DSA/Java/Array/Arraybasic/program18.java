//Leaders In An Array

import java.io.*;
import java.util.*;


class Demo{


	public void leaders(int arr[]){

		Stack<Integer> S = new Stack<>();

		S.push(arr[arr.length-1]);                                                                         //16 17 4 3 5 2 
		
		for(int i=arr.length-2;i>=0;i--){
			if(arr[i]>S.peek()){
				S.push(arr[i]);
			}
		}
		
		System.out.println("Leader Elemnts In Array are:");
		while(!S.empty()){
			System.out.print(S.pop()+" ");
		}
		System.out.println(" ");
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

                  obj.leaders(arr);

        
        }

}


