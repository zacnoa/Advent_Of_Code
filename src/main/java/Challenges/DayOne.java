package Challenges;

import java.util.Scanner;

public class DayOne {


    public static void dayOne(Scanner sc)
    {
        String regex="(?<=\\D)(?=\\d)";
        int password=0;
        int position=50;
        String line;
        while(true){

            line=sc.nextLine();
            if(line.isEmpty())
            {
                break;
            }
            String[] StringTokenizer=line.split(regex);
            int moveValue=Integer.parseInt(StringTokenizer[1]);
            if("R".equals(StringTokenizer[0]))
            {

                int fullCircles = (position + moveValue) / 100;
                password += fullCircles;

                position=(((position+moveValue)%100)+100)%100;

            }
            else if("L".equals(StringTokenizer[0])) {

                if(position<=moveValue) {

                    int fullCircles = ((moveValue-position)/100)+1;
                    if(position==0) password--;
                    password += fullCircles;
                }

                position = ((position - moveValue) % 100 + 100) % 100;

            }

        }

        System.out.println("Your password is: "+password);
    }



}
