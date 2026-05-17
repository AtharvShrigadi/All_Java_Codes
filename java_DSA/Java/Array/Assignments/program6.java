//Wap search element and write its index


import java.io.*;

class ArrDemo{

	public static void main(String[] args) throws IOException {

		BufferedReader br= new BufferedReader(new InputStreamReader(System.in));

		System.out.println("Enter Size Of Array");

		int size = Integer.parseInt(br.readLine());

		int arr[]= new int[size];

		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++){

			arr[i]=Integer.parseInt(br.readLine());
		}

		System.out.println("enter search element");
		int search = Integer.parseInt(br.readLine());
	
		for(int i=0;i<arr.length;i++){

			if(search==arr[i]){

				System.out.println("element found at index= "+i);
			
			}
	
		}
	}
}

