//sum of array


import java.io.*;

class ArrayDemo{

             public static void main(String[] args) throws IOException{

                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

                System.out.println("enter size of array");

                int size = Integer.parseInt(br.readLine());
		
		int sum = 0;
                int arr[]= new int[size];

                System.out.println("enter array elements");
                for(int i=0; i<arr.length;i++){

                         arr[i]= Integer.parseInt(br.readLine());
			 sum = sum + arr[i];
                }

                System.out.println("sum = "+sum);
        }
}

