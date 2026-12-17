package vn.herius.personal;
public class TestVietnamese {
 static void check(String input,String mode,String expected){String s="";for(char c:input.toCharArray())s=VietnameseKeys.add(s,c,mode);if(!s.equals(expected))throw new AssertionError(input+": "+s+" != "+expected);}
 public static void main(String[] args){check("tieengs","Telex","tiếng");check("Vieetj","Telex","Việt");check("ddawng","Telex","đăng");check("chao2","VNI","chào");check("tie6ng1","VNI","tiếng");check("dd","Telex","đ");check("hoaf","Telex","hòa");check("quas","Telex","quá");System.out.println("8 Vietnamese regression tests passed");}
}