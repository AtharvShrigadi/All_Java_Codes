// Print the Following Pattern


/*  A  b  C  d  E
    e  D  c  B
    B  c  D
    d  C
    C             */



import java.io.*;

class Demo{

	 public static void main(String[] args)throws IOException{

                BufferedReader br= new BufferedReader(new InputStreamReader(System.in));


                System.out.println("Enter A no. of Rows");
                int row = Integer.parseInt(br.readLine());

                System.out.println("Enter A no. of column");
                int col = Integer.parseInt(br.readLine());

                      int n=1;

                for(int i=1;i<=row;i++){
                       //int k=65;
		       //int y=97;
                      for(int j=1;j<=col;j++){

                              if(i%2!=0){
				      

				      if(j%2==1){
                                        System.out.print(" "+(char)(64+n));
                                        
				      }else{

					System.out.print(" "+(char)(96+n));
				     }
				     n++;
                              } else {
				     
				      n--;

                                   if(j%2==1){
					System.out.print(" "+(char)(96+n));
					
				   }else{
					   System.out.print(" "+(char)(64+n));
					   
				   }

                              }

		            
                      }
                      System.out.println("");
		      col--;
                }







        }
}




