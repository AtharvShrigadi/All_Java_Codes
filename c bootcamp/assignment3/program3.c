/* 1 1 1 1
   2 2 2 2
   3 3 3 3
   4 4 4 4 *///take a no. of rows from user


#include<stdio.h>
void main(){
	int row;
	 printf("enter no of rows\n");
	 scanf("%d",&row);

	 for(int i=1;i<=row;i++){
		 for(int j=1;j<=row;j++){
			 printf("%d ",i);
	         }
                
               printf("\n");
	 }
}	 
