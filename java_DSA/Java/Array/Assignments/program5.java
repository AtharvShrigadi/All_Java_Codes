// sum of even and odd elements in array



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

                int sum1=0;
                int sum2=0;

                for(int i=0;i<arr.length;i++){

                        if(arr[i]%2==0){

                                sum1=sum1+arr[i];
                        }else{
                                sum2=sum2+arr[i];
                        }


                }

                System.out.println("even sum= "+sum1);
                System.out.println("odd sum= "+sum2);
             }
}

