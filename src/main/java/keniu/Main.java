package keniu;

import keniu.strategies.attacks.MagicAttackStrategy;
import keniu.strategies.attacks.MeleeAttackStrategy;
import keniu.strategies.attacks.RangedAttackStrategy;
import keniu.strategies.moves.FlyStrategy;
import keniu.strategies.moves.TeleportStrategy;
import keniu.strategies.moves.WalkStrategy;

public class Main {
    private static void showCharacter(Character character, String name) {
        System.out.println(name + ":");
        System.out.print("Move: ");
        character.performMove();
        System.out.print("Attack: ");
        character.performAttack();
        System.out.println();
    }

    public static void main(String[] args) {
        Character knight = new Character(new MeleeAttackStrategy(), new WalkStrategy());
        Character archer = new Character(new RangedAttackStrategy(), new WalkStrategy());
        Character dragon = new Character(new MeleeAttackStrategy(), new FlyStrategy());

        showCharacter(knight, "Knight");
        showCharacter(archer, "Archer");
        showCharacter(dragon, "Dragon");

        System.out.println("Changed knight: ");
        knight.setAttackStrategy(new MagicAttackStrategy());
        knight.setMoveStrategy(new TeleportStrategy());
        showCharacter(knight, "Knight");
    }
}
