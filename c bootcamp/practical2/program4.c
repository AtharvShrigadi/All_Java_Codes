//Wap to ptime no or not


#include<stdio.h>
void main(){
	int i,x,count=0;

	printf("enter a no\n");
	scanf("%d",&x);

        for(i=1;i<=x;i++){
		if(x%i==0){
	        count++;
		}
	}
     if(count<=2){
	     printf("%d is a  prime no\n",x);
     }else{
	     printf("%d is not  prime no\n",x);
     }

}	

