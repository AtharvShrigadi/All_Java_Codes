/*  4  4  4  4  4
    3  3  3  3  3
    2  2  2  2  2
    1  1  1  1  1 take a no. of rows from user*/





#include<stdio.h>
void main(){
	int row;

	printf("enter no. of rows\n");
	scanf("%d",&row);
        

	for(int i=row;i>=1;i--){
		
		for(int j=1;j<=row+1;j++){
			printf("%d ",i);
		}
		printf("\n");
		
	}
}
