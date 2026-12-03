import java.time.LocalTime;

public class Screen {
  String[][] screen;
  int xSize, ySize;

  public void add(String tex, int x, int y) {
    for (int i = 0; i < tex.length(); i++) {
      screen[x + i][y] = "" + tex.charAt(i);
    }
  }
  public void add(String tex, int x, int y, int b, char c) {
    for (int i = x; i < tex.length(); i++) {
      screen[i][y] = clr(b, c, "" + tex.charAt(i));
    }
  }
  public void lin(String s, int x, int y, int l) {
    for (int i = x; i < l + x; i++) {
      screen[i][y] = s;
    }
  }
  public void col(String s, int x, int y, int l) {
    for (int i = y; i < l + y; i++) {
      screen[x][i] = s;
    }
  }
  public void box(int b, int sX, int sY, int eX, int eY) {
    if (b == 1) {
      lin("═", sX, sY, 1 + eX - sX);
      col("║", sX, sY, 1 + eY - sY);
      lin("═", sX, eY, 1 + eX - sX);
      col("║", eX, sY, 1 + eY - sY);
      add("╔", sX, sY);
      add("╗", eX, sY);
      add("╚", sX, eY);
      add("╝", eX, eY);
    } else {
      lin("─", sX, sY, 1 + eX - sX);
      col("│", sX, sY, 1 + eY - sY);
      lin("─", sX, eY, 1 + eX - sX);
      col("│", eX, sY, 1 + eY - sY);
      add("┌", sX, sY);
      add("┐", eX, sY);
      add("└", sX, eY);
      add("┘", eX, eY);
    }
  }

  public Screen(int xSize, int ySize) {
    this.xSize = xSize;
    this.ySize = ySize;
    screen = new String[xSize][ySize];
    for (int i = 0; i < ySize; i++) {
      for (int j = 0; j < xSize; j++) {
        screen[j][i] = ".";
      }
    }
    // box(1, 0, 0, xSize -1 , ySize - 1);
    box(0, 0, 0, xSize-1, 4);
    box(0, 0, 4, xSize-1, 12);
    add("├", 0, 4);
    add("┤", xSize-1, 4);
  }

  public void print() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
    for (int i = 0; i < ySize; i++) {
      for (int j = 0; j < xSize; j++) {
        System.out.print(screen[j][i]);
      }
      System.out.println();
    }
  }

  public String nil = "\033[0m";
  public String clr(int bold, char c, String tex) {
    // normal 0 bold 1 // b0 w1 R2 G3 Y4 B5 P6 C7 g8
    String clrCode = "\033[" + bold + ";";
    switch (c) {
      case '0':  // black
        clrCode += "30m";
        break;
      case '1':  // gray
        clrCode += "90m";
        break;
      default: // white
        clrCode += "37m";
        break;
      case 'r':  // red
        clrCode += "31m";
        break;
      case 'g':  // green
        clrCode += "32m";
        break;
      case 'y':  // yellow
        clrCode += "33m";
        break;
      case 'b':  // blue
        clrCode += "34m";
        break;
      case 'p':  // purple
        clrCode += "35m";
        break;
      case 'c':  // cyan
        clrCode += "36m";
        break;
    }
    return clrCode + tex + nil;
  }
}

/*
 *  ░ ▒ ▓ █ ▄ ▌ ▐ ▀
 *  │ ─ ║ ═
 *  ┌┬┐ ╔╦╗
 *  ├┼┤ ╠╬╣
 *  └┴┘ ╚╩╝
 */