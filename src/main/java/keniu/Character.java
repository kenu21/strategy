package keniu;

import keniu.strategies.attacks.AttackStrategy;
import keniu.strategies.moves.MoveStrategy;

public class Character {
    private AttackStrategy attackStrategy;
    private MoveStrategy moveStrategy;

    public Character(AttackStrategy attackStrategy, MoveStrategy moveStrategy) {
        this.attackStrategy = attackStrategy;
        this.moveStrategy = moveStrategy;
    }

    public void performMove() {
        moveStrategy.move();
    }

    public void performAttack() {
        attackStrategy.attack();
    }

    public void setAttackStrategy(AttackStrategy attackStrategy) {
        this.attackStrategy = attackStrategy;
    }

    public void setMoveStrategy(MoveStrategy moveStrategy) {
        this.moveStrategy = moveStrategy;
    }
}
