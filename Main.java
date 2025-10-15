import controller.Controller;
import service.PetService;
import service.PetServiceInterface;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập đường dẫn file lưu dữ liệu: ");
        String path = sc.nextLine();

        PetServiceInterface service = new PetService();
        Controller controller = new Controller(service, path);

        controller.loadData();
        controller.startAutoSaveThread();
        controller.menu();
    }
}
