// this program try to interchange two employee object




class employee{

	int id;

	employee(int id1){

		this.id=id1;

	}
}

class check{

	void swap(employee obj1, employee obj2){

		employee temp;
		temp = obj1;
		obj1= obj2;
		obj2= temp;
            }
}

class passobjects{

	public static void main(String[] args){

		employee obj1 = new employee(10);
		employee obj2 = new employee(20);

		check obj = new check();

		System.out.println(obj1.id+"\t"+obj2.id);	
		
		obj.swap(obj1,obj2);

		System.out.println(obj1.id+"\t"+obj2.id);	
		
		System.out.println("Hashcode of obj1= "+ obj1.hashCode());	
		System.out.println("Hashcode of obj2=" + obj2.hashCode());	

	}


}


