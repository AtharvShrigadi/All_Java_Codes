//ELements In The Range




import java.io.*;
import java.util.*;


class Demo{


	public boolean checkrange(int arr[],int A,int B){

		HashSet<Integer> hs= new HashSet<>();

		for(int i=0;i<arr.length;i++){
			hs.add(arr[i]);
		}

		for(int i=A;i<=B;i++){
			if(!hs.contains(i)){
				return false;
			}
		}

		return true;
	}




	public static void main(String[] args)throws IOException{

		BufferedReader br= new BufferedReader(new InputStreamReader(System.in));

		System.out.println("Enter Size Of Array");
                int Size=Integer.parseInt(br.readLine());

                System.out.println("enter  Array");

                int[]  arr= new int[Size];

                for(int i =0;i<Size;i++){

                        arr[i]=Integer.parseInt(br.readLine());
                }

		System.out.println("Enter First range value");
                int A=Integer.parseInt(br.readLine());

		System.out.println("Enter Second Rnage Value");
                int B=Integer.parseInt(br.readLine());

                 Demo obj = new Demo();

                 boolean ret = obj.checkrange(arr,A,B);

		 if(ret==true){
                       System.out.println("Yes");
		 }else{
			 System.out.println("No");
		 }


        }
}


