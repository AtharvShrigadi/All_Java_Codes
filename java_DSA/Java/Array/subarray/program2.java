`/Subarray with given sum 



import java.io.*;
import java.util.*;


class Demo{


        ArrayList<Integer> subarray(int arr[],int k){

                int i=0,j=1;
                int sum= arr[0];

                ArrayList<Integer> arl= new ArrayList<>();

                while(i<=j){

                        if(sum==k){
                                arl.add(i+1);
                                arl.add(j);
                                return arl;
                        }if(sum<k){
                                sum=sum+arr[j];
                                j++;
                        }if(sum>k){
                                sum=sum-arr[i];
                                i++;
                        }
                }


                return arl;
        }



        public static void main(String[] args)throws IOException{

                BufferedReader br =new BufferedReader(new InputStreamReader(System.in));

                System.out.println("Enter Size of Array");
                int Size=Integer.parseInt(br.readLine());

                System.out.println("Enter Array");
                int arr[]=new int[Size];

                for(int i=0;i<arr.length;i++){

                        arr[i]=Integer.parseInt(br.readLine());
                }

                System.out.println("Enter Sum For checkin");
                int k= Integer.parseInt(br.readLine());

                Demo obj = new Demo();

                ArrayList <Integer> ret= obj.subarray(arr,k);

                System.out.println("Indexes Are:"+ret);
        }
}

