package lessen1;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        MeRecord myRecord = new MeRecord(1, 2, 3);
        System.out.println(myRecord);

        MyEnum myEnum = MyEnum.FIRST;
        System.out.println(myEnum);

        ArrayList<Integer> intList = new ArrayList<>(List.of(1,2,3,4,5,6,7));
//        Stream<Integer> integerStream = intList.stream();
//        Stream<Integer> filteredStream = integerStream.filter(x->x % 2 == 0);
//        filteredStream.forEach(System.out::println);

        intList.stream()
                .filter(x->x % 2 == 0)
                .forEach(System.out::println);
        var c = intList.stream()
                .filter(x -> x % 2 == 0)
                .map(String::valueOf)
                .collect(HashMap<String, Integer> :: new, ((stringIntegerMap, s) -> stringIntegerMap.put(integer.toString(), )));
        System.out.println(c);


    }
}
