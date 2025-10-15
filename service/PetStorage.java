package service;

import entity.Pet;
import java.io.*;
import java.util.List;

public class PetStorage {
    public static void saveToFile(String path, List<Pet> pets) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(pets);
        } catch (IOException e) {
            System.err.println("❌ Lỗi khi lưu file: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Pet> loadFromFile(String path) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            return (List<Pet>) ois.readObject();
        } catch (Exception e) {
            System.err.println("⚠️ Không thể đọc dữ liệu, tạo file mới.");
            return new java.util.ArrayList<>();
        }
    }
}
