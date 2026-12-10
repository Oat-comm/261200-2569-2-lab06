/**
 * Interface กำหนดพฤติกรรมที่ตัวละครทุกประเภทต้องมี
 */
public interface Character {
    /**
     * Preconditions: target ต้องอ้างอิงถึงตัวละครเป้าหมายและไม่ควรเป็น null
     * Postconditions: ดำเนินการโจมตีเป้าหมายตาม implementation ของตัวละคร
     * Side Effects: อาจเปลี่ยน HP ของเป้าหมายและแสดงข้อความทาง Console
     */
    void attack(Character target);

    /**
     * Preconditions: damage ควรเป็นค่าความเสียหายที่ไม่ติดลบ
     * Postconditions: ตัวละครรับความเสียหายตามกฎใน implementation
     * Side Effects: อาจลด HP ของตัวละครและแสดงข้อความทาง Console
     */
    void takeDamage(double damage);

    /**
     * Preconditions: target ควรไม่เป็น null และเป็นเป้าหมายที่รับผล Skill ได้
     * Postconditions: ใช้ Skill เฉพาะของตัวละครกับเป้าหมาย
     * Side Effects: อาจเปลี่ยน HP ของเป้าหมายและแสดงข้อความทาง Console
     */
    void useSkill(Character target);

    /**
     * Preconditions: accessory ควรไม่เป็น null
     * Postconditions: เพิ่มอุปกรณ์และใช้ผลของอุปกรณ์กับตัวละคร
     * Side Effects: เปลี่ยนรายการอุปกรณ์และค่าสถานะของตัวละคร
     */
    void equipAccessory(Accessory accessory);

    /**
     * Preconditions: accessory ควรไม่เป็น null
     * Postconditions: หากพบอุปกรณ์ในรายการ จะถอดอุปกรณ์และยกเลิกผลของอุปกรณ์
     * Side Effects: อาจเปลี่ยนรายการอุปกรณ์และค่าสถานะของตัวละคร
     */
    void unequipAccessory(Accessory accessory);

    /**
     * Preconditions: stat ควรเป็นชื่อสถานะที่ระบบรองรับ
     * Postconditions: ปรับค่าสถานะตาม amount หรือเกิด IllegalArgumentException หากชื่อไม่ถูกต้อง
     * Side Effects: เปลี่ยนค่าสถานะของตัวละคร
     */
    void modifyStat(String stat, double amount);

    /**
     * Preconditions: stat ควรเป็นชื่อสถานะที่ระบบรองรับ
     * Postconditions: คืนค่าปัจจุบันของสถานะที่ระบุ
     * Side Effects: ไม่มีการเปลี่ยนแปลงข้อมูล
     */
    double getStat(String stat);

    /**
     * Preconditions: ไม่มีเงื่อนไขพิเศษ
     * Postconditions: คืนข้อความสรุปสถานะของตัวละคร
     * Side Effects: ไม่มีการเปลี่ยนแปลงข้อมูล
     */
    String getStatus();
}
