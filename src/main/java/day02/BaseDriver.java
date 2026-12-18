package day02;

public abstract class BaseDriver implements BrowserActions {
    private String browserName;
    public BaseDriver(String browserName)
    {
        this.browserName=browserName;
    }
    public String getBrowserName(){
        return browserName;
    }
    @Override
    public void closeBrowser(){
        System.out.println("Closing "+ browserName +"browser.");
    }
}
