package src.main.BasicQuestions;// Toggle String program

public class ToggleStringProgram {
    static void main() {

        String str = "SNeHa";
        String empty = "";

        char[] arr = str.toCharArray();
        for(int i=0;i<=arr.length-1;i++){
            if(Character.isUpperCase(arr[i])){
                empty = empty + Character.toString(arr[i]).toLowerCase();
            }
            else{
                empty =empty + Character.toString(arr[i]).toUpperCase();
            }
        }

        System.out.println(empty);

        // simple version

         String str = "Apple";
        String ans = "";
        char[] arr = str.replace(" ","").toCharArray();

        for(char c : arr){
            if(Character.isUpperCase(c)){
                ans = ans + Character.toLowerCase(c);
            }else{
                ans = ans + Character.toUpperCase(c);
            }
        }

        System.out.println(ans);
    }
}
