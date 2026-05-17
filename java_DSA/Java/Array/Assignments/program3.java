//find even and odd enteger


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

                int count1=0;
		int count2=0;

                for(int i=0;i<arr.length;i++){

                        if(arr[i]%2==0){

                                count1++;
                        }else{
				count2++;
			}


                }

                System.out.println("even elements= "+count1);
                System.out.println("odd elements= "+count2);
	     }
}

