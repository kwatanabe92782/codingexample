package codingexample;

public class Main {

    private static final int BULKY_LENGTH = 150;
    private static final int BULKY_VOLUME = 1000000;
    private static final int OVERWEIGHT = 20;

    public static void main(String[] args) {
        
    }

    public String sort(int width, int height, int length, int mass)
    {
        if(width <= 0  || height <=0 || length <=0 || mass <=0)
            return "REJECTED";

        boolean isBulky = isBulky(width,height,length);
        boolean isHeavy = isHeavy(mass);

        if(!isBulky && !isHeavy)
        {
            return "STANDARD";
        }

        if(!isBulky || !isHeavy )
        {
            return "SPECIAL";
        }

        return "REJECTED";
    }

    private boolean isBulky(int width, int height, int length)
    {
        if(width >= BULKY_LENGTH || height >= BULKY_LENGTH || length >= BULKY_LENGTH)
            return true;

        return (width*height*length) >= BULKY_VOLUME;
    }

    private boolean isHeavy(int mass)
    {
        return mass >= OVERWEIGHT;
    }
}