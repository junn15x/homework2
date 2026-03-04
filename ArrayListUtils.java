import java.util.ArrayList;
import java.util.function.Predicate;

public class ArrayListUtils {
    //generic swap
    //accepts any time <T>
    public static <T> void swap(ArrayList<T> list, int index1, int index2){
        if (list == null || index1 < 0 || index1 >= list.size() || index2 < 0 || index2 >= list.size()){
            System.out.println("ERROR");
            return;
        }
        T temp = list.get(index1);
        list.set(index1, list.get(index2));
        list.set(index2, temp);
    }

    //generic find max
    //T must be comparable
    public static <T extends Comparable<T>> T findMax(ArrayList<T> list){
        if (list == null || list.isEmpty()){
            return null;
        }
        T max = list.get(0);
        for (int i = 1; i < list.size(); i++){
            if (list.get(i).compareTo(max) > 0){
                max = list.get(i);
            }
        }
        return max;
    }

    //filter generic
    //T accepts any type
    //Predicate yes or no condition
    public static <T> ArrayList<T> filter(ArrayList<T> list, Predicate<T> condition){
        ArrayList<T> filteredList = new ArrayList<>();
        if (list == null || condition == null){
            return filteredList;
        }
        for (int i = 0; i < list.size(); i++){
            if (condition.test(list.get(i))){
                filteredList.add(list.get(i));
            }
        }
        return filteredList;
    }

    //reverse generic
    //T accepts any type
    public static <T> void reverse(ArrayList<T> list){
        if (list == null || list.size() <= 1){
            System.out.println("ERROR");
            return;
        }
        int left = 0;
        int right = list.size() - 1;
        while (left < right){
            swap(list, left, right);
            left++;
            right--;
        }
    }

    //generic merge
    //T accepts any type
    public static <T> ArrayList<T> merge(ArrayList<T> list1, ArrayList<T> list2){
        ArrayList<T> mergedList = new ArrayList<>();
        if (list1 == null && list2 == null){
            System.out.println("ERROR");
            return mergedList;
        }
        if (list1 != null){
            mergedList.addAll(list1);
        }
        if (list2 != null){
            mergedList.addAll(list2);
        }
        return mergedList;
    }
    //NUMBERS

    //sum numbers
    //T accepts numbers and return it as doubles
    public static <T extends Number> double sum(ArrayList<T> numbers){
        if (numbers == null){
            System.out.println("ERROR");
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < numbers.size(); i++){
            sum += numbers.get(i).doubleValue();
        }
        return sum;
    }
    
    //average
    //accepts numbers and return as doubles
    public static <T extends Number> double average(ArrayList<T> numbers){
        if (numbers == null || numbers.isEmpty()){
            System.out.println("ERROR");
            return 0;
        }
        return sum(numbers) / numbers.size();
    }

    //filter numbers above threshold
    //T myst be a number and comparable
    public static <T extends Number & Comparable<T>> ArrayList<T> filterAbove(ArrayList<T> numbers, T threshold){
        ArrayList<T> results = new ArrayList<>();
        if (numbers == null || threshold == null){
            System.out.println("ERROR");
            return results;
        }
        for (int i = 0; i < numbers.size(); i++){
            if (numbers.get(i).compareTo(threshold) > 0){
                results.add(numbers.get(i));
            }
        }
        return results;
    }

     //wildcards
    //upper bound
    public static double sumNumbers(ArrayList<? extends Number> numbers){
        if (numbers == null){
            System.out.println("ERROR");
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < numbers.size(); i++){
            sum += numbers.get(i).doubleValue();
        }
        return sum;
    }

    //lower bound
    public static void addNumbers(ArrayList<? super Integer> list){
        if (list == null){
            System.out.println("ERROR");
            return;
        }
        list.add(1);
        list.add(2);
        list.add(3);
    }

    //unbounded wildcard
    public static void printList(ArrayList<?> list){
        if (list == null){
            System.out.println("ERROR");
            return;
        }
        for (int i = 0; i < list.size(); i++){
            System.out.println(list.get(i));
        }
    }
}
//upper bounded: use when you are reading from a list of numbers
//lower bounded: use when you are writing to a list can be Integer/numbers or objects
//unbounded: use when you dont mind what type of list you have. Accepts any ArrayList but can only read as object
