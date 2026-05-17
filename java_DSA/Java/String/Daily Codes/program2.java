//identityHashcodes(where elements are going in heap or in scp)

class stringDemo{

	public static void main(String[] args){
		
		String str1= "core2web";
		String str2= new String("core2web");
		String str4= "core2web";

		System.out.println(str1);
		System.out.println(str2);
		System.out.println(str4);

		System.out.println(System.identityHashCode(str1));
		System.out.println(System.identityHashCode(str2));
		System.out.println(System.identityHashCode(str4));
		
	}
}
