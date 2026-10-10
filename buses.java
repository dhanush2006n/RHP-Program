
import java.io.*;
import java.util.*;

public class Main {
    static int numRanks;
    static long[] bitTree;

    static void update(int r, long val) {
        int idx = numRanks - r + 1;
        while (idx <= numRanks) {
            if (val > bitTree[idx]) {
                bitTree[idx] = val;
            }
            idx += idx & (-idx);
        }
    }

    static long query(int r) {
        int idx = numRanks - r + 1;
        long res = 0;
        while (idx > 0) {
            if (bitTree[idx] > res) {
                res = bitTree[idx];
            }
            idx -= idx & (-idx);
        }
        return res;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        long L = Long.parseLong(st.nextToken());
        long x = Long.parseLong(st.nextToken());
        long y = Long.parseLong(st.nextToken());

        int totalEvents = n + m;
        long[] eventCoord = new long[totalEvents];
        int[] eventType = new int[totalEvents];
        long[] eventVal = new long[totalEvents];
        int[] eventId = new int[totalEvents];
        long[] allVals = new long[totalEvents];
        int valIdx = 0;

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            long s = Long.parseLong(st.nextToken());
            long t = Long.parseLong(st.nextToken());
            long vPrime = (x - y) * t + y * s;
            eventCoord[i] = s;
            eventType[i] = 0;
            eventVal[i] = vPrime;
            eventId[i] = i;
            allVals[valIdx++] = vPrime;
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            long p = Long.parseLong(st.nextToken());
            long pPrime = x * p;
            eventCoord[n + i] = p;
            eventType[n + i] = 1;
            eventVal[n + i] = pPrime;
            eventId[n + i] = i;
            allVals[valIdx++] = pPrime;
        }

        Arrays.sort(allVals);
        int uniqueCount = 0;
        for (int i = 0; i < allVals.length; i++) {
            if (i == 0 || allVals[i] != allVals[i - 1]) {
                allVals[uniqueCount++] = allVals[i];
            }
        }
        allVals = Arrays.copyOf(allVals, uniqueCount);
        numRanks = uniqueCount;
        bitTree = new long[numRanks + 1];

        Integer[] pIndices = new Integer[totalEvents];
        for (int i = 0; i < totalEvents; i++) {
            pIndices[i] = i;
        }
        
        Arrays.sort(pIndices, new Comparator<Integer>() {
            @Override
            public int compare(Integer i1, Integer i2) {
                if (eventCoord[i1] != eventCoord[i2]) {
                    return Long.compare(eventCoord[i1], eventCoord[i2]);
                }
                if (eventType[i1] != eventType[i2]) {
                    return Integer.compare(eventType[i1], eventType[i2]);
                }
                if (eventType[i1] == 0) {
                    return Long.compare(eventVal[i2], eventVal[i1]);
                }
                return Integer.compare(eventId[i1], eventId[i2]);
            }
        });

        double[] answers = new double[m];

        for (int i = 0; i < totalEvents; i++) {
            int idx = pIndices[i];
            int r = Arrays.binarySearch(allVals, eventVal[idx]) + 1;
            if (eventType[idx] == 0) {
                long maxNext = query(r);
                long dp = Math.max(eventVal[idx], maxNext);
                update(r, dp);
            } else {
                long maxBus = query(r);
                long maxV = Math.max(eventVal[idx], maxBus);
                answers[eventId[idx]] = (double) (x * L - maxV) / (double) (x * y);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m; i++) {
            double val = answers[i];
            long integralPart = (long) val;
            sb.append(integralPart).append(".");
            double fractionalPart = val - integralPart;
            for (int d = 0; d < 10; d++) {
                fractionalPart *= 10;
                int digit = (int) fractionalPart;
                sb.append(digit);
                fractionalPart -= digit;
            }
            sb.append("\n");
        }
        System.out.print(sb);
    }
}
