/* 1  4  3
   16 5  36
   7  64  9 take no of rows from user */



#include<stdio.h>
void main(){
	int row,x=1;

	printf("enter a no of rows\n");
	scanf("%d",&row);


	for(int i=1;i<=row;i++){
		for(int j=1;j<=row;j++){
			if(x%2==0){
				printf("%d ",x*x);
				
			}else{
				printf("%d ",x);
			}
			x++;
		}
		printf("\n");
	}
}




