
public class Intro {

    public static void main(String args[]) {
        int monthDays[];
        monthDays = new int[12];

        monthDays[0] = 31;
        monthDays[1] = 28;
        monthDays[2] = 31;
        monthDays[3] = 30;
        monthDays[4] = 31;
        monthDays[5] = 30;
        monthDays[6] = 31;
        monthDays[7] = 31;
        monthDays[8] = 30;
        monthDays[9] = 31;
        monthDays[10] = 30;
        monthDays[11] = 31;




        String[] weekNames = new String[7];

        weekNames[0] = "Sunday";
        weekNames[1] = "Monday";
        weekNames[2] = "Tuesday";
        weekNames[3] = "Wednesday";
        weekNames[4] = "Thursday";
        weekNames[5] = "Friday";
        weekNames[6] = "Saturday";

        

        for(int i = 0; i < monthDays.length; i++){
            System.out.println(monthDays[i]);
        }

        for(String weekName : weekNames) {
            System.out.println(weekName);
        }

    }
}
