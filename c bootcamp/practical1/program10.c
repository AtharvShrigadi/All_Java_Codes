//print variable are equal or not if not equal then print it difference


#include<stdio.h>
void main (){
        int ans;
	char var1,var2;
        printf("enter 1st var\n");
	scanf(" %c",&var1);
	printf("enter 2nd var\n");
	scanf(" %c",&var2);

        if(var1==var2 && var2==var1){
		printf("characters are equal\n");
            }else if(var1>var2){
		  ans=var1-var2;
		  printf("difference beteween %c and %c is %d\n",var1,var2,ans);
	    }else{

                ans=var2-var1;                                                
               	printf("difference beteween %c and %c is %d\n",var1,var2,ans);
	    }
}	
