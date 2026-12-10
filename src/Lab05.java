/**
 * คลาสสำหรับสาธิตการสร้างตัวละคร การสวมอุปกรณ์ และการต่อสู้
 */
public class Lab05 {
    /**
     * Preconditions: คลาสที่เกี่ยวข้องต้อง compile ได้; args อาจเป็น array ว่าง
     * Postconditions: สร้าง Warrior และ Mage สวมอุปกรณ์ ทดลองต่อสู้/ใช้ Skill
     * ถอดอุปกรณ์บางชิ้น และแสดงสถานะก่อนกับหลังการทำงาน
     * Side Effects: แสดงผลทาง Console และเปลี่ยนค่าสถานะของตัวละครระหว่างสาธิต
     */
    public static void main(String[] args) {
        Warrior warrior = new Warrior();
        Mage mage = new Mage();

        System.out.println("=== Initial status ===");
        System.out.println(warrior.getStatus());
        System.out.println(mage.getStatus());

        System.out.println("\n=== Equip accessories ===");
        Shield shield = new Shield(10);
        Ring ring = new Ring(20);
        Boots boots = new Boots(5);
        warrior.equipAccessory(shield);
        warrior.equipAccessory(boots);
        mage.equipAccessory(ring);
        mage.equipAccessory(boots);
        System.out.println(warrior.getStatus());
        System.out.println(mage.getStatus());

        System.out.println("\n=== Battle ===");
        warrior.attack(mage);
        mage.useSkill(warrior);
        warrior.useSkill(mage);
        mage.attack(warrior);

        System.out.println("\n=== Unequip ===");
        warrior.unequipAccessory(shield);
        mage.unequipAccessory(ring);

        System.out.println("\n=== Final status ===");
        System.out.println(warrior.getStatus());
        System.out.println(mage.getStatus());
    }
}
