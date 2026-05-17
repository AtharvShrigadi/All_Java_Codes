#include<stdio.h>
void main(){
	char y='A';
	double x=30.50;
        
        double *ptr1=&x;
	char *ptr2=&y;

	printf("%lf\n",x);
	printf("%c\n",y);

	printf("%lf\n",*ptr1);
	printf("%c\n",*ptr2);
}
             
