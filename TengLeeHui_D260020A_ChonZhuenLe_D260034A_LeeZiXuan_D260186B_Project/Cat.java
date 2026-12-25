public class Cat extends Pet {
	
    public Cat(String name) { 
    	super(name);
    }

    public String getType() { 
    	return "Cat";
    }

    @Override
    public String getDetails() { 
    	return getName() + " (Cat)";
    }
}