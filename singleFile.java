import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        LinkedHashMap<Integer, Integer> freqMap = new LinkedHashMap<>();
        
        for (int i = 0; i < N; i++) {
            int key = sc.nextInt();
            freqMap.put(key, freqMap.getOrDefault(key, 0) + 1);
        }

        StringBuilder sb = new StringBuilder();
        int maxFreq = 0, mode = Integer.MAX_VALUE;
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            sb.append(entry.getKey()).append(":").append(entry.getValue()).append(" ");
            if (entry.getValue() > maxFreq || (entry.getValue() == maxFreq && entry.getKey() < mode)) {
                maxFreq = entry.getValue();
                mode = entry.getKey();
            }
        }
        System.out.println(sb.toString().trim());
        System.out.println(mode);
        
        sc.close();
    }
}
