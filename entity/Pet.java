package entity;
import java.io.Serializable;

public class Pet implements Serializable {
    private String id;
    private String name;
    private int age;
    private PetDefinition definition;

    public Pet(String id, String name, int age, PetDefinition definition) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.definition = definition;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public PetDefinition getDefinition() { return definition; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return String.format("🐶 ID: %s | Tên: %s | Tuổi: %d | Loại: %s",
                id, name, age, definition.getType());
    }
}
