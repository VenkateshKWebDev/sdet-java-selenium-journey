package day02;

public class Day02Runner {
    public static void main(String[] args)
    {
        BrowserActions runner=new ChromeRunner();
        runner.openUrl("https://www.saucedemo.com/");
        runner.closeBrowser();

        runner = new EdgeRunner();
        runner.openUrl("https://www.saucedemo.com/");
        runner.closeBrowser();
        validateTimeout(0);
    }
    public static void validateTimeout(int seconds)
    {
        try{
            if(seconds<=0){
                throw new IllegalArgumentException("Timeout must be greater than 0");
            }
            System.out.println("Timeout set to: "+seconds+"s");
        } catch(IllegalArgumentException e)
        {
            System.out.println("Caught Error: "+e.getMessage());
        }finally {
            System.out.println("Timeout Validation check completed.");
        }
    }
}
