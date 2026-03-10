import java.util.*;
import java.util.stream.Collectors;

public class StreamPractice {
    public static void main(String[] args) {
        List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> evenNumbers = numbers1.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);

        List<String> strings1 = Arrays.asList("apple", "banana", "cherry", "grape");
        List<String> upperCaseStrings = strings1.stream()
                .map(s -> s.toUpperCase())
                .collect(Collectors.toList());
        System.out.println("Uppercase strings: " + upperCaseStrings);

        List<String> strings2 = Arrays.asList("Rahilya", "Elnura", "Azema", "Nurzat", "Aiturgan", "Saule");
        char startingLetter = 'A';
        long countStartingWithA = strings2.stream()
                .filter(s -> s.startsWith(String.valueOf(startingLetter)))
                .count();
        System.out.println("Strings starting with '" + startingLetter + "': " + countStartingWithA);

        List<Integer> numbers2 = Arrays.asList(5, 2, 8, 1, 9, 3, 7, 4, 6);
        List<Integer> descendingOrder = numbers2.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println("Numbers in descending order: " + descendingOrder);

        List<Integer> numbers3 = Arrays.asList(5, 2, 8, 1, 9, 3, 7, 4, 6);
        Optional<Integer> maxNumber = numbers3.stream().max(Integer::compareTo);
        Optional<Integer> minNumber = numbers3.stream().min(Integer::compareTo);
        System.out.println("Maximum number: " + maxNumber.orElse(null));
        System.out.println("Minimum number: " + minNumber.orElse(null));

        List<Integer> numbers4 = Arrays.asList(1, 2, 3, 2, 4, 5, 3, 6, 7, 5, 8);
        List<Integer> uniqueNumbers = numbers4.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Unique numbers: " + uniqueNumbers);

        List<String> strings3 = Arrays.asList("Java", "Python", "C++", "JavaScript");
        String concatenatedString = strings3.stream()
                .collect(Collectors.joining(", "));
        System.out.println("Concatenated string: " + concatenatedString);

        List<Student> students = Arrays.asList(
                new Student("Rahilya", "A1", 3.9),
                new Student("Elnura", "B2", 3.5),
                new Student("Azema", "A1", 4.0),
                new Student("Nurzat", "C3", 3.2),
                new Student("Aiturgan", "A1", 3.7),
                new Student("Saule", "B2", 3.8),
                new Student("Akmaral", "A1", 3.6),
                new Student("Bekzada", "C3", 3.4)
        );

        Map<String, List<Student>> studentsByGroup = students.stream()
                .collect(Collectors.groupingBy(s -> s.group));
        System.out.println("Students grouped by group:");
        studentsByGroup.forEach((group, studentList) ->
                System.out.println(group + ": " + studentList));

        double averageGpaAll = students.stream()
                .mapToDouble(s -> s.gpa)
                .average()
                .orElse(0.0);
        System.out.println("Average GPA of all students: " + averageGpaAll);

        List<Student> firstThreeHighGpa = students.stream()
                .filter(s -> s.gpa > 3.5)
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("First 3 students with GPA > 3.5: " + firstThreeHighGpa);

        long countHighGpa = students.stream()
                .filter(s -> s.gpa > 3.5)
                .count();
        System.out.println("Number of students with GPA > 3.5: " + countHighGpa);
    }
}

class Student {
    String name;
    String group;
    double gpa;

    public Student(String name, String group, double gpa) {
        this.name = name;
        this.group = group;
        this.gpa = gpa;
    }

    public String getName() { return name; }
    public String getGroup() { return group; }
    public double getGpa() { return gpa; }

    @Override
    public String toString() {
        return "Student{name='" + name + "', group='" + group + "', gpa=" + gpa + "}";
    }
}