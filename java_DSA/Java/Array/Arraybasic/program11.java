//Maximize Sum (arr[i]*i) of An array




import java.io.*;
import java.util.*;


class Demo{

	public int Maxsum(int arr[]){

		int sum=0;

		Arrays.sort(arr);

		for(int i=0;i<arr.length;i++){
			sum+= arr[i]*i;
		}

		return sum;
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

                int ret = obj.Maxsum(arr);


                System.out.println("Maxmize Sum Is :"+ret);


        }

}

