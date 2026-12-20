public class ReverseWordsInSenWithNumAsItIs {

    static void main() {

        // Reverse words in a sentence - but keep numbers as it is
        // Character.isDigit();

        String str = "learning1 is2 easy3";

        String[] arr = str.toLowerCase().split(" ");

        for(String s : arr){
            char[] charArr = s.toCharArray();
            String rev ="";
            int count = 0;
            for(int i=charArr.length-1;i>=0;i--){
                if(Character.isDigit(charArr[i])){
                    continue;
                }
                rev = rev + charArr[i];
            }

            for(char c: charArr){
                if(Character.isDigit(c)){
                    rev = rev + c;
                }
            }

            System.out.print(rev+" ");
        }
    }
}
