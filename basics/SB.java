public class SB {
    public static void main(String[] args) {
        StringBuilder builder = new StringBuilder();

        for(int i=0;i<26;i++){
            char cr = (char)('a'+i);
            builder.append(cr);
        }
        System.out.println(builder.toString());
        // System.out.println(builder.deleteCharAt(0));
        // System.out.println(builder.delete(0, 4));
        System.out.println(builder.insert(1, "e"));
    }
}
