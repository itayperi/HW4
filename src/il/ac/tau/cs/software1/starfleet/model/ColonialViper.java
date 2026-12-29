package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A colonial viper: a fast battleship whose crew members are all human.
 */
public class ColonialViper extends myBattleship {

	private static final int BASE_COST = 4000;
	private static final int ENGINE_COST_PER_SPEED = 500;

	public ColonialViper(String name, int commissionYear, float maximalSpeed, Set<CrewWoman> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return getCostWithCrewAndEngines(BASE_COST, ENGINE_COST_PER_SPEED);
	}
}
