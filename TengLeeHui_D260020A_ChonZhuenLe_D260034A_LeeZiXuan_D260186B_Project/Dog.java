public class Dog extends Pet {
	
    public Dog(String name) { 
    	super(name);
    }

    public String getType() { 
    	return "Dog"; 
    }

    public String getDetails() { 
    	return getName() + " (Dog)";
    }
}