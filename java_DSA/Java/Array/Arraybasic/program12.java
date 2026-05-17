// Multiply Left And Right Array Sum


import java .io.*;
import java.util.*;
class Demo{



	public int leftrightsum(int arr[]){
               
		Arrays.sort(arr);
		int sum1=0,sum2=0;
		int mid=arr.length/2;
		int i=0;


		while(i<arr.length){

			if(i<mid){
			      sum1+=arr[i];
			}else if(i==mid && arr.length%2==1){
				sum1+= arr[i];
		        }else if(i>=mid ){
				   sum2+=arr[i];
			}
			i++;
		}

		return sum1*sum2;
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

                int ret = obj.leftrightsum(arr);


                System.out.println("left array and right array sum is :"+ret);


        }

}


