import java.util.*;
import java.lang.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String[] m = new String[n];

        for (int i = 0; i < n; i++) {
            m[i] = sc.next();
        }

        int candidate = 0;

        // Find potential celebrity
        for (int i = 1; i < n; i++) {
            if (m[candidate].charAt(i) == '1') {
                candidate = i;
            }
        }

        // Verify candidate
        for (int i = 0; i < n; i++) {
            if (i == candidate) {
                continue;
            }

            if (m[i].charAt(candidate) != '1' ||
                m[candidate].charAt(i) != '0') {

                System.out.println(-1);
                return;
            }
        }

        System.out.println(candidate);
    }
}