public class WalletSystem {
    public static void main(String[] args) {
        System.out.println("--- GIAO DỊCH NẠP TIỀN ---");
        // BUG 1: Khách hàng có 2.147 tỷ, nạp thêm 1 triệu
        long currentBalance = 2147000000L; 
        long depositAmount = 1000000L;
        if (depositAmount < 0) {
            System.out.println("Số tiền nạp không hợp lệ.");
            return;
        }
        if (depositAmount > Long.MAX_VALUE - currentBalance) {
            System.out.println("Số dư vượt quá giới hạn cho phép.");
        } else {
            long newBalance = currentBalance + depositAmount;
            System.out.println("Số dư sau khi nạp: " + newBalance + " VNĐ"); 
        }
        System.out.println("\n--- THỐNG KÊ CHI TIÊU ---");
        // BUG 2: Người dùng mới tinh, chưa từng chi tiêu
        long totalSpent = 0;
        long transactionCount = 0; 
        long averageSpent;
        if (transactionCount == 0) {
            averageSpent = 0;
        } else {
            averageSpent = totalSpent / transactionCount;
        }
        System.out.println("Chi tiêu trung bình mỗi giao dịch: " + averageSpent + " VNĐ");
        System.out.println("Chương trình kết thúc bình thường.");
    }
}