/* WAP to count of digitof given no
  ip=94211
  op=5 */


#include<stdio.h>
void main(){
	int x,count=0;

	printf("enetr a no.\n");
	scanf("%d",&x);
            
	int i=x;
	while(i!=0){
                 
		 count++;
		 i=i/10;
	}
	printf("%d\n",count);
}
