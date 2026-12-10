/**
 * ตัวละคร Mage มีค่าเริ่มต้นและ Skill แบบ Fireball
 */
public class Mage extends BaseCharacter {
    /**
 * Preconditions: ไม่มี
 * Postconditions: สร้าง Mage ด้วย HP 90, Magic Power 30, Defense 3,
 * Side Effects: สร้าง object และกำหนดค่าเริ่มต้นใน BaseCharacter
 */
    public Mage() {
        super(90, 30, 3, 10, 8);
    }

    /**
 * @param target ค่าที่ใช้ในเมธอด
 * Preconditions: target ควรไม่เป็น null และสามารถรับความเสียหายได้
 * Postconditions: คำนวณพลัง Fireball จาก magicPower * 2 และส่งความเสียหายให้ target
 * Side Effects: อาจลด HP ของ target และแสดงข้อความทาง Console
 */
    @Override
    public void useSkill(Character target) {
        double power = getStat("magicPower") * 2;
        System.out.println(getCharacterType() + " casts Fireball! (power " + power + ")");
        target.takeDamage(power);
    }
}
