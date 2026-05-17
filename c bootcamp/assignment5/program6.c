/*  =  =  =  =  =  =
    $  $  $  $  $  $
    @  @  @  @  @  @
    =  =  =  =  =  =
    $  $  $  $  $  $
    @  @  @  @  @  @  take a no of rows from user*/


#include<stdio.h>
void main(){
	int row;

	printf("enter a no of rows\n ");
	scanf("%d",&row);

	for(int i=1;i<=row;i++){
		for(int j=1;j<=row;j++){
			if(i%3==1){
				printf(" = ");
			}else if(i%3==2 ){
				printf(" $ ");
			}else if (i%3==0){
				printf(" @ ");
			}
		}
		printf("\n");
	}
}


