// Unfinished exercise. The countdown loop is incomplete.

public class Methods {
    public static void main(String[] args) {
        printModuleDetails();
        System.out.println("I enjoy learning Java!");
        System.out.println();
        printLabTopic();
        printLabTopic();
        printModuleDetails();
        System.out.println("I enjoy learning Java!");
        System.out.println();
        printLabTopic();
        printLabTopic();

        int i = 5;
        while (i < 0) {
            System.out.print(i + " ");
            i--;
        }
    }

    public static void printModuleDetails() {
        System.out.println(" =================== ");
        System.out.println(" SETU ");
        System.out.println(" Software Systems Development ");
        System.out.println(" I enjoy learning Java! ");
        System.out.println(" Sep - Dec 2025 ");
        System.out.println(" =================== ");
    }

    public static void printLabTopic() {
        System.out.println(" Programming Fundamentals ");
    }
}
