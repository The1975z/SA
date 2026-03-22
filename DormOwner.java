public class DormOwner extends User
{

    public DormOwner(int userId, String username, String email, String hashedPassword) {
        super(userId, username, email, hashedPassword, "DORM_OWNER");
    }

    // addDorm() : Dorm
    public Dorm addDorm(String name, String address, double price,
                        String roomType, List<String> facilities,
                        String licenseFile) {

        // Step 1: Validate input ก่อน
        if (!validateInput(name, address, price, roomType, facilities, licenseFile)) {
            return null; // fail — คืน null ถ้า invalid
        }

        // Step 2: สร้าง Dorm object ใหม่ (status = PENDING อัตโนมัติใน constructor)
        Dorm newDorm = new Dorm(name, ,address price, roomType, facilities, licenseFile, this);

        // Step 3: คืน Dorm object กลับไป
        return newDorm;
    }

    // validateInput (private — ใช้ภายใน DormOwner เท่านั้น)
    private boolean validateInput(String name, String address, double price,
                                  String roomType, List<String> facilities,
                                  String licenseFile) {
        if (name == null || name.isBlank()) {
            return false;
        } else if (address == null || address.isBlank()) {
            return false;
        } else if (price <= 0) {
            return false;
        } else if (roomType == null || roomType.isBlank()) {
            return false;
        } else if (facilities == null || facilities.isEmpty()) {
            return false;
        } else if (licenseFile == null || licenseFile.isBlank()) {
            return false;
        } else {
            return true;
        }
    }

    // editDorm() : boolean
    public boolean editDorm(int dormId, String name, String address,
                            double price, String roomType,
                            List<String> facilities) {
        // implement ต่อได้
        return true;
    }

    // requestAd() : boolean
    public boolean requestAd(Dorm dorm, String title,
                             String description, String days) {
        // implement ต่อได้
        return true;
    }
}