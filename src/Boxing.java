public class Boxing {
    public static void main(String[] args){
        int primitiveInt = 10;
        Integer wrapperInt = Integer.valueOf(primitiveInt);
        System.out.println(wrapperInt);

        Integer wrapperInteger = 20;
        int primitiveIntt = wrapperInteger.intValue();
        System.out.println(primitiveIntt);

        Integer wrapperIntegerr = 30;
        int primitiveInnt = wrapperIntegerr;
        System.out.println(primitiveInnt);
    }
}
