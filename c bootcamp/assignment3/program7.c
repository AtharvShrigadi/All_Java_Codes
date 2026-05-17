/* 1   2   9   4
  25   6  49   8
  81  10  121  12
  169 14  225  16 take a no of rows from user */

#include<stdio.h>
void main(){
	int row,x=1;

	printf("Enter a no. of rows\n");
	scanf("%d",&row);

	for(int i=1;i<=row;i++){
		for(int j=1;j<=row;j++){
			if(x%2==0){
				printf(" %d ",x);
			}else{
				printf(" %d ",x*x);
			}
			x++;
		}
		printf("\n");
	}
}

