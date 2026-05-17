#include<stdio.h>
void main(){
	int i;
	int ans=0,inpn;

	for(i=1;i<=5;i++){
          printf("enter #%d values\n",i);
          scanf("%d",&inpn);	
   	  ans = ans+inpn;
	}
          printf("ans=%d\n",ans);

}   

