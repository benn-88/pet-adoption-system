import java.util.ArrayList;

public class AdoptionManager {
    private ArrayList<Pet> pets = new ArrayList<>();
    private ArrayList<AdoptionRecord> records = new ArrayList<>();

    public AdoptionManager() {
        pets.add(new Cat("Soda"));
        pets.add(new Cat("Sugar"));
        pets.add(new Cat("Biu"));
        pets.add(new Cat("Kiwi"));

        pets.add(new Dog("Puddy"));
        pets.add(new Dog("Coco"));
        pets.add(new Dog("Peter"));
        pets.add(new Dog("Happy"));
    }

    // return objects pets of one type (cat / dog)
    public ArrayList<Pet> getPetsByType(String type) {
        ArrayList<Pet> result = new ArrayList<>();
        for (Pet p : pets) {
            if (p.getType().equals(type)) {
                result.add(p);
            }
        }
        return result;
    }

    // pass object to method -add a new record
    public void addRecord(AdoptionRecord record) {
        Pet pet = record.getPet();
        if (pet.isAdopted()) {
            throw new IllegalArgumentException(pet.getName() + " has been adopted.");
        }
        pet.setAdopted(true);
        records.add(record);
    }

    public void updateRecord(AdoptionRecord record, String name, String phone, Pet newPet) {
        Pet oldPet = record.getPet();
        if (newPet != oldPet) {
            if (newPet.isAdopted()) {
                throw new IllegalArgumentException(newPet.getName() + " has been adopted.");
            }
            
            oldPet.setAdopted(false);
            newPet.setAdopted(true);
            record.setPet(newPet);
        }
        
        record.getAdopter().setFullName(name);
        record.getAdopter().setPhone(phone);
    }

    public void removeRecord(AdoptionRecord record) {
        record.getPet().setAdopted(false);
        records.remove(record);
    }

    // search by adopter name or pet name (empty keyword = all records)
    public ArrayList<AdoptionRecord> search(String keyword) {
        ArrayList<AdoptionRecord> result = new ArrayList<>();
        String key = keyword.toLowerCase();
        for (AdoptionRecord r : records) {
            boolean matchAdopter = r.getAdopter().getFullName().toLowerCase().contains(key);
            boolean matchPet = r.getPet().getName().toLowerCase().contains(key);
            if (matchAdopter || matchPet) {
                result.add(r);
            }
        }
        return result;
    }

    //summary
    public int countByType(String type) {
        int count = 0;
        for (AdoptionRecord r : records) {
            if (r.getPet().getType().equals(type)) {
                count++;
            }
        }
        return count;
    }

    public int getTotalRecords() {
        return records.size();
    }
}