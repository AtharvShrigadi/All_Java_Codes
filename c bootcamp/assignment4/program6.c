/* =  =  =  =
   $  $  $  $
   =  =  =  =
   $  $  $  $ */// take a no of rows from user



#include<stdio.h>
void main(){
	int row;
	
	printf("enter a no. of rows\n");
	scanf("%d",&row);

	for(int i=1;i<=row;i++){
		for(int j=1;j<=row+1;j++){
			if(i%2==0){
				printf("$ ");
			}else{
				printf("= ");
                       }
		}
		printf("\n");
	}
}

