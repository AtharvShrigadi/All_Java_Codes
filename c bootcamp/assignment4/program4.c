/*  I  H  G
    F  E  D
    C  B  A TAKE A NO OF ROWS FROM USER*/








#include<stdio.h>
void main(){
	int row;
       char ch='I';

	printf("enter no. of rows\n");
	scanf("%d",&row);

	for(int i=1;i<=row;i++){
		for(int j=1;j<=row;j++){
		    printf("%c ",ch);
		    ch--;
		}
		printf("\n");
	}
}
