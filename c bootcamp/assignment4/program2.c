/* 3  2  1
   c  b  a
   3  2  1
   c  b  a enter a no. of rows from user*/




#include<stdio.h>
void main(){
	int row;
        
	printf("enter a no.of rows\n");
	scanf("%d",&row);

	for(int i=1;i<=row;i++){
		char ch='a'+row-2;
		int x=row-1;
		for(int j=1;j<=row-1;j++){
			if(i%2==0){
				printf("%c ",ch);
				ch--;
			}else{
				printf("%d ",x);
                                x--;
			}
		}
		printf("\n");
	}
}
