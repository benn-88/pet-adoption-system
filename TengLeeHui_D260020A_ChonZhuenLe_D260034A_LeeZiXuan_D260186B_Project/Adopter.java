public class Adopter {
	
    private String fullName;
    private String phone;

    public Adopter(String fullName, String phone) {
        this.fullName = fullName;
        this.phone = phone;
    }

    public String getFullName() {
    	return fullName; 
    }
    
    public String getPhone() { 
    	return phone; 
    }

    public void setFullName(String fullName) { 
    	this.fullName = fullName;
    }
    
    public void setPhone(String phone) { 
    	this.phone = phone; 
    }
}