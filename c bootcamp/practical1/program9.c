//print divisors

#include<stdio.h>
void main (){
        int x=1,y=10,z,i;
        
        printf("enter a no\n");
        scanf("%d",&z);
        printf("divisor of %d are\n",z);

       for(i=x;i<=y;i++){
	       if(z%x==0){                                                                   
	            printf("%d\n",x);
           }		    
	           x++;
       }
}      
