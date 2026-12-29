package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myBattleship extends mySpaceship {

	private static final int COST_PER_CREW_MEMBER = 500;

	private final List<Weapon> weapons;

	protected myBattleship(String name, int commissionYear, float maximalSpeed,
			Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers);
		this.weapons = weapons;
	}

	public List<Weapon> getWeapon() {
		return weapons;
	}

	@Override
	public int getFirePower() {
		int firePower = super.getFirePower();
		for (Weapon weapon : weapons) {
			firePower += weapon.getFirePower();
		}
		return firePower;
	}

	protected int getWeaponsCost() {
		int cost = 0;
		for (Weapon weapon : weapons) {
			cost += weapon.getAnnualMaintenanceCost();
		}
		return cost;
	}

	protected int getEngineCost(int costPerSpeed) {
		return (int) (costPerSpeed * getMaximalSpeed());
	}

	protected int getCostWithCrewAndEngines(int baseCost, int costPerSpeed) {
		return baseCost + getWeaponsCost() + COST_PER_CREW_MEMBER * getCrewMembers().size()
				+ getEngineCost(costPerSpeed);
	}

	@Override
	public String toString() {
		return super.toString() + "\n\tWeaponArray=" + getWeapon();
	}
}
