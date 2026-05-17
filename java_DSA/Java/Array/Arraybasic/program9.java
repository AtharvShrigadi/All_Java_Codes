// Last index of one is





import java.io.*;

class index{

	
	public int Lastindex(int arr[]){

		int m=0;

		for(int i=0;i<arr.length;i++){

			if(arr[i]==1){
				m=i;
			}
		}

		return m;
	}




	 

	public static void main(String[] args)throws IOException{

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

                System.out.println("Enter Size Of Array");
                int Size=Integer.parseInt(br.readLine());

                System.out.println("enter binary Array");

                int[]  arr= new int[Size];

                for(int i =0;i<Size;i++){

                        arr[i]=Integer.parseInt(br.readLine());
                }

               
                 index obj = new index();

                int ret = obj.Lastindex(arr);


                System.out.println("last index of one is :"+ret);
                 

        }

}

