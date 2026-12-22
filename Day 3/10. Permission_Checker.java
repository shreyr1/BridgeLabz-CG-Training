import java.util.Scanner;

class Permission_Checker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int permissionCode = sc.nextInt();
        boolean canView = (permissionCode & 1) != 0;
        boolean canEdit = (permissionCode & 2) != 0;
        boolean canDelete = (permissionCode & 4) != 0;
        System.out.printf("Code %d -> View: %s | Edit: %s | Delete: %s%n", permissionCode, canView ? "Yes" : "No", canEdit ? "Yes" : "No", canDelete ? "Yes" : "No");
    }
}
