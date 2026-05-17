//WAP Print sum of odd elements only take input form user


import java.io.*;

class ArrayDemo{
           
	     public static void main(String[] args) throws IOException{

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		System.out.println("enter size of array");

                int size = Integer.parseInt(br.readLine());

		int arr[]= new int[size];

		
		System.out.println("enter array elements");
		for(int i=0; i<arr.length;i++){

			 arr[i]= Integer.parseInt(br.readLine());
		}
		
		int sum=0; 

		for(int i=0;i<arr.length;i++){

			if(arr[i]%2!=0){

				sum = sum+arr[i];
			}
		}

		System.out.println("sum = "+sum);
	}
}


