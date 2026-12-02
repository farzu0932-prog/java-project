package oopsjava;


//source-getters and setters


public class EncapsulationPGrm {
	
	private int id;
	private String sName;
	private int stAge;
	

	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
		System.out.println(id);
	}


	public String getsName() {
		return sName;
	}


	public void setsName(String sName) {
		this.sName = sName;
		System.out.println(sName);
	}


	public int getStAge() {
		return stAge;
	}


	public void setStAge(int stAge) {
		this.stAge = stAge;
		System.out.println(stAge);
	}


	public static void main(String[] args) {
		
     EncapsulationPGrm e=new EncapsulationPGrm();
     e.setId(121);
     //e.getId();
     
     e.setsName("HASNA");
     //e.getsName();
     
     e.setStAge(24);
     

	}

}
