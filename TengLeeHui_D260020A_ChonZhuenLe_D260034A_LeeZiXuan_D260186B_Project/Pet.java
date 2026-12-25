public class Pet {
	
    private String name;
    private boolean adopted;

    public Pet(String name) {
        this.name = name;
        this.adopted = false;
    }

    public String getName() { 
    	return name;
    }
    
    public boolean isAdopted() { 
    	return adopted;
    }
    
    public void setAdopted(boolean adopted) {
    	this.adopted = adopted; 
    }

    public String getType() {
    	 return "Pet"; 
    }

    public String getDetails() {
    	 return name; 
    }

    @Override
    public String toString() {
    	 return getDetails(); 
    }
}