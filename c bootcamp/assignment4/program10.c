/* D4  C3  B2  A1
   A1  B2  C3  D4
   D4  C3  B2  A1
   A1  B2  C3  D4 take a no of rows from user */

#include<stdio.h>
void main(){
	int row,x;
	char ch,rch;

	printf("enter a no of rows\n");
	scanf("%d",&row);

	for(int i=1;i<=row;i++){
		ch='D';
	       rch='A';
	        x=row;
		for(int j=1;j<=row;j++){
			if(i%2!=0){
				printf("%c%d ",ch,x);
				ch--;
				x--;
			}else{
				printf("%c%d ",rch,j);
				rch++;
			}
		}
		   printf("\n");
	}
}



