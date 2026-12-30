package ex13;

public class Hero {
    @Skill(value = "파이어볼", mp=30)
    public void fireball() {
        System.out.println("불꽃이 날아간다!!!");
    }

    @Skill("기본공격")
    public void attack() {
        System.out.println("칼을 휘두른다!");
    }

    @Skill(value = "휴식중", mp = 5)
    public void rest() {
        System.out.println("쉬는 중!!!");
    }
}
