package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A bomber: a large and heavy battleship, with technicians that maintain its weapons.
 */
public class Bomber extends myBattleship {

	private static final int BASE_COST = 5000;
	private static final int DISCOUNT_DIVISOR = 10;

	private final int numberOfTechnicians;

	public Bomber(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers,
			List<Weapon> weapons, int numberOfTechnicians) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		this.numberOfTechnicians = numberOfTechnicians;
	}

	public int getNumberOfTechnicians() {
		return numberOfTechnicians;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return BASE_COST + getWeaponsCost() * (DISCOUNT_DIVISOR - numberOfTechnicians) / DISCOUNT_DIVISOR;
	}

	@Override
	public String toString() {
		return super.toString() + "\n\tNumberOfTechnicians=" + numberOfTechnicians;
	}
}
