import java.util.*;

public class MAPP {

    public static void main(String[] args)
	{
		Map<Integer, String> map = new HashMap<>();
		
		map.put(1,"Cherry");
		map.put(2,"Mango");
		map.put(3, "Banana");
		
		System.out.println(map.get(2));
		
		System.out.println(map.containsKey(2));
		System.out.println(map.containsValue("Banana"));
		
		map.remove(3);
		
		System.out.println(map);
	}
}

    