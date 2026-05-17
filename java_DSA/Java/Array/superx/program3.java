//Print The Fillowing Pattern


/*  D  C  B  A
    e  f  g  h
    F  E  D  C
    g  h  i  j   */


import java.io.*;

class Demo{



	 public static void main(String[] args)throws IOException{

                BufferedReader br= new BufferedReader(new InputStreamReader(System.in));


                System.out.println("Enter A no. of Rows");
                int row = Integer.parseInt(br.readLine());

                System.out.println("Enter A no. of column");
                int col = Integer.parseInt(br.readLine());


                for(int i=1;i<=row;i++){
		       int k=64+col+i-1;
		       int y=96+col+i-1;
	       	      for(int j=1;j<=col;j++){
			      
			      if(i%2!=0){
				      System.out.print((char)k);
				      k--;
			      }else{
				     // int y=97+col+i;
				      System.out.print((char)y);
				      y++;
			      }
		      }
		      System.out.println("");
		}

		 				

               



        }
}

