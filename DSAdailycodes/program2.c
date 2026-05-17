// self refrrential structure


#include<stdio.h>
#include<string.h>

typedef struct company{
	int empcount;
       char name[10];
      float  rev;
    struct company *next;
}cmp;

void main(){
	
	cmp obj1,obj2,obj3;

	cmp *head=&obj1;

	head -> empcount=100;
	strcpy(head -> name,"Abhi");
	head -> rev =4.00;
	head -> next=&obj2;
       
	head ->next -> empcount=108;
	strcpy(head -> next -> name,"om");
	head -> next-> rev=7.00;
	head -> next -> next = &obj3;

	head ->next -> next -> empcount=109;
        strcpy(head -> next -> next ->name,"om");
        head -> next-> next -> rev=9.00;
        head -> next -> next -> next = NULL;

	//obj1
	
	printf("%d\n",head -> empcount);
	printf("%s\n",head -> name);
	printf("%f\n",head -> rev);

	//obj2
	printf("%d\n",head -> next -> empcount);
        printf("%s\n",head -> next -> name);
        printf("%f\n",head -> next -> rev);

	//obj3
	printf("%d\n",head -> next -> next -> empcount);
        printf("%s\n",head -> next -> next -> name);
        printf("%f\n",head -> next -> next -> rev);
}

