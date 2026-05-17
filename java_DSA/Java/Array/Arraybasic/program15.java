//Find A peak Element Which Is not smaller than its neighbour




import java.io.*;


class Demo{

	public int peakelement(int arr[]){

		for(int i=0;i<arr.length;i++){
			if(arr[i]>arr[i+1]){
				return arr[i];
			}
		}


		return -1;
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

                int ret =  obj.peakelement(arr);
		System.out.println("Peak Element is :"+ret);



        }

}

