// 8 functions (Doubly Linked List)



#include<stdio.h>
#include<stdlib.h>

typedef struct demo{
	     
	     struct demo*prev;
	     int data;
	     struct demo*next;
}demo;

demo*head=NULL;

demo* createNode(){
	     
	   demo*newNode=(demo*)malloc(sizeof(demo));

	   newNode->prev=NULL; 

	   printf("Enter Data\n");
	   scanf("%d",&newNode->data);

	   newNode->next=NULL;

	   return newNode;
}

void addNode(){

	demo*newNode = createNode();

	if(head == NULL){
		head=newNode;
	}else{
		demo* temp = head;

		while(temp->next != NULL){

			temp = temp->next;
		}
		temp->next = newNode;
		newNode->prev=temp;
	}
}
void addFirst(){

	demo* newNode = createNode();
	
       	if(head == NULL){
                head=newNode;
        }else{
                 newNode->next = head;
		 head->prev = newNode;			 
		 head = newNode;
                }
	
}


int countNode(){
		
	int count=0;

	demo*temp=head;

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
			demo*newNode= createNode();
			
			demo*temp=head;


			while(pos-2){
				temp=temp->next;
				pos--;
			}

			newNode->next=temp->next;
			newNode->prev = temp;
			temp->next=newNode;

		}
		return 0;
	}
}

void deleteFirst(){

	if(head==NULL){
		printf("no Nodes in linked list:\n");
	}else{
		demo*temp = head;
		head = head->next;
		head->prev = NULL;
		free(temp);
	}
}
void deleteLast(){

	
  
	if(head == NULL || head->next == NULL){

		deleteFirst();
	}else{
		demo* temp = head;

		while(temp->next->next != NULL){                 // while(temp->next != NULL){								
								//              temp=temp->next;
			temp = temp->next;			//     }
		}						//	temp->prev->next=NULL;
								//	free(temp);   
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
                        demo*temp = head;
                        
                        while(pos-2){

                                temp = temp->next;
				pos--;
                        }
			temp = temp->next;

			temp->next = temp->next->next;
			free(temp->next);
			temp->next->prev=temp;
		}
		return 0;
	}
}
void printLL(){

	if(head == NULL){
		printf("list is empty\n");
	}else{

	      demo* temp = head;

	    while(temp != NULL){

		printf("|%d|",temp -> data);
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
           printf("3.AddAtPos\n");
           printf("4.deleteFirst\n");
           printf("5.deleteLast\n");
           printf("6.DeleteAtPos\n");
           printf("7.countNode\n");
           printf("8.printLL\n");

	   
	   int ch;
	   printf("Enter Choice\n ");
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


