import java.util.*;

public class FrequencyPairsHashmap {

    public static void main(String[] args) {
        int[] num = {1,2,2,3,4,4,5,5,7,7,2,4,2,1};
        System.out.println(countFrequencies(num));
    }

    public static List<List<Integer>> countFrequencies(int[] nums){
        Map<Integer,Integer> frequencyMap = new HashMap<>();

         for(int num:nums){
             frequencyMap.put(num,frequencyMap.getOrDefault(num,0)+1);
         }

         List<List<Integer>> resultList = new ArrayList<>();
         for(Map.Entry<Integer,Integer> entry : frequencyMap.entrySet()){
             resultList.add(Arrays.asList(entry.getKey(),entry.getValue()));
        }

         return resultList;
    }

    // Also can use this solution if dont wnat to use getordefault

    /*public List<List<Integer>> countFrequencies(int[] nums) {
        // Step 1: create a map to store <element, frequency>
        Map<Integer, Integer> freqMap = new HashMap<>();

        // Step 2: iterate the array
        for (int num : nums) {
            if (!freqMap.containsKey(num)) {
                // if element not present → put with 1
                freqMap.put(num, 1);
            } else {
                // if already present → increment its count
                freqMap.put(num, freqMap.get(num) + 1);
            }
        }

        // Step 3: convert map entries to List<List<Integer>>
        List<List<Integer>> result = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            result.add(Arrays.asList(entry.getKey(), entry.getValue()));
        }

        return result;
    }*/


}
