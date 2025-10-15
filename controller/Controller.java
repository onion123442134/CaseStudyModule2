package controller;

import entity.Pet;
import entity.PetDefinition;
import service.PetServiceInterface;
import service.PetStorage;

import java.util.List;
import java.util.Scanner;

public class Controller {
    private final PetServiceInterface service;
    private final Scanner sc = new Scanner(System.in);
    private String filePath;

    public Controller(PetServiceInterface service, String filePath) {
        this.service = service;
        this.filePath = filePath;
    }

    // Hiệu ứng load file bằng Thread
    public void loadData() {
        Thread loadingThread = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.print("🔄 Đang tải dữ liệu");
                try {
                    for (int i = 0; i < 6; i++) {
                        Thread.sleep(400);
                        System.out.print(".");
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println();
            }
        });

        loadingThread.start();

        List<Pet> pets = PetStorage.loadFromFile(filePath);
        for (Pet p : pets) {
            service.addPet(p);
        }

        try {
            loadingThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("✅ Dữ liệu đã được tải thành công từ " + filePath);
    }

    // Thread tự động lưu mỗi 1 phút
    public void startAutoSaveThread() {
        Thread autoSave = new Thread(new Runnable() {
            @Override
            public void run() {
                while (true) {
                    try {
                        Thread.sleep(60000);
                        PetStorage.saveToFile(filePath, service.getAllPets());
                        System.out.println("💾 Dữ liệu đã tự động lưu (" + filePath + ")");
                    } catch (InterruptedException e) {
                        break;
                    }
                }
            }
        });
        autoSave.setDaemon(true);
        autoSave.start();
    }

