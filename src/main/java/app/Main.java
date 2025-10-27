package app;

import java.io.BufferedReader;
import java.io.InputStreamReader;


public final class Main {
    public static void main(String[] args) throws Exception {
        Calculator calc = new Calculator();
        if (args.length > 0) {
            for (String expr : args) {
                System.out.println(calc.evaluate(expr));
            }
            return;
        }
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                System.out.println(calc.evaluate(line));
            }
        }
    }
}