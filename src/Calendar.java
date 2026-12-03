import java.util.ArrayList;
import java.util.Scanner;

public class Calendar {
  FileMng fileMng;
  ArrayList<Date> dates;
  Screen screen;
  Scanner scan;

  public Calendar() {
    fileMng = new FileMng();
    dates = fileMng.load();
    screen = new Screen(60, 30);
    scan = new Scanner(System.in);
  }

  public boolean update() {
    screen.print();

    System.out.print("- ");
    String[] input = scan.nextLine().split(" ");

    switch(input[0]) {
      case "a":
        dates.add(new Date(""));
        return true;
      case "e":
        fileMng.save(dates);
        return false;
      default:
        return true;
    }
  }
}