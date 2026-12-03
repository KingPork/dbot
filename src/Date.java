public class Date {
  public String context;
  public char icon;
  public char clr;
  public int day, month;
  // No Weekly Monthly
  public char repeat;

  public Date(String state) {
    String[] states = state.split("_");
    icon    = states[0].charAt(0);
    clr     = states[1].charAt(0);
    day     = Integer.parseInt(states[2]);
    month   = Integer.parseInt(states[3]);
    repeat  = states[4].charAt(0);
    for (int i = 5; i < states.length; i++) {
      context += states[5];
    }
  }
  public String saveState() {
    return icon + "_" + clr + "_" + day + "_" + month + "_" + repeat + "_" + context;
  }
}