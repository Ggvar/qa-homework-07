public class StatusCheck {
    public static void main(String[] args) {
        int Status = 403;
        switch (Status) {
            case 200 -> System.out.println("OK");
            case 404 -> System.out.println("Not Found");
            case 403 -> System.out.println("Forbidden");
            case 500 -> System.out.println("Internal Server Error");
            default -> System.out.println("Another status");
        }
    }
}

