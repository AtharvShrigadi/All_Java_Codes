//WAP FOR TWO ARRAYS EVEN OR NOT CHANGE ITS INDEXES




import java.io.*;


class Demo{
	
	public void check(int arr[],int Size){

		int arr2[]=new int[Size];

		for(int i=0;i<Size;i++){

			if(arr[i]%2==0){
				arr2[i]++;
			}
		}

		System.out.println("Now print array");
		for(int i=0;i<Size;i++){
			System.out.print(arr2[i]+" ");
		}
		System.out.println("");
	}

   public static void main(String[] args)throws IOException{
                BufferedReader br= new BufferedReader(new InputStreamReader(System.in));


                System.out.println("Enter Size of Array");
                int Size = Integer.parseInt(br.readLine());

		System.out.println("Enter Array");
		int[] arr = new int[Size];


		for(int i=0;i<Size;i++){
			arr[i]=Integer.parseInt(br.readLine());
		}

                Demo obj= new Demo();

               obj.check(arr,Size);


        }
}


