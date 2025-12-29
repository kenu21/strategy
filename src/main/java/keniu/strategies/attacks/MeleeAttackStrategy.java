package keniu.strategies.attacks;

public class MeleeAttackStrategy implements AttackStrategy {
    @Override
    public void attack() {
        System.out.println("Attacks in close combat");
    }
}
