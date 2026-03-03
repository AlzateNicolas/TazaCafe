import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());

        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            double r = Double.parseDouble(st.nextToken());
            double R = Double.parseDouble(st.nextToken());
            double h = Double.parseDouble(st.nextToken());

            TazaCafe taza = new TazaCafe(r, R, h);
            sb.append(String.format("%.9f\n", taza.alturaParaMitad()));
        }

        System.out.print(sb);
    }
}