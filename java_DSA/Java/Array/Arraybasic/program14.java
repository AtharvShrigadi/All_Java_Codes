// Minimum Product Of K Integer



import java.io.*;
import java.util.*;

class Demo{

        
	public int Minproduct(int arr[],int k){

		          Arrays.sort(arr);

			  int product=1;

			for(int i=0;i<k;i++){
			      product=product*arr[i];
			}
	                
			return product;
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
                
		System.out.println("Enter Value Of K");
                int K=Integer.parseInt(br.readLine());


                 Demo obj = new Demo();

                  int ret = obj.Minproduct(arr,K);

		  System.out.println("Minimum product of k is :"+ ret);

        }

}

