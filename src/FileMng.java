import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class FileMng {
  File save;
  Scanner scan;
  public FileMng() {
    try {
      save = new File("savestate");
      if (save.createNewFile()) {
        System.out.println("File created");
      }
    } catch (IOException e) {
      System.out.println("File not found");
      e.printStackTrace();
    }
  }

  public ArrayList<Date> load() {
    ArrayList<Date> dates = new ArrayList<Date>();
    try (Scanner scan = new Scanner(save)) {
      String fileContent = "";
      while (scan.hasNextLine()) {
        fileContent += scan.nextLine();
      }
      String[] data = fileContent.split(";");
      for (String date : data) {
        if (!date.equals("")) {
          dates.add(new Date(date));
        }
      }
    } catch (FileNotFoundException e) {
      System.out.println("File couldn't be loaded");
      e.printStackTrace();
    }
    return dates;
  }
  public boolean save(ArrayList<Date> dates) {
    if (save.delete()){
      try {
        save.createNewFile();
      } catch (IOException e) {
        System.out.println("File couldn't be remade");
        e.printStackTrace();
      }
    } else {
      System.out.println("File couldn't be emptied");
      return false;
    }
    try {
      FileWriter writer = new FileWriter(save);
      for (Date d : dates) {
        writer.write(d.saveState() + ";");
      }
      writer.close();
      System.out.println("File saved");
      return true;
    } catch (IOException e) {
      System.out.println("File couldn't be written");
      e.printStackTrace();
      return false;
    }
  }
}