//Array to an pointer




#include<stdio.h>
void main(){
	int arr1[3]={10,20,30};
	int arr2[3]={40,50,60};

	int (*iparr)[3]={&arr1,&arr2};

	printf("%p\n",iparr[0]);
	printf("%p\n",iparr[1]);

         printf("%d\n",*(*(iparr[1])));              
	 printf("%d\n",*(*(iparr[0])));
}
