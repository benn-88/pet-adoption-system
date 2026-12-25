public class AdoptionRecord {
	
    private Adopter adopter;
    private Pet pet;

    public AdoptionRecord(Adopter adopter, Pet pet) {
        this.adopter = adopter;
        this.pet = pet;
    }

    public Adopter getAdopter() { 
    	return adopter; 
    }
    
    public Pet getPet() { 
    	return pet; 
    }

    public void setPet(Pet pet) { 
    	this.pet = pet; 
    }

    public String toString() {
        return adopter.getFullName() + ", " + pet.getDetails();
    }
}