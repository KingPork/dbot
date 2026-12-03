public class Main {
  static boolean running = true;
  static Calendar calendar;
  
  public static void main(String[] args) {
    calendar = new Calendar();

    while (running) {
      running = calendar.update();
    }
  }
}