/* 2  5   10
  17  26  37
  80  65  82 *///TAKE A NO OF ROWS FROM USER


#include<stdio.h>
void main(){
	int row,x=1;

	printf("enter a no of rows\n");
	scanf("%d",&row);

        for(int i=1;i<=row;i++){
		for(int j=1;j<=row;j++){
			printf(" %d ",x*x+1);
                        x++;	
		}
		printf("\n");
	}
}

