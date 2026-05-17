//print addition of 5 array elements take values from user 



#include<stdio.h>
void main(){
	int iarr[5],sum=0;

	printf("enter a array elements\n");

	for(int i=0;i<5;i++){
		scanf("%d",&iarr[i]);
	}
       for(int i=0;i<5;i++){
	       sum=sum+iarr[i];
       }
       printf("addition of 5 array elemrnt is:%d\n",sum);
}
