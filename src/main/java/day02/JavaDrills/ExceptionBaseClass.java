package day02.JavaDrills;

public class ExceptionBaseClass  {
    public static void checkElementVisible(boolean isVisible)throws CustomExceptionLearning
    {

            if(isVisible==false)
            {
                throw new CustomExceptionLearning(
                        "Element not visible on page"
                );
            }

    }
    public static void main(String[] args)
    {
        try {
            checkElementVisible(false);
        } catch (CustomExceptionLearning e) {
            System.out.println(e.getMessage());
        }
    }
}
