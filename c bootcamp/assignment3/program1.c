//take a no. of rows from the user

#include<stdio.h>
void main() {
	int i,x,j,z=1;
           printf("enter no. of rows\n");
	   scanf("%d",&x);
           
	   for(i=0;i<=x-1;i++){
		 for(j=1;j<=x;j++){
			 printf(" %d ",i+j);
	           }
		  printf("\n");
	   }	  
	              	      
		 	

		
	   
}	   
