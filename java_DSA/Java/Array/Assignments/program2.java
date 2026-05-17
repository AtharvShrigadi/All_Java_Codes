//product of even elements


import java.io.*;
import java.util.*;

class ArrayDemo{

	public static void main(String[] args) throws IOException{

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Size Of Array");

		int size = sc.nextInt();

		int arr[] = new int[size];

		System.out.println("Enter Array Elements");
		for(int i=0;i<arr.length;i++){

			arr[i]= sc.nextInt();
		}
		int product=1;

		for(int i=0;i<arr.length;i++){

			if(arr[i]%2==0){
				product = product*arr[i];
			}
		}

		System.out.println("product of even element is = "+product);
	}
}


