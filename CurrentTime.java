import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class CurrentTime {
    public static void main(String[] args) {

        LocalTime time = LocalTime.now();

        DateTimeFormatter t12 = DateTimeFormatter.ofPattern("hh:mm:ss a");
        DateTimeFormatter t24 = DateTimeFormatter.ofPattern("HH:mm:ss");

        System.out.println("12 Hours Time = " + time.format(t12));
        System.out.println("24 Hours Time = " + time.format(t24));

    }
}