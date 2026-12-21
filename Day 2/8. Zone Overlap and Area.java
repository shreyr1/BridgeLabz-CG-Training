import java.util.Scanner;

class Zone_Overlap_and_Area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();
        double x4 = sc.nextDouble();
        double y4 = sc.nextDouble();
        double overlapWidth = Math.min(x2, x4) - Math.max(x1, x3);
        double overlapHeight = Math.min(y2, y4) - Math.max(y1, y3);
        boolean overlaps = overlapWidth > 0 && overlapHeight > 0;
        double area = overlaps ? overlapWidth * overlapHeight : 0;
        System.out.printf("Zones Overlap: %s | Overlap Area: %.0f sq.m.%n", overlaps ? "Yes" : "No", area);
    }
}
