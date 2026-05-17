/*  1  4   27
    4  27  16
    27 16  125 take a no of rows from user */

#include<stdio.h>
void main(){
	int row;

	printf("enter no of rows\n");
	scanf("%d",&row);

	for(int i=0;i<row;i++){
            int x=1+i;
	    for(int j=1;j<=row;j++){
		    if(x%2==0){
			    printf("%d ",x*x);
		    }else{
			    printf("%d ",x*x*x);
		    }
		    x++;
	    }
	    printf("\n");
	}
}

