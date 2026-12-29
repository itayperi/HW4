package il.ac.tau.cs.software1.starfleet.model;

/*
 * A regular, human crew member.
 */
public class CrewWoman extends myCrewMember {

	// Note the order of the parameters: the name is the last one
	public CrewWoman(int age, int yearsInService, String name) {
		super(name, age, yearsInService);
	}
}
