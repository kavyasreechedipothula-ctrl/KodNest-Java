public class Methods {
    public static void main(String[] args) {
        String str = "KodNest Technologies";
        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());
        System.out.println(str.charAt(3));
        System.out.println(str.contains("Nest"));
        System.out.println(str.contains("nest"));
        System.out.println(str.startsWith("Kod"));
        System.out.println(str.startsWith("kod"));
        System.out.println(str.endsWith("gies"));
        System.out.println(str.endsWith("kod"));
        System.out.println(str.indexOf('k'));
        System.out.println(str.indexOf('e'));
        System.out.println(str.length());
        System.out.println(str.replace('e', 'A'));
        System.out.println(str.substring(5));
        System.out.println(str.substring(5, 14));
        System.out.println(str.trim());
    }
}