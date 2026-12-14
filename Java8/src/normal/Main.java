package normal;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        int[] arr={3,1,3,4,3};
        Set<Integer> set= Arrays.stream(arr).boxed().collect(Collectors.toSet());
        for(int e:set){
            System.out.println(e);
        }
    }
}
