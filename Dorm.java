// ===== Dorm.java =====
public class Dorm {
    private int dormId;
    private String name;
    private String address;
    private double price;
    private String roomType;
    private List<String> facilities;
    private String licenseFile;
    private String status; // PENDING, APPROVED, REJECTED
    private DormOwner owner;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Dorm(String name, String address, double price,
                String roomType, List<String> facilities,
                String licenseFile, DormOwner owner) {
        this.name = name;
        this.address = address;
        this.price = price;
        this.roomType = roomType;
        this.facilities = facilities;
        this.licenseFile = licenseFile;
        this.owner = owner;
        this.status = "PENDING"; // ตั้ง status เริ่มต้นเป็น PENDING ทันที
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public boolean changeStatus(String newStatus) {
        List<String> validStatus = List.of("PENDING", "APPROVED", "REJECTED", "NEED_REVISION");
        if (!validStatus.contains(newStatus)) {
            return false;
        }
        this.status = newStatus;
        this.updatedAt = LocalDateTime.now();
        return true;
    }

    // Getters
    public String getStatus() {
         return status; 
    }
    public String getName()   {
         return name; 
    }
}