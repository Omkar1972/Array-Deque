import java.util.ArrayDeque;

public class Test {

	public static void main(String[] args) {
		
		ArrayDeque<Integer> ad=new ArrayDeque<Integer>();
		
		ad.push(10);
		ad.push(20);
		ad.push(30);
		
		System.out.println("Elements:-"+ad);
		
		System.out.println("pop Operation:-"+ad.pop());
		
		System.out.println("After pop operation:-"+ad);
	}

}
