// write a Program weather no. is Amstrong number or not




import java.io.*;

class Demo{


	public boolean  Amstrong(int num){

		int count=0;
		int i=num;
		int sum=0;
		int y=num;
		int x=num;

		while(i>0){

			count++;
			i=i/10;
		}
		
		//System.out.println(count);
		
		while(num>0){
			int mul=1;

			 x=num%10;
			for(int j=1;j<=count;j++){
				
				mul=mul*x;
				//sum=sum+mul;
			}
		        sum=sum+mul;
			num=num/10;
		}

		if(y==sum){

			return true;
		}else{

			return false;
		}
	}


	public static void main(String[] args)throws IOException{

                BufferedReader br= new BufferedReader(new InputStreamReader(System.in));


                System.out.println("Enter A no.");
                int num = Integer.parseInt(br.readLine());

                Demo obj= new Demo();

              boolean ret= obj.Amstrong(num);

	   if(ret==true){
		    System.out.println("It is a Amstrong no");
	    }else{
		    System.out.println("It is not a Amstrong no");
	    }

        }
}

