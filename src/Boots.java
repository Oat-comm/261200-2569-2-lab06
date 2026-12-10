/**
 * Boots เป็นอุปกรณ์ที่เพิ่ม Movement Speed
 */
public class Boots extends StatAccessory {
    /**
 * @param amount ค่าที่ใช้ในเมธอด
 * Preconditions: amount ควรเป็นจำนวนโบนัส Movement Speed ที่เหมาะสม
 * Postconditions: สร้าง Boots ที่เพิ่ม movementSpeed ตาม amount
 * Side Effects: สร้าง object และเก็บข้อมูลโบนัส
 */
    public Boots(double amount) { super("Boots", "movementSpeed", amount); }

    /**
 * @param character ค่าที่ใช้ในเมธอด
 * @param amount ค่าที่ใช้ในเมธอด
 * Preconditions: character ควรไม่เป็น null
 * Postconditions: เพิ่ม Movement Speed ตาม amount ผ่านเมธอด increase()
 * Side Effects: เปลี่ยนค่า Movement Speed ของ character
 */
    public void increaseMovementSpeed(Character character, double amount) {
        increase(character, amount);
    }
}
