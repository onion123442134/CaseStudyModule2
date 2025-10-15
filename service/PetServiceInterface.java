package service;

import entity.Pet;
import java.util.List;

public interface PetServiceInterface {
    void addPet(Pet pet);
    Pet findPetById(String id);
    List<Pet> searchByName(String name);
    boolean updatePet(String id, String newName, int newAge);
    boolean deletePet(String id);
    List<Pet> getAllPets();
}
