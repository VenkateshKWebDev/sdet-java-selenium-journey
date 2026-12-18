package day02;

public class EdgeRunner extends BaseDriver {
    public EdgeRunner() {
        super("Edge");
    }
    @Override
    public void openUrl(String url) {
        System.out.println("[Edge] Navigating to: " + url);
    }
}
