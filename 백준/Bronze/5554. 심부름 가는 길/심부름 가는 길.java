import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        int t = 0;
        t += Integer.parseInt(br.readLine());
        t += Integer.parseInt(br.readLine());
        t += Integer.parseInt(br.readLine());
        t += Integer.parseInt(br.readLine());

        System.out.println(t / 60);
        System.out.println(t % 60);
    }
}