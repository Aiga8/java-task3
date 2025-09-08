public class Task3 {
    public static void main(String[] args) {
        final double ticketPrice = 1500;  // стоимость билета
        final int milesRate = 20;  // количество рублей за 1 милю
        int milesCount = (int) (ticketPrice / milesRate);
        System.out.println("Earned miles " + milesCount);
    }
}
