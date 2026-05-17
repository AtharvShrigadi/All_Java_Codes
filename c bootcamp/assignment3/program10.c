/*  D4 C3 B2 A1
    D4 C3 B2 A1
    D4 C3 B2 A1
    D4 C3 B2 A1 TAKE A NO. OF ROWS FROM USER*/




#include<stdio.h>
void main(){
	int row,x;
	char ch;

	printf("enter a no of rows\n");
	scanf("%d",&row);

	for(int i=1;i<=row;i++){
                ch='D';
	        x=row;	
		for(int j=1;j<=row;j++){
                     printf("%c%d ",ch,x);
		     ch--;
		     x--;	     
		     
		}
		printf("\n");
	}
}






			
