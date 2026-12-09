public class DrawHangman {

    public static void draw(int mistakes) {
        switch(mistakes) {
            case 0 -> {
                System.out.println("""
                         +----+
                         |    |
                              |
                              |
                              |
                              |
                         =========
                        """);
            }
            case 1 -> {
                System.out.println("""
                         +----+
                         |    |
                         O    |
                              |
                              |
                              |
                         =========
                        """);
            }
            case 2-> {
                System.out.println("""
                         +----+
                         |    |
                         O    |
                         |    |
                              |
                              |
                         =========
                        """);
            }
            case 3 -> {
                System.out.println("""
                         +----+
                         |    |
                         O    |
                        /|    |
                              |
                              |
                         =========
                        """);
            }
            case 4 -> {
                System.out.println("""
                         +----+
                         |    |
                         O    |
                        /|\\   |
                              |
                              |
                         =========
                        """);
            }
            case 5-> {
                System.out.println("""
                         +----+
                         |    |
                         O    |
                        /|\\   |
                        /     |
                              |
                         =========
                        """);
            }
            case 6 -> {
                System.out.println("""
                         +----+
                         |    |
                         O    |
                        /|\\   |
                        / \\   |
                              |
                         =========
                        """);
            }
            default -> {
                System.out.println("Invalid hangman state!");
            }
        }
    }
}
