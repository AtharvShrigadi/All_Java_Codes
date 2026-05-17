//WAP find a min no in 3 no



#include<stdio.h>
void main(){
        int x,y,z;

       printf("enter a 1st no\n");
       scanf("%d",&x);
       printf("enter a 2nd no\n");
       scanf("%d",&y);
       printf("enter a 3rd no\n");
       scanf("%d",&z);

       if(x<y && x<z){
              printf("%d is min no.\n",x);
       }else if(y<x && y<z){
              printf("%d is a min no",y);
       }else{
             printf("%d is min no.\n",z);
       }
}

