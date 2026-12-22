import java.time.LocalDate;

public class CurrentDate {
    public static void main(String[] args) {

        LocalDate date = LocalDate.now();

        System.out.println("Current Date = " + date.getDayOfMonth());
        System.out.println("Current Month = " + date.getMonthValue());
        System.out.println("Current Year = " + date.getYear());

    }
}