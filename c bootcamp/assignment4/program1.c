/* 4  3  2  1
   
   5  4  3  2

   6  5  4  3

   7  6  5  4 take a no of rows from user */


#include<stdio.h>
void main(){
	int row,x;

            
	     printf("enter a no. of rows\n");
	     scanf("%d",&row);

             for(int i=0;i<=row-1;i++){
		     x=row+i;
		     for(int j=1;j<=row;j++){
                         printf("%d ",x);
			 x--;
                     }
		     printf("\n");
	     }
}

