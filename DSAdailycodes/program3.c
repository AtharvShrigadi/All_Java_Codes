//Print data from function


#include<stdio.h>
#include<stdlib.h>
#include<string.h>

typedef struct movie{
	int count;
       char Mname[20];
      float Tprice;
     struct movie*next;
}mv;

void accessData(mv*ptr){
                 
		printf("%d\n",ptr->count);
		printf("%s\n",ptr->Mname);
		printf("%f\n",ptr->Tprice);
		printf("%p\n",ptr->next);
}
void main(){

	mv *mv1=(mv*)malloc(sizeof(mv));

	mv *mv2=(mv*)malloc(sizeof(mv));

	mv *mv3=(mv*)malloc(sizeof(mv));
            
	mv1->count=3;
	strcpy(mv1->Mname,"Drishyam2");
	mv1->Tprice=700.00;
	mv1->next=mv2;

        mv2->count=2;
        strcpy(mv2->Mname,"Kantara");
        mv2->Tprice=500.00;
        mv2->next=mv3;
               
	mv3->count=5;
        strcpy(mv3->Mname,"Hanuman");
        mv3->Tprice=800.00;
        mv3->next=NULL;

	accessData(mv1);
	accessData(mv2);
	accessData(mv3);

}
