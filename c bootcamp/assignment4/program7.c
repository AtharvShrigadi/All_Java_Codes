/*   1    2    3    4
    25   36   49   64
    9    10   11   12
   169  196  225  256 take no of rows fronm user */


#include<stdio.h>
void main(){
	int row,x=1;

	printf("enter a no of rows\n");
	scanf("%d",&row);

	for(int i=1;i<=row;i++){
                for(int j=1;j<=row;j++){
		      if(i%2==1){
			      printf("%d ",x);
		      }else{
			      printf("%d ",x*x);
		      }
		      x++;
		}
		printf("\n");
	}
}

