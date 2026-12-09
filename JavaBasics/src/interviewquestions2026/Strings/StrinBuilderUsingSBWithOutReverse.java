package interviewquestions2026.Strings;

public class StrinBuilderUsingSBWithOutReverse {
    public static void main(String[] args) {
        String str = "Automation";
        StringBuilder sb = new StringBuilder();
        for(int i = str.length()-1;i>=0;i--){
            sb.append(str.charAt(i));
        }
        System.out.println(sb.toString());

    }
    
}
