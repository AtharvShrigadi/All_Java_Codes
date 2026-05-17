//Product Array Puzzle


import java.io.*;
import java.util.*;

class Demo{


	public ArrayList<Integer> ProductArray(int arr[]){

		ArrayList<Integer> arl = new ArrayList<>();
                //Demo obj = new Demo();

		
		int i=0;

		while(i<arr.length){
			int mul=1;
			int j=0;
			while(j<arr.length){
				if(i!=j){
			            mul=mul*arr[j];
				}
		   		    j++;
			}
			arl.add(mul);
			i++;
	           }

		  return arl;
	}

	public static void main(String[] args)throws IOException{

                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.println("Enter Size");
		int Size = Integer.parseInt(br.readLine());


                System.out.println("Enter Array");
		int[] arr = new int[Size];

                for(int i =0;i<Size;i++){

                        arr[i]=Integer.parseInt(br.readLine());
                }


                 Demo obj = new Demo();

                ArrayList <Integer> ret = obj.ProductArray(arr);


                System.out.println("product of array puzzle is :"+ret);


        }

}


