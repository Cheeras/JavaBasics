package interviewquestions2026.Strings;
class CountOfAlphanuemeric {
public static void main(String[] args) {
String str = "!@#$%fdasf)*(&)*432312)(*000888";
int count=0;
for(int i=0;i<=str.length()-1;i++){
    if(Character.isDigit(str.charAt(i))){
        count++;
    }else if(Character.isLetter(str.charAt(i))){
        count++;
    }
}
System.out.println("Count of Alpahnuemeric characters "+count);
}
}