import java.io.*;
import java.util.*;

public class PolynomialGaussian {

    // Decode value from any base
    static long decode(String value, int base) {
        long result = 0;
        for (char c : value.toCharArray()) {
            int digit = Character.isDigit(c) ? c - '0' : c - 'a' + 10;
            result = result * base + digit;
        }
        return result;
    }

    // Gaussian Elimination
    static double[] gaussian(double[][] mat, int n) {
        for (int i = 0; i < n; i++) {

            double pivot = mat[i][i];
            for (int j = 0; j <= n; j++)
                mat[i][j] /= pivot;

            for (int r = 0; r < n; r++) {
                if (r == i) continue;
                double factor = mat[r][i];
                for (int c = 0; c <= n; c++)
                    mat[r][c] -= factor * mat[i][c];
            }
        }

        double[] ans = new double[n];
        for (int i = 0; i < n; i++)
            ans[i] = mat[i][n];

        return ans;
    }

    public static void main(String[] args) throws Exception {

        // STEP 1: Read JSON file as plain text
        BufferedReader br = new BufferedReader(new FileReader("input.json"));
        String line;
        List<String> lines = new ArrayList<>();

        while ((line = br.readLine()) != null)
            lines.add(line.trim());

        br.close();

        // STEP 2: Extract k
        int k = 0;
        for (String s : lines) {
            if (s.contains("\"k\"")) {
                k = Integer.parseInt(s.replaceAll("[^0-9]", ""));
                break;
            }
        }

        int degree = k - 1;

        // STEP 3: Extract x, base, value
        List<Integer> x = new ArrayList<>();
        List<Long> y = new ArrayList<>();

        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).matches("\"\\d+\"\\s*:.*")) {

                int xi = Integer.parseInt(lines.get(i).replaceAll("[^0-9]", ""));
                int base = Integer.parseInt(lines.get(i + 1).replaceAll("[^0-9]", ""));
                String value = lines.get(i + 2).replaceAll("[^a-z0-9]", "");

                x.add(xi);
                y.add(decode(value, base));
            }
        }

        // STEP 4: Use only first k points
        double[][] mat = new double[k][k + 1];

        for (int i = 0; i < k; i++) {
            for (int p = 0; p < k; p++) {
                mat[i][p] = Math.pow(x.get(i), degree - p);
            }
            mat[i][k] = y.get(i);
        }

        // STEP 5: Solve
        double[] ans = gaussian(mat, k);

        System.out.println("Polynomial Coefficients:");
        for (int i = 0; i < ans.length; i++)
            System.out.println("Coefficient " + i + " = " + ans[i]);
    }
}