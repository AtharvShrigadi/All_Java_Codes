//Immidiate Smaller Element

import java.io.*;

class Demo{
	
	public int[] smaller(int arr[]){

		
		for(int i=0;i<arr.length-1;i++){
			if(arr[i]>arr[i+1]){
				arr[i]=arr[i+1];
			}else{
				arr[i]=-1;
			}
			
		}
			arr[arr.length-1]=-1;
		return arr;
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
		
                  //obj.smaller(arr);

		  int[] ret = obj.smaller(arr);

		System.out.println("new array is :");
		for(int e:ret){
			System.out.print(e+" ");
		}
		System.out.println(" ");
        }

}


