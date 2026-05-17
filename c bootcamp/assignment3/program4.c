/* A B C
   D E F
   G H I */// no of rows take from user


#include<stdio.h>
void main(){
	int row;
        char ch='A';

	printf("enter no. of rows\n");
	scanf("%d",&row);

	for(int i=1;i<=row;i++){
		for(int j=1;j<=row;j++){
			printf("%c ",ch);
			ch++;
		}
		printf("\n");
	}	

}	
