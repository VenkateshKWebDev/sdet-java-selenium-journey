package day02;

public class ChromeRunner extends BaseDriver {
    public ChromeRunner(){
        super("Chrome");
    }
    @Override
    public void openUrl(String url)
    {
        System.out.println("[Chrome] Navigating to: "+url);
    }
}
