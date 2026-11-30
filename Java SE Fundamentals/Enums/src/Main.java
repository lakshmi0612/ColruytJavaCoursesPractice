public class Main {
    public static void main(String[] args) {

        Enums.Days day1 = Enums.Days.MONDAY;
        Enums.Days day2 = Enums.Days.TUESDAY;
        Enums.Days day3 = Enums.Days.MONDAY;
        System.out.println(day1 == day2);

        if (day1 == day3) System.out.println("SAME DAY!!");

        switch (day1) {
            case MONDAY:
                System.out.println("monday");
                break;
            case TUESDAY:
                System.out.println("tuesday");
                break;
        }

        for (Enums.Days day : Enums.Days.values()) System.out.print(day + " ");
        System.out.println();
        Enums.Days day = Enums.Days.valueOf("FRIDAY");
        System.out.println(day);

        System.out.println(Enums.Days.TUESDAY.ordinal());

        Enums2.Level level = Enums2.Level.LOW;
        System.out.println(level.getPriority());


    }


}