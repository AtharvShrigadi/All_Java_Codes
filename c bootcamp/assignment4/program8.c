/*  18  16  14
    12  10  8
    6   4   2 take no of rows form user */

#include<stdio.h>
void main(){
	int row,x=0;

	printf("enter no of rows\n");
	scanf("%d",&row);
        
        x=row*6;	
	for(int i=1;i<row;i++){
		for(int j=1;j<=row;j++){
			printf("%d ",x);
		        x=x-2;
		}
		printf("\n");
	}
}
