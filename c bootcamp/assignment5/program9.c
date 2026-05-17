/* 0   1   1   2
   3   5   8   13
   21  34  55  89
  144 233 377 610 take no of rows from user */

#include<stdio.h>
void main(){
	int row,a=0,b=1,c=0;

	printf("enter a no of row\n");
	scanf("%d",&row);

	for(int i=1;i<=row;i++){
		for(int j=1;j<=row;j++){
			printf("%d ",c);
			a=b;
			b=c;
			c=a+b;
		}
		printf("\n");
	}
}
			
