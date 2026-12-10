/**
 * ตัวละคร Warrior มีค่าเริ่มต้นและ Skill แบบ Reflect Attack
 */
public class Warrior extends BaseCharacter {
    /**
 * Preconditions: ไม่มี
 * Postconditions: สร้าง Warrior ด้วย HP 150, Magic Power 5, Defense 10,
 * Side Effects: สร้าง object และกำหนดค่าเริ่มต้นใน BaseCharacter
 */
    public Warrior() {
        super(150, 5, 10, 8, 20);
    }

    /**
 * @param target ค่าที่ใช้ในเมธอด
 * Preconditions: target ควรไม่เป็น null และสามารถรับความเสียหายได้
 * Postconditions: คำนวณพลัง Reflect Attack จาก defense * 2 และส่งความเสียหายให้ target
 * Side Effects: อาจลด HP ของ target และแสดงข้อความทาง Console
 */
    @Override
    public void useSkill(Character target) {
        double power = getStat("defense") * 2;
        System.out.println(getCharacterType() + " uses Reflect Attack! (power " + power + ")");
        target.takeDamage(power);
    }
}
