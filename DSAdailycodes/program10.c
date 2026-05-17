// 8 functions (singly linked list real time example)



#include<stdio.h>
#include<stdlib.h>

typedef struct cricketPlayer{
	     
	     int JerNo ;
	     char PName[20];
	     float avg;
	     struct cricketPlayer*next;
}cric;

cric*head=NULL;

cric* createNode(){
	     
	   cric*newNode=(cric*)malloc(sizeof(cric));

	   char ch;
           int i=0;

	   printf("Enter Jersey No.\n");
	   scanf("%d",&newNode->JerNo);
            
	   getchar();
	   printf("Player Name\n");
	   while((ch=getchar())!= '\n'){
		   (*newNode).PName[i]=ch;
		    i++; 
	}
	   

	   printf("Average\n");
	   scanf("%f",&newNode->avg);

	   newNode->next=NULL;

	   return newNode;
}

void addNode(){

	cric*newNode = createNode();

	if(head == NULL){
		head=newNode;
	}else{
		cric* temp = head;

		while(temp->next != NULL){

			temp = temp->next;
		}
		temp->next = newNode;
	}
}
void addFirst(){

	cric* newNode = createNode();
	
       	if(head == NULL){
                head=newNode;
        }else{
                 newNode->next = head;
		 head = newNode;
                }
	
}


int countNode(){
		
	int count=0;

	cric*temp=head;

	while(temp!=NULL){
		count++;
		temp=temp->next;
	}
	return count;
}
int AddAtPos(int pos){

	int count = countNode();
        
	if(pos<=0 || pos >= count+2){
		
		printf("no Nodes in linked list:\n");
		
		return -1;
		
	}else{
		if(pos == 1){

			addFirst();

		}else if(pos == count+1){

			addNode();

		}else{
			cric*newNode= createNode();
			
			cric*temp=head;


			while(pos-2){
				temp=temp->next;
				pos--;
			}

			newNode->next=temp->next;
			temp->next=newNode;

		}
		return 0;
	}
}

void deleteFirst(){

	if(head==NULL){
		printf("no Nodes in linked list:\n");
	}else{
		cric*temp = head;
		head = head->next;
		free(temp);
	}
}
void deleteLast(){

	
  
	if(head == NULL || head->next == NULL){

		deleteFirst();
	}else{
		cric* temp = head;

		while(temp->next->next != NULL){

			temp = temp->next;
		}

		free(temp->next);
		temp->next = NULL;
	}
}
int DeleteAtPos(int pos){

	        int count = countNode();

        if(pos>count || pos<=0){
                printf("enter a valid position:\n");

		return -1;

        }else{
                if(pos == 1){

                        deleteFirst();

                }else if(pos == count){

                        deleteLast();

                }else{
                        cric*temp1 = head;
                        cric*temp2 = NULL;


                        while(pos-2){

                                temp1 = temp1->next;
				pos--;
                        }
			temp2 = temp1->next;

			temp1->next = temp1->next->next;
			free(temp2);
		}
		return 0;
	}
}
void printLL(){

	if(head == NULL){
		printf("list is empty\n");
	}else{

	      cric* temp = head;

	    while(temp != NULL){

		printf("|%d|",temp -> JerNo);
		printf("|%s|",temp -> PName);
		printf("|%f|",temp -> avg);
                temp = temp->next;
	    }	
	      printf("\n");
	    
	}
}

void main(){
	
	char choice;

   do{
	   printf("1.addNode\n");
	   printf("2.addFirst\n");
	   printf("3.addAtPos\n");
	   printf("4.deleteFirst\n");
	   printf("5.deleteLast\n");
	   printf("6.deleteAtPos\n");
	   printf("7.countNode\n");
	   printf("8.printLL\n");
	   
	   int ch;
	   printf("Enter Choice\n");
	   scanf("%d",&ch);

	   switch(ch) {

		   case 1:
			   addNode();
			   break;
 		    
		   case 2:
                           addFirst();
                           break;
 
		   case 3:
			   {
			     int pos;
			     printf("enter position\n");
			     scanf("%d",&pos);

			     AddAtPos(pos);
			   }

                             break;

	           case 4:
                           deleteFirst ();
                           break;
		
	           case 5:
                           deleteLast();
                           break;

	           case 6:
			   {

			    int pos;
                            printf("enter position\n");
                            scanf("%d",&pos);

                             DeleteAtPos(pos);
		        }
                           break;

		   case 7:
                           countNode();
                           break;

	           case 8:
                           printLL();
                           break;

		   default :
                           
                           printf("wrong choice\n");
	   }

	      getchar();

	         printf("Do You Want To Continue\n");
	         scanf("%c",&choice);
            }while(choice=='y'||choice=='Y');
            
 }




