import dao.CustomDAO;
import model.Custom;
import java.util.List;

public class App {
    public static void main(String[] args) {
        CustomDAO customDAO = new CustomDAO();
        List<Custom> danhSach = customDAO.getAllCustomers();

        if (danhSach.isEmpty()) {
            System.out.println("Accessed successfully but board do not have Data (Or wrong path)");
        } else {
            System.out.println("=== Data from CUSTOM ===");
            for (Custom c : danhSach) {
                System.out.println(c);
            }
        }
    }
}