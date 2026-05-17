//ArrayList


import java.util.*;
class IteratorDemo{

	public static void main(String[] args){

		ArrayList<String>  arl = new ArrayList<>();

		arl.add("Kanha");
		arl.add("Rahul");
		arl.add("Ashish");

		Iterator it = arl.iterator();

		while(it.hasNext()){

			if("Rahul".equals(it.next())){
				it.remove();
				System.out.println(it.next());
			}
		}
			System.out.println(arl);
	}
}

