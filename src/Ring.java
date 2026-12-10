/**
 * Ring เป็นอุปกรณ์ที่เพิ่ม Magic Power
 */
public class Ring extends StatAccessory {
    /**
 * @param amount ค่าที่ใช้ในเมธอด
 * Preconditions: amount ควรเป็นจำนวนโบนัส Magic Power ที่เหมาะสม
 * Postconditions: สร้าง Ring ที่เพิ่ม magicPower ตาม amount
 * Side Effects: สร้าง object และเก็บข้อมูลโบนัส
 */
    public Ring(double amount) { super("Ring", "magicPower", amount); }

    /**
 * @param character ค่าที่ใช้ในเมธอด
 * @param amount ค่าที่ใช้ในเมธอด
 * Preconditions: character ควรไม่เป็น null
 * Postconditions: เพิ่ม Magic Power ตาม amount ผ่านเมธอด increase()
 * Side Effects: เปลี่ยนค่า Magic Power ของ character
 */
    public void increaseMagicPower(Character character, double amount) {
        increase(character, amount);
    }
}
