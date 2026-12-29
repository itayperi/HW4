package il.ac.tau.cs.software1.starfleet.model;

/*
 * A Cylon crew member: a robot that looks like a human.
 */
public class Cylon extends myCrewMember {

	private final int modelNumber;

	public Cylon(String name, int age, int yearsInService, int modelNumber) {
		super(name, age, yearsInService);
		this.modelNumber = modelNumber;
	}

	public int getModelNumber() {
		return modelNumber;
	}
}