    public void menu() {
        int choice;
        do {
            System.out.println("\n===== 🐾 QUẢN LÝ THÚ CƯNG 🐾 =====");
            System.out.println("1. Thêm thú cưng");
            System.out.println("2. Hiển thị tất cả");
            System.out.println("3. Tìm kiếm theo tên");
            System.out.println("4. Cập nhật thông tin");
            System.out.println("5. Xóa thú cưng");
            System.out.println("6. Lưu dữ liệu (chọn đường dẫn)");
            System.out.println("7. Thống kê hệ thống");
            System.out.println("0. Thoát");
            System.out.print("👉 Chọn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addPet();
                    break;
                case 2:
                    showAll();
                    break;
                case 3:
                    searchPet();
                    break;
                case 4:
                    updatePet();
                    break;
                case 5:
                    deletePet();
                    break;
                case 6:
                    manualSave();
                    break;
                case 7:
                    showStatistics();
                    break;
                case 0:
                    System.out.println("👋 Tạm biệt!");
                    break;
                default:
                    System.out.println("❌ Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    private static final String[] VALID_TYPES = {"Chó", "Mèo", "Chim", "Cá", "Hamster","Lợn"};

    private boolean isValidType(String type) {
        for (String t : VALID_TYPES) {
            if (t.equalsIgnoreCase(type.trim())) return true;
        }
        return false;
    }

    private void addPet() {
        String id;
        while (true) {
            System.out.print("Nhập ID: ");
            id = sc.nextLine();
            if (service.findPetById(id) == null) break;
            else System.out.println("❌ ID đã tồn tại, vui lòng nhập ID khác!");
        }
        System.out.print("Nhập tên: ");
        String name = sc.nextLine();

        int age;
        while (true) {
            System.out.print("Nhập tuổi (1-9): ");
            try {
                age = Integer.parseInt(sc.nextLine());
                if (age >= 1 && age <= 9) break;
                else System.out.println("❌ Tuổi phải từ 1 đến 9!");
            } catch (NumberFormatException e) {
                System.out.println("❌ Vui lòng nhập số!");
            }
        }

        String type;
        while (true) {
            System.out.print("Nhập loại thú (Chó/Mèo/Chim/Cá/Hamster/Lợn): ");
            type = sc.nextLine();
            if (isValidType(type)) break;
            else System.out.println("❌ Loại thú không hợp lệ!");
        }

        PetDefinition def = new PetDefinition(type, 10);
        Pet pet = new Pet(id, name, age, def);
        service.addPet(pet);
        System.out.println("✅ Thêm thú cưng thành công!");
    }

    private void showAll() {
        List<Pet> pets = service.getAllPets();
        if (pets.isEmpty())
            System.out.println("⚠️ Chưa có thú cưng nào!");
        else {
            for (Pet p : pets) {
                System.out.println(p);
            }
        }
    }

    private void searchPet() {
        System.out.print("Nhập tên cần tìm: ");
        String name = sc.nextLine();
        List<Pet> found = service.searchByName(name);
        if (found.isEmpty())
            System.out.println("❌ Không tìm thấy thú nào!");
        else {
            for (Pet p : found) {
                System.out.println(p);
            }
        }
    }

    private void updatePet() {
        System.out.print("Nhập ID thú cần sửa: ");
        String id = sc.nextLine();
        if (service.findPetById(id) == null) {
            System.out.println("❌ Không tìm thấy ID!");
            return;
        }
        System.out.print("Tên mới: ");
        String newName = sc.nextLine();
        System.out.print("Tuổi mới: ");
        int newAge = Integer.parseInt(sc.nextLine());
        if (service.updatePet(id, newName, newAge))
            System.out.println("✅ Sửa thành công!");
        else
            System.out.println("❌ Tuổi không hợp lệ!");
    }

    private void deletePet() {
        System.out.print("Nhập ID thú cần xóa: ");
        String id = sc.nextLine();
        if (service.deletePet(id))
            System.out.println("🗑️ Xóa thành công!");
        else
            System.out.println("❌ Không tìm thấy ID!");
    }

    private void manualSave() {
        System.out.print("Nhập đường dẫn file muốn lưu (VD:pets.dat): ");
        String newPath = sc.nextLine();
        PetStorage.saveToFile(newPath, service.getAllPets());
        System.out.println("💾 Dữ liệu đã lưu tại: " + newPath);
        this.filePath = newPath;
    }

    private void showStatistics() {
        List<Pet> pets = service.getAllPets();
        if (pets.isEmpty()) {
            System.out.println("⚠️ Chưa có dữ liệu để thống kê!");
            return;
        }

        System.out.println("\n===== 📊 THỐNG KÊ HỆ THỐNG =====");

        // Tổng số thú
        System.out.println("🐾 Tổng số thú cưng: " + pets.size());

        // Gom nhóm theo loại
        java.util.Map<String, Integer> countByType = new java.util.HashMap<>();
        int totalAge = 0;
        int minAge = Integer.MAX_VALUE;
        int maxAge = Integer.MIN_VALUE;
        Pet youngest = null;
        Pet oldest = null;

        for (Pet p : pets) {
            String rawType = p.getDefinition().getType();
            String type = rawType.replaceAll("[_\\s]+", "");
            countByType.put(type, countByType.getOrDefault(type, 0) + 1);

            int age = p.getAge();
            totalAge += age;

            if (age < minAge) {
                minAge = age;
                youngest = p;
            }
            if (age > maxAge) {
                maxAge = age;
                oldest = p;
            }
        }

        // Thống kê loại
        System.out.println("\n🐶 Số lượng theo loại:");
        for (var entry : countByType.entrySet()) {
            double percent = (entry.getValue() * 100.0) / pets.size();
            System.out.printf("- %-10s: %2d (%.1f%%)%n", entry.getKey(), entry.getValue(), percent);
        }

        // Tuổi trung bình
        double avgAge = (double) totalAge / pets.size();
        System.out.printf("\n🎂 Tuổi trung bình: %.1f%n", avgAge);

        // Thú già nhất và trẻ nhất
        System.out.println("🏆 Già nhất: " + (oldest != null ? oldest.getName() + " (" + oldest.getAge() + " tuổi)" : "Không có"));
        System.out.println("🌱 Trẻ nhất: " + (youngest != null ? youngest.getName() + " (" + youngest.getAge() + " tuổi)" : "Không có"));

        System.out.println("=================================\n");
    }

}
