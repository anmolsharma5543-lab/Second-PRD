
public class CodingTracker {

    public static void main(String[] args) {
        int day = 1;
        int totalAttemped = 0, totalSolved = 0, productiveDays = 0;
        double hours = 0;

        while (day <= 7) {
            system.out.println("Day: " + day);
            int attemped = 2;
            int solved = 2;
            hours += 2;
            totalAttemped += attemped;
            totalSolved += solved;
            if (attemped >= 2 && solved >= 1) {
                productiveDays++;
            }
            day++;

        }
        System.out.println("Total Attemped:" + totalAttemped);
        System.out.println("Total Solved:" + totalSolved);
        System.out.println("Total Hours: " + hours);
        System.out.println("Productive days:" + productiveDays);
    }
}
