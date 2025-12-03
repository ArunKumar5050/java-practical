public class strings{
    public static void main(String[] args) {
        String str1 = "Hello java programing";
        System.out.println(str1.length());
        System.out.println(str1.toUpperCase());
        System.out.println(str1.toLowerCase());
        System.out.println(str1.substring(6, 12));
        System.out.println(str1.replace("java", "world"));
        System.out.println(str1.contains("java"));
        System.out.println(str1.charAt(6));
        System.out.println(str1.indexOf("programing"));
        System.out.println(str1.startsWith("Hello"));
        System.out.println(str1.endsWith("programing"));
        System.out.println(str1.trim());
        System.out.println(str1.concat(" in Java"));
        String str2 = "Hello java programing";
        System.out.println(str1.equals(str2));
        System.out.println(str1.equalsIgnoreCase("hello java programing"));
        
    }    
}