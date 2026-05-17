//count pair sum


import java.io.*;

class sum {




	public int pairsum(int arr1[],int arr2[],int Sum){

		int count=0;

		for(int i=0;i<arr1.length;i++){
		   for(int j=0;j<arr2.length;j++){

			if(arr1[i]+arr2[j]==Sum){
				count++;
		      }
		   }
		}

		return count;
	}



	public static void main(String[] args)throws IOException{

                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

                System.out.println("Enter Size Of Array");
                int Size1=Integer.parseInt(br.readLine());

                System.out.println("enter Array");

                int[]  arr1= new int[Size1];

                for(int i =0;i<Size1;i++){

                        arr1[i]=Integer.parseInt(br.readLine());
                }
                
		System.out.println("Enter Size Of 2nd Array");
                int Size2=Integer.parseInt(br.readLine());

                System.out.println("enter Array2");

                int[]  arr2= new int[Size2];

                for(int i =0;i<Size2;i++){

                        arr2[i]=Integer.parseInt(br.readLine());
                }
                

		System.out.println("Enter Sum");
		int Sum= Integer.parseInt(br.readLine());

                  sum obj = new sum();

                int ret = obj.pairsum(arr1,arr2,Sum);

                System.out.println("pair sum is "+ret);
        }

}

