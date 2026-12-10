/**
 * Shield เป็นอุปกรณ์ที่เพิ่ม Defense
 */
public class Shield extends StatAccessory {
    /**
 * @param amount ค่าที่ใช้ในเมธอด
 * Preconditions: amount ควรเป็นจำนวนโบนัส Defense ที่เหมาะสม
 * Postconditions: สร้าง Shield ที่เพิ่ม defense ตาม amount
 * Side Effects: สร้าง object และเก็บข้อมูลโบนัส
 */
    public Shield(double amount) { super("Shield", "defense", amount); }

    /**
 * @param character ค่าที่ใช้ในเมธอด
 * @param amount ค่าที่ใช้ในเมธอด
 * Preconditions: character ควรไม่เป็น null
 * Postconditions: เพิ่ม Defense ตาม amount ผ่านเมธอด increase()
 * Side Effects: เปลี่ยนค่า Defense ของ character
 */
    public void increaseDefense(Character character, double amount) {
        increase(character, amount);
    }
}
