/*1  3  5  
  7  9  11
 13 15  17 take a no of rows from user*/ 

#include<stdio.h>
void main(){
	int row,x=1;

	printf("enrer a no. of rows\n");
	scanf("%d",&row);

	for(int i=1;i<=row;i++){
		for(int j=1;j<=row;j++){
			printf(" %d ",x);
			x++;
			x++;
		}
		printf("\n");
	}
}

