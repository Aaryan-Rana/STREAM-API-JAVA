import java.util.List;
import java.util.stream.Collectors;

public class StreamCollectDemo{
    public static void main(String[] args) {
        List<String> names = List.of("Asha", "Rahul", "Ananya", "Dev", "Aarav");
        List<String> namestartingwithA = names.stream()
        .filter(name -> name.startsWith("A"))
        .sorted()
        .collect(Collectors.toList());
        System.out.println(namestartingwithA);

    }
}