package Challenges;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class DayTwo {

    public static void dayTwo(Scanner sc) {


        String input = sc.nextLine();
        List<String> parsedInput = Arrays.asList(input.split(","));

        List<BigInteger> ranges = Arrays.stream(input.split(","))
                .flatMap(string -> Arrays.stream(string.split("-")))
                .map(BigInteger::new)
                .toList();

        BigInteger password = BigInteger.ZERO;
        for (Integer i = 0; i < ranges.size() - 1; i += 2) {
            for (BigInteger current = ranges.get(i); current.compareTo(ranges.get(i + 1)) <= 0; current = current.add(BigInteger.ONE)) {
                if (checkPassword(current.toString())) {
                    password = password.add(current);
                }
            }
        }

        System.out.println("Password: " + password);
    }


    public static boolean checkPassword(String password) {
        int len = password.length();


        for (int l = 1; l <= len / 2; l++) {

            if (len % l != 0) continue;

            String pattern = password.substring(0, l);
            boolean ok = true;


            for (int pos = l; pos < len; pos += l) {
                if (!password.substring(pos, pos + l).equals(pattern)) {
                    ok = false;
                    break;
                }
            }

            if (ok) return true;
        }

        return false;
    }



}