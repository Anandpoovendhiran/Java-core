import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Java8Streams {

    class Transaction {
        String day;
        double amount;
        Transaction(String day, double amount){
            this.day=day;
            this.amount=amount;
        }

        public String getDay() {
            return day;
        }

        public void setDay(String day) {
            this.day = day;
        }

        public double getAmount() {
            return amount;
        }

        public void setAmount(double amount) {
            this.amount = amount;
        }
    }
    List<Transaction> getTransactionList(){
       return Arrays.asList(new Transaction("monday",500),new Transaction("tuesday", 550)
        ,new Transaction("wednesday",800), new Transaction("monday",1900)
        ,new Transaction("tuesday", 800),new Transaction("friday", 650));
    }

    List<Integer> getIntegerList(){
        return Arrays.asList(1,3,56,89,114,56,7,98,913,216,3,56);
    }
    List<String> getStringList(){
        return Arrays.asList("I love Java!!","3Three","7Seven","madam");
    }
    List<Double> getDoubleList() { return Arrays.asList(23.4,87.9,12.4,3.3,32.4);}
    int arr[] ={5,32,4,21,54,3,2};
    List<Employee> employees() {return Arrays.asList(
            new Employee("John", "IT", 80000),
            new Employee("David", "IT", 95000),
            new Employee("Sara", "HR", 70000),
            new Employee("Mike", "HR", 85000),
            new Employee("Tom", "Finance", 90000)
    );}


    public void removeDublicates() {

        List<Integer> list0 = Arrays.asList(1,2,2,3,3,4);
        list0.stream().distinct().collect(Collectors.toList()).forEach(e ->
                System.out.println(e));
    }

    public  void findNumberStartWith1() {

        List<Integer> list1 = Arrays.asList(1,12,2,3,145,4);
        list1.stream()
                .filter(ele -> !String.valueOf(ele).startsWith("1"))
                .collect(Collectors.toList())
                .forEach(ele -> System.out.println(ele));
    }

    public void joinTwoStream() {
        List<Integer> list1 = Arrays.asList(1,2,3,4);
        List<Integer> list2 = Arrays.asList(5,6,7,8);
        Stream<List<Integer>> stream = Stream.of(list1,list2);
        stream.flatMap(ele -> ele.stream())
                .forEach(ele -> System.out.println(ele));
        Stream.concat(list1.stream(), list2.stream())
                .forEach(ele -> System.out.println(ele));


    }

    public void mergeTwoSortedListIntoSingleSortedArray() {
        List<Integer> list1 = Arrays.asList(1,2,98,4);
        List<Integer> list2 = Arrays.asList(5,6,7,8);
        Stream.concat(list1.stream(), list2.stream()).sorted()
                .collect(Collectors.toList())
                .forEach(ele -> System.out.println(ele));

    }

    public void listOfInegerContainsPrimeNumber() {
        getIntegerList().stream()
                .filter(ele -> {
                   return IntStream.rangeClosed(2,(int) Math.sqrt(ele)).noneMatch(el -> ele%el==0);
                }).collect(Collectors.toList()).forEach(System.out::println);


    }

    public  void listOfStringStartWithNumber() {
        getStringList()
                .stream()
                .filter(str -> str.charAt(0)-'0'>=0 && str.charAt(0)-'0'<=9)
                .collect(Collectors.toList()).forEach(System.out::println);
        //Character.isDigit()
    }

    public void palindromeOrnot() {
           getStringList().stream()
                   .filter(str ->
                       str.equalsIgnoreCase(new StringBuilder(str).reverse().toString()))
                   .forEach(System.out::println);

           getStringList().stream().filter(string ->IntStream.rangeClosed(0, string.length()/2)
                   .allMatch(i -> (char)string.charAt(i) == (char)string.charAt(string.length()-1-i)))
                   .forEach(System.out::println);
    }

    public void sortDouble() {
        double d[] = {1.1,54.3,2.3,44.5,99.9,234,5};
        Arrays.stream(d).boxed().sorted(Comparator.comparingDouble(Double::doubleValue).reversed())
                .forEach(System.out::println);

        Arrays.stream(d)
                .boxed()
                .sorted((a,b) -> a.compareTo(b))
                .forEach(System.out::println);
    }

    public void nthSmallest() {
        Arrays.stream(arr)
                .sorted()
                .skip(1)//n-1
                .findFirst()
                .ifPresent(System.out::println);
    }

    public void lastEleOfArray() {
        Arrays.stream(arr)
                .skip(arr.length-1)//n-1
                .findFirst()
                .ifPresent(System.out::println);
    }

    public void joinStrings() {
        String string = getStringList()
                .stream()
                .map(str -> "[" + str + "]")
                .collect(Collectors.joining(","));
        System.out.println(string);
    }

    public void firstTwoNumbers() {
        int result = getIntegerList()
                .stream()
                .limit(2)
                .collect(Collectors.summingInt(n -> n));
        System.out.println(result);

         int sum = getIntegerList()
                 .stream().limit(2)
                 .mapToInt(e -> e)
                 .sum();
         System.out.println(sum);
    }

    public void uniqueNumSum() {
        int arr[] = {5,5,2,3,3};
        int sum = Arrays.stream(arr)
                .distinct()
                .sum();
        System.out.println(sum);

        //v1
       double sumv1 = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting())
                ).entrySet()
                .stream()
                .filter(entry -> entry.getValue() ==1)
                .collect(Collectors.summingDouble(num -> num.getKey()));

       System.out.println(sumv1);
    }

    public void vowlesCount() {
        String str= "I love orange and apple";
        long count = Arrays.stream(str.split(" "))
                .filter(e -> {
                    if (e.chars().filter(ch -> "aeiou".indexOf(ch) != -1)
                            .count() >=3) return true;
                    else return false;
                })
                .count();
        System.out.println(count);

    }

    public void firstNonRepeatingChar() {
        String str = "swiss";
             str.chars()
                .mapToObj(i -> (char)i)
                .collect(Collectors.groupingBy(
                        w->w,
                        LinkedHashMap::new,
                        Collectors.counting()
                ))
                .entrySet()
                .stream().filter(entry-> entry.getValue() ==1)
                .findFirst()
                .ifPresent(e-> System.out.println(e.getKey()));

    }

    public void lengthWithThirdHighestLength() {
        getStringList()
                .stream()
                .sorted(Comparator.comparing(String::length).reversed())
                .skip(2)
                .forEach(System.out::println);
    }

    public void collectAmountPerDayForMonth(){
        getTransactionList().stream()
                .collect(Collectors.groupingBy(
                        Transaction::getDay,
                        Collectors.summingDouble(n->n.getAmount())
                )).forEach((key,value) -> System.out.println("Key:: " + key + "and value: " +value));
    }

    public void findIfDuplicatExist() {
        Set<Integer> set = new HashSet<>();
        boolean bool1 = getIntegerList()
                .stream()
                .anyMatch(e -> !set.add(e));
        System.out.println(bool1);

        boolean bool2 = getIntegerList()
                .stream()
                .distinct()
                .count() != getIntegerList().size();
        System.out.println(bool2);

    }

    public void eachCharCount() {
        String str= "apple";
        str.chars()
                .mapToObj(c-> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ))
                .forEach((key,value) -> System.out.println("Key: "+key+" value: "+value));
    }

    public void reverseEachWord(){
        String string = "I love java";
        string = Arrays.stream(string.split(" "))
                .map(str -> new StringBuilder(str).reverse().toString())
                .collect(Collectors.joining(" "));
        System.out.println(string);
    }
    public void intersectionOfTwoList(){}
        //filter one list contains another logic// retainAll method
    public void partitionEvenOddGroup() {
        getIntegerList()
                .stream()
                .collect(Collectors.partitioningBy(
                        e-> e%2==0
                ))
                .forEach((key,value) -> System.out.println(key+" : "+value));
        getIntegerList()
                .stream()
                .collect(Collectors.partitioningBy(
                        e-> e%2==0,
                        Collectors.summingInt(e->e)
                ))
                .forEach((key,value) -> System.out.println(key+" : "+value));
    }

    public void averageing(){
        getIntegerList()
                .stream()
                .mapToInt(e-> e)
                .average().ifPresent(System.out::println);
       double average = getIntegerList()
                .stream()
                .collect(Collectors.averagingInt(e->e));
       System.out.println(average);

    }
    public void sortByMultipleWords() {
        getTransactionList().stream()
                .sorted(Comparator.comparing(Transaction::getAmount)
                        .thenComparing(Comparator.comparing(Transaction::getDay)))
                .forEach(t -> System.out.println("amount: "+t.getAmount() +
                        "day: "+ t.getDay()));
    }

    public void findLongestString() {
        getStringList()
                .stream()
               // .sorted(Comparator.comparing(String::length).reversed())
                .sorted((a,b) -> b.length() - a.length())
                .findFirst()
                .ifPresent(System.out::println);
        getStringList().stream()
                .max(Comparator.comparingInt(String::length)).ifPresent(System.out::println);
        ;
    }

    public void anagrams() {
        String str1="ated"; String str2 = "eat";

        String bool = str1.chars()
                .mapToObj(obj -> (char)obj)
                .sorted(Comparator.naturalOrder())
                .map(ch -> String.valueOf(ch))
                .collect(Collectors.joining(""));
        String bool2 = str2.chars()
                .mapToObj(obj -> (char)obj)
                .sorted(Comparator.comparing(c->(char)c))
                .map(ch -> String.valueOf(ch))
                .collect(Collectors.joining(""));

            System.out.println(bool.equals(bool2));
    }

    public void allDigitSum() {
        int a=114;
        int sum = String.valueOf(a)
                .chars()
                .map(i -> i-48)
                .sum();
        System.out.println(sum);

    }

    public void mostRepeatedNumInList() {
        getIntegerList()
                .stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .max(Comparator.comparingLong(Map.Entry::getValue))
                .ifPresent(entry -> System.out.println(entry.getKey()));
    }

    public void mapPalindromePerKey() {
        getStringList()
                .stream()
                .collect(Collectors.toMap(
                        str -> str,
                        str -> str.equalsIgnoreCase(new StringBuilder(str).reverse().toString())
                ))
                .forEach((a,b) -> System.out.println("key: "+a+" value: "+b));
    }

    public void characterWithMinimumFrequency() {
        String str ="aabccddd";
        str.chars()
                .mapToObj(ch-> (char) ch)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .min(Comparator.comparing(Map.Entry::getValue))
                .ifPresent(e-> System.out.println(e.getKey()));
    }

    public void infiniteStream() {
        Stream<Integer> stream = Stream.iterate(2,n-> n<=10, n->n+2);
        stream.forEach(System.out::println);
    }

    public void fibnocii() {
        Stream.iterate(new int[]{0,1}, n-> new int[]{n[1],n[0]+n[1]})
                .limit(20)
                .map(num -> num[0])
                .forEach(System.out::println);
    }

    public void firstLongestWordInString() {
        String str ="I love Java and intelij ide";
        Arrays.stream(str.split(" "))
                .sorted(Comparator.comparing(String::length).reversed())
                .findFirst()
                .ifPresent(e -> System.out.println(e));

    }

    public void reversIntArray() {
        int arr[] = {1,2,3,4,5};
        IntStream.range(0,arr.length)
                .map(i -> arr[arr.length-1-i])
                .forEach(System.out::println);
    }

