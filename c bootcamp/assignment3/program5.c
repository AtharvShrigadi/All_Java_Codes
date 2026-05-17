/*A B C D
  B C D E
  C D E F
  D E F F ENTER NO OF ROW FROM USER */


#include<stdio.h>
void main(){
	int row;
	char ch='A';

	printf("enter no of rows\n");
	scanf("%d",&row);

	for(int i=1;i<=row;i++){
		for(int j=1;j<=row;j++){
                          printf("%c ",ch);
			  ch++; 
		}
		printf("\n");
		ch=ch-3;
		
		
	}
}
