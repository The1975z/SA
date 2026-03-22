// ===== Main.java (ตัวอย่างการใช้งาน) =====
public class Main {
    public static void main(String[] args) {

        DormOwner owner = new DormOwner(1, "somchai", "somchai@email.com", "hashed123");

        // เรียก addDorm
        Dorm result = owner.addDorm(
            "หอพักสุขสันต์",
            "123 ถ.ฉลองกรุง ลาดกระบัง",
            4500.0,
            "SINGLE",
            List.of("WiFi", "เครื่องปรับอากาศ", "ที่จอดรถ"),
            "license_001.pdf"
        );

        // ตรวจสอบผลลัพธ์
        if (result != null) {
            System.out.println("AddDorm: success");
            System.out.println("Status: " + result.getStatus()); // PENDING
        } else {
            System.out.println("AddDorm: fail");
        }
    }
}