//transform and collect
    public void depwiseNames() {
        //joining names by each deparment
        employees().stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.mapping(
                                Employee::getName,
                                Collectors.joining(",")
                        )
                )).entrySet()
                .forEach(entry ->
                        System.out.println("dept:: "+ entry.getKey() + "names:: "+ entry.getValue()));
  // total each department salary after hike
        employees().stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.mapping(
                                e -> e.getSalary() + 10000,
                                Collectors.summingDouble(w -> w)
                        )
                )).entrySet()
                .forEach(entry ->
                        System.out.println("dept:: "+ entry.getKey() + "names:: "+ entry.getValue()));
// find max salary by each dept
        employees().stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.maxBy(
                                Comparator.comparing(Employee::getSalary)
                        )
                )).entrySet()
                .forEach(entry -> System.out.println(
                        "key: " + entry.getKey() + "value: "+ entry.getValue().get().getSalary()));
        //Convert grouped list to unmodifiable list.
        Map<String, List<Employee>> result =
                employees().stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.collectingAndThen(
                                        Collectors.toList(),
                                        Collections::unmodifiableList
                                )
                        ));
//Sort employees in each department by salary.
        Map<String, List<Employee>> result2 =
                employees().stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.collectingAndThen(
                                        Collectors.toList(),
                                        list -> list.stream()
                                                .sorted(Comparator.comparing(Employee::getSalary))
                                                .collect(Collectors.toList())
                                )
                        ));
 //Count distinct names per department.
        Map<String, Long> result4 =
                employees().stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.mapping(
                                        Employee::getName,
                                        Collectors.collectingAndThen(
                                                Collectors.toSet(),
                                                set -> (long) set.size()
                                        )
                                )
                        ));
    }

    public void findHighestAmountEachDay() {
        getTransactionList()
                .stream()
                .collect(Collectors.toMap(
                        k -> k.getDay(),
                        v-> v,
                        (existing,replacement) -> {
                            if (existing.amount>=replacement.amount) return existing;
                            else return replacement;
                        }
                ))
                .entrySet()
                .forEach(entry -> System.out.println("day:: "+ entry.getKey() + "amount:: "+ entry.getValue().amount));

        //Remove Optional from maxBy result.
        getTransactionList().stream()
                .collect(Collectors.groupingBy(
                        Transaction::getDay,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(Transaction::getAmount)),
                                Optional::get
                        )
                )).entrySet()
                .forEach(entry -> System.out.println("day:: "+ entry.getKey() + "amount:: "+ entry.getValue().amount));
    }
}
