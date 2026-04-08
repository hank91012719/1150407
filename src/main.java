public class Main {
  public static void main(String[] args) {
    int user = (int)(Math.random() * 4); // 0=老鼠 1=貓咪 2=狗 3=大象
    int computer = (int)(Math.random() * 4);
    System.out.println("你出: " + user);
    System.out.println("電腦出: " + computer);
    if (user == computer) {
      System.out.println("平手");
    } // && and 而且 || or 或者
    else if ((user == 1 && computer == 0) ||
             (user == 2 && computer == 1) ||
             (user == 3 && computer == 2) ||
             (user == 0 && computer == 3) ||
             (user == 2 && computer == 0) ||
             (user == 3 && computer == 1)) {
      System.out.println("你贏了");
    } 
    else {
      System.out.println("你輸了");
    }
  }
}