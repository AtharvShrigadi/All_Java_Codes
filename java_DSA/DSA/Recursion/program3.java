//Wap print the sum of n natural numbers



import java.io.*;

class Demo{

        int numbers(int num,int i){

                if(i<=num){
                    System.out.println(i);
                    numbers(num,++i);
                }

                return 1;

        }

        public static void main(String[] args)throws IOException{

                BufferedReader br= new BufferedReader(new InputStreamReader(System.in));

                System.out.println("Enter no print");
                int num=Integer.parseInt(br.readLine());

                Demo obj=new Demo();

                int ret =obj.numbers(num,1);
        }
}

