// reverse table of 11

#include<stdio.h>
 void main (){
         int x,y,z,ans=10,i;
         printf("enter a small  no.\n");
         scanf("%d",&x);
         printf("enter a grater  no.\n");
         scanf("%d",&y);
       
       for(i=y;i>=x;i--){
           z=ans*11;
           printf("%d\n",z);
           ans--;
       }
 }       
