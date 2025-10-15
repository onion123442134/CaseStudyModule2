package entity;
import java.io.Serializable;

public class PetDefinition implements Serializable {
    private String type;
    private int energy;

    public PetDefinition(String type, int energy) {
        this.type = type;
        this.energy = energy;
    }

    public String getType() { return type; }
    public int getEnergy() { return energy; }
}
