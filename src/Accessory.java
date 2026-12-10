/**
 * Interface กำหนดพฤติกรรมที่อุปกรณ์ทุกประเภทต้องมี
 */
public interface Accessory {
    /**
     * Preconditions: character ควรไม่เป็น null
     * Postconditions: ใช้โบนัสของอุปกรณ์กับตัวละคร
     * Side Effects: อาจเปลี่ยนค่าสถานะของตัวละคร
     */
    void applyEffect(Character character);

    /**
     * Preconditions: character ควรไม่เป็น null และควรเคยได้รับผลของอุปกรณ์นี้
     * Postconditions: ยกเลิกโบนัสของอุปกรณ์ตาม implementation
     * Side Effects: อาจเปลี่ยนค่าสถานะของตัวละคร
     */
    void removeEffect(Character character);

    /**
     * Preconditions: ไม่มีเงื่อนไขพิเศษ
     * Postconditions: คืนข้อความอธิบายอุปกรณ์
     * Side Effects: ไม่มีการเปลี่ยนแปลงข้อมูล
     */
    String getDescription();
}
