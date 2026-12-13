package coding;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Interview_java_programs {

	public static void main(String[] args) {
		
		String str="Automation";
		
		Map<Character, Long> map = str.chars()
		.mapToObj(c -> (char)c)
		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		System.out.println(map);
		
		long count = str.chars().filter(Character::isAlphabetic).count();
		System.out.println(count);

	}
}
