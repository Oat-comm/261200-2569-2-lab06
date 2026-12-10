import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class รวมโค้ดที่ Warrior และ Mage ใช้ร่วมกัน เพื่อไม่ให้โค้ดซ้ำ
 */
public abstract class BaseCharacter implements Character {
    protected double health;
    protected double magicPower;
    protected double defense;
    protected double movementSpeed;
    protected double baseAttack;
    protected final List<Accessory> accessories = new ArrayList<>();

    /**
 * @param health ค่าที่ใช้ในเมธอด
 * @param magicPower ค่าที่ใช้ในเมธอด
 * @param defense ค่าที่ใช้ในเมธอด
 * @param movementSpeed ค่าที่ใช้ในเมธอด
 * @param baseAttack ค่าที่ใช้ในเมธอด
 * Preconditions: ค่าที่รับเข้ามาควรเป็นค่าสถานะเริ่มต้นที่เหมาะสม
 * Postconditions: กำหนดค่า health, magicPower, defense, movementSpeed และ baseAttack
 * Side Effects: กำหนดข้อมูลเริ่มต้นและสร้าง ArrayList สำหรับเก็บอุปกรณ์
 */
    protected BaseCharacter(double health, double magicPower,
                            double defense, double movementSpeed, double baseAttack) {
        this.health = health;
        this.magicPower = magicPower;
        this.defense = defense;
        this.movementSpeed = movementSpeed;
        this.baseAttack = baseAttack;
    }

    /**
 * Preconditions: object ต้องถูกสร้างแล้ว
 * Postconditions: คืนชื่อคลาสจริงของตัวละคร
 * Side Effects: ไม่มี
 */
    protected String getCharacterType() { return getClass().getSimpleName(); }

    /**
 * Preconditions: ไม่มี
 * Postconditions: คืน true เมื่อ health > 0 มิฉะนั้นคืน false
 * Side Effects: ไม่มี
 */
    public boolean isAlive() { return health > 0; }

    /**
 * หากตายแล้วจะไม่โจมตี
 * @param target ค่าที่ใช้ในเมธอด
 * Preconditions: target ควรไม่เป็น null
 * Postconditions: หากตัวละครยังมีชีวิต จะส่ง baseAttack ไปให้ target รับความเสียหาย
 * Side Effects: อาจลด HP ของ target และพิมพ์ข้อความทาง Console
 */
    @Override
    public void attack(Character target) {
        if (!isAlive()) {
            System.out.println(getCharacterType() + " is dead and cannot attack.");
            return;
        }
        System.out.println(getCharacterType() + " attacks for " + baseAttack + " damage!");
        target.takeDamage(baseAttack);
    }

    /**
 * โดย health จะไม่ต่ำกว่า 0
 * @param damage ค่าที่ใช้ในเมธอด
 * Preconditions: damage ควรเป็นค่าความเสียหายที่ไม่ติดลบ
 * Postconditions: คำนวณ actual = max(0, damage - defense) และลด health
 * Side Effects: เปลี่ยนค่า health และพิมพ์ข้อความผลความเสียหาย/HP
 */
    @Override
    public void takeDamage(double damage) {
        double actual = Math.max(0, damage - defense);
        health = Math.max(0, health - actual);
        System.out.println("  " + getCharacterType() + " takes " + actual + " damage (HP: " + health + ")");
        if (!isAlive()) System.out.println("  " + getCharacterType() + " has fallen!");
    }

    /**
 * @param accessory ค่าที่ใช้ในเมธอด
 * Preconditions: accessory ควรไม่เป็น null
 * Postconditions: เพิ่ม accessory ในรายการและเรียก applyEffect(this)
 * Side Effects: เปลี่ยนรายการอุปกรณ์และค่าสถานะ พร้อมพิมพ์ข้อความ
 * หมายเหตุ: implementation ปัจจุบันยังไม่ป้องกันการเพิ่มอุปกรณ์ชิ้นเดิมซ้ำ
 */
    @Override
    public void equipAccessory(Accessory accessory) {
        accessories.add(accessory);
        accessory.applyEffect(this);
        System.out.println(getCharacterType() + " equips " + accessory.getDescription());
    }

    /**
 * หากไม่พบอุปกรณ์จะไม่มีการเปลี่ยนแปลง
 * @param accessory ค่าที่ใช้ในเมธอด
 * Preconditions: accessory ควรไม่เป็น null
 * Postconditions: ถ้าลบ accessory จากรายการได้ จะเรียก removeEffect(this)
 * Side Effects: เมื่อถอดสำเร็จจะเปลี่ยนรายการอุปกรณ์และค่าสถานะ พร้อมพิมพ์ข้อความ
 */
    @Override
    public void unequipAccessory(Accessory accessory) {
        if (accessories.remove(accessory)) {
            accessory.removeEffect(this);
            System.out.println(getCharacterType() + " unequips " + accessory.getDescription());
        }
    }

    /**
 * หากชื่อสถานะไม่รองรับ
 * @param stat ค่าที่ใช้ในเมธอด
 * @param amount ค่าที่ใช้ในเมธอด
 * Preconditions: stat ควรเป็น health, magicPower, defense หรือ movementSpeed
 * Postconditions: เพิ่ม amount ให้สถานะที่ระบุ หรือโยน IllegalArgumentException
 * Side Effects: เปลี่ยนค่าสถานะของตัวละคร
 */
    @Override
    public void modifyStat(String stat, double amount) {
        switch (stat) {
            case "health":        health += amount; break;
            case "magicPower":    magicPower += amount; break;
            case "defense":       defense += amount; break;
            case "movementSpeed": movementSpeed += amount; break;
            default: throw new IllegalArgumentException("Unknown stat: " + stat);
        }
    }

    /**
 * หากชื่อสถานะไม่รองรับ
 * @param stat ค่าที่ใช้ในเมธอด
 * Preconditions: stat ควรเป็น health, magicPower, defense หรือ movementSpeed
 * Postconditions: คืนค่าของสถานะที่ระบุ หรือโยน IllegalArgumentException
 * Side Effects: ไม่มีการเปลี่ยนแปลงข้อมูล
 */
    @Override
    public double getStat(String stat) {
        switch (stat) {
            case "health":        return health;
            case "magicPower":    return magicPower;
            case "defense":       return defense;
            case "movementSpeed": return movementSpeed;
            default: throw new IllegalArgumentException("Unknown stat: " + stat);
        }
    }

    /**
 * Speed และจำนวนอุปกรณ์ที่สวมใส่
 * Preconditions: ไม่มี
 * Postconditions: คืน String สรุปประเภทตัวละคร HP, Magic Power, Defense,
 * Side Effects: ไม่มีการเปลี่ยนแปลงข้อมูล
 */
    @Override
    public String getStatus() {
        return String.format("%s [%s] HP=%.1f MagicPower=%.1f Defense=%.1f Speed=%.1f Accessories=%d",
                getCharacterType(), getClass().getSimpleName(), health, magicPower, defense,
                movementSpeed, accessories.size());
    }
}
