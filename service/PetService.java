package service;

import entity.Pet;
import java.util.ArrayList;
import java.util.List;

public class PetService implements PetServiceInterface {
    private final List<Pet> pets = new ArrayList<>();

    @Override
    public void addPet(Pet pet) {
        int idx = 0;
        while (idx < pets.size() && pets.get(idx).getId().compareToIgnoreCase(pet.getId()) < 0) {
            idx++;
        }
        pets.add(idx, pet);
    }

    @Override
    public Pet findPetById(String id) {
        for (Pet p : pets)
            if (p.getId().equalsIgnoreCase(id)) return p;
        return null;
    }

    @Override
    public List<Pet> searchByName(String name) {
        List<Pet> result = new ArrayList<>();
        for (Pet p : pets)
            if (p.getName().toLowerCase().contains(name.toLowerCase()))
                result.add(p);
        return result;
    }

    @Override
    public boolean updatePet(String id, String newName, int newAge) {
        Pet pet = findPetById(id);
        if (pet != null) {
            if (newAge < 0 || newAge > 9) return false;
            pet.setName(newName);
            pet.setAge(newAge);
            return true;
        }
        return false;
    }

    @Override
    public boolean deletePet(String id) {
        Pet pet = findPetById(id);
        if (pet != null) {
            pets.remove(pet);
            return true;
        }
        return false;
    }

    @Override
    public List<Pet> getAllPets() { return pets; }
}
