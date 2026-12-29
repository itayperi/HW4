package il.ac.tau.cs.software1.starfleet.model;

public abstract class myCrewMember implements CrewMember {

	private final String name;
	private final int age;
	private final int yearsInService;

	protected myCrewMember(String name, int age, int yearsInService) {
		this.name = name;
		this.age = age;
		this.yearsInService = yearsInService;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public int getAge() {
		return age;
	}

	@Override
	public int getYearsInService() {
		return yearsInService;
	}

	@Override
	public boolean equals(Object other) {
		if (!(other instanceof CrewMember)) {
			return false;
		}
		CrewMember member = (CrewMember) other;
		return name.equals(member.getName());
	}

	@Override
	public int hashCode() {
		return name.hashCode();
	}
}
