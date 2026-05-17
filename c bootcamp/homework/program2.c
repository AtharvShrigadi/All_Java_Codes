//WAP print a character in beteween i to l

#include<stdio.h>
void main(){
	char var1,var2,i;
	printf("enter two variables\n");
	scanf(" %c  %c",&var1,&var2);

	for(i=var1;i<=var2;i++){
		printf(" %c\n",i);
	}
}		

