/**
 * Abstract class สำหรับอุปกรณ์ที่เพิ่ม/ลดค่า stat เดียว
 * applyEffect / removeEffect เขียนครั้งเดียวที่นี่
 */
public abstract class StatAccessory implements Accessory {
    private final String stat;
    private final double amount;
    private final String name;

    /**
 * @param name ค่าที่ใช้ในเมธอด
 * @param stat ค่าที่ใช้ในเมธอด
 * @param amount ค่าที่ใช้ในเมธอด
 * Preconditions: name และ stat ควรมีค่าเหมาะสม และ stat ต้องเป็นชื่อที่ Character รองรับ
 * Postconditions: กำหนด name, stat และ amount ให้กับ object
 * Side Effects: สร้าง object และเก็บข้อมูลอุปกรณ์
 */
    protected StatAccessory(String name, String stat, double amount) {
        this.name = name;
        this.stat = stat;
        this.amount = amount;
    }

    /**
 * @param character ค่าที่ใช้ในเมธอด
 * @param amount ค่าที่ใช้ในเมธอด
 * Preconditions: character ควรไม่เป็น null และ stat ต้องเป็นชื่อที่รองรับ
 * Postconditions: เรียก character.modifyStat(stat, amount) เพื่อปรับค่าสถานะ
 * Side Effects: เปลี่ยนค่าสถานะของ character
 */
    protected void increase(Character character, double amount) {
        character.modifyStat(stat, amount);
    }

    /**
 * @param character ค่าที่ใช้ในเมธอด
 * Preconditions: character ควรไม่เป็น null
 * Postconditions: เพิ่มค่าสถานะตามโบนัสที่เก็บไว้ใน amount
 * Side Effects: เปลี่ยนค่าสถานะของ character
 */
    @Override
    public void applyEffect(Character character) {
        increase(character, amount);
    }

    /**
 * @param character ค่าที่ใช้ในเมธอด
 * Preconditions: character ควรไม่เป็น null และควรเคยได้รับผลของอุปกรณ์นี้
 * Postconditions: ลดค่าสถานะลงเท่ากับ amount เพื่อยกเลิกโบนัส
 * Side Effects: เปลี่ยนค่าสถานะของ character
 */
    @Override
    public void removeEffect(Character character) {
        increase(character, -amount);
    }

    /**
 * Preconditions: ไม่มี
 * Postconditions: คืนคำอธิบายอุปกรณ์ในรูปแบบ name (+amount stat)
 * Side Effects: ไม่มีการเปลี่ยนแปลงข้อมูล
 */
    @Override
    public String getDescription() {
        return name + " (+" + amount + " " + stat + ")";
    }
}
