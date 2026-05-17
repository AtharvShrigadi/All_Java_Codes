/* 0   3   8
   15  24  35
   48  63  81 take no of rows from user */



#include<stdio.h>
void main(){
	int row,x=0,y=3;

	printf("enter no of rows\n");
	scanf("%d",&row);

	for(int i=1;i<=row;i++){
		for(int j=1;j<=row;j++){
			
			printf("%d ",x);
			x=x+y;
			y++;
			y++;
		}
		printf("\n");
	}
}
