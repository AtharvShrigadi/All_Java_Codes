// WAP print 1st ten natural no. in reverse order



import java.io.*;

class Demo{

        void Rnumbers(int num){

                if(num==0){
			return;                   
                }

		System.out.println(num);
		Rnumbers(--num);
                

        }

        public static void main(String[] args)throws IOException{

                BufferedReader br= new BufferedReader(new InputStreamReader(System.in));

                System.out.println("Enter no print");
                int num=Integer.parseInt(br.readLine());

                Demo obj=new Demo();

                obj.Rnumbers(num);
        }
}

