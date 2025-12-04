package Challenges;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DayThree {

    public static void dayThree(Scanner sc) {

        String input;
        long total = 0;

        while (!(input = sc.nextLine()).isEmpty()) {

            List<Integer> digits = new ArrayList<>();
            for (char c : input.toCharArray()) digits.add(c - '0');


            List<Integer> best = pickBest12(digits);

            long value = 0;
            for (int d : best) value = value * 10 + d;

            total += value;
        }

        System.out.println("Total: " + total);
    }



    public static int bestPair(List<Integer> list) {


        int maxDigit = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) > maxDigit) {
                maxDigit = list.get(i);
            }
        }


        int maxIndex = -1;
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) == maxDigit) {
                maxIndex = i;
                break;
            }
        }


        if (maxIndex == -1) {
            int secondMax = -1;
            for (int x : list) {
                if (x != maxDigit && x > secondMax) {
                    secondMax = x;
                }
            }

            maxIndex = list.indexOf(secondMax);
            maxDigit = secondMax;
        }

        int second = 0;
        for (int i = maxIndex + 1; i < list.size(); i++) {
            if (list.get(i) > second) {
                second = list.get(i);
            }
        }

        return maxDigit * 10 + second;
    }

    public static List<Integer> pickBest12(List<Integer> list) {
        int toRemove = list.size() - 12;   // koliko smijemo odbaciti
        List<Integer> result = new ArrayList<>();

        for (int digit : list) {
            // dok imamo sto za odbacit i zadnji u rezultatu je manji od trenutnog
            while (toRemove > 0 && !result.isEmpty() && result.get(result.size() - 1) < digit) {
                result.remove(result.size() - 1);
                toRemove--;
            }
            result.add(digit);
        }

        // ako smo dodali previše, odreži na 12
        while (result.size() > 12) {
            result.remove(result.size() - 1);
        }

        return result;
    }

}
