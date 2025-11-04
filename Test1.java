import java.util.ArrayDeque;

public class Test1 {

	public static void main(String[] args) {
		
		ArrayDeque<String> ad=new ArrayDeque<String>();
		
		ad.push("A");
		ad.addFirst("B");
		ad.addLast("C");
		
		System.out.println("Elements:-"+ad);
		
		System.out.println("First Element:-"+ad.getFirst());
		System.out.println("Last Element:-"+ad.getLast());
		
		ad.removeFirst();
		ad.removeLast();
		
		System.out.println("After Removing Elements:-"+ad);
	}

}
