package src.main.BasicQuestions;

public class CountCharsInStr {

    static void main() {

        //Program to find frequency of a char in a String
        String str = "aooomon";
        char findCountForChar = 'a';
        int count = 0;

        char[] arr = str.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(arr[i] == findCountForChar){
                count++;
            }
        }
        System.out.println("Frequency of char:"+findCountForChar+" in : "+str+" is : "+count);

        //Program to find frequency of all characters in a String
        System.out.println("---------------");
        String name = "Java";
        char[] charArr = name.toCharArray(); //Alternative - str.charAt(index) instead if converting to array of chars

        for(int i=0;i<charArr.length;i++){
            int charCount = 0;
            for(int j=0;j<charArr.length;j++){
                if(charArr[i] == charArr[j]){
                    charCount++;
                }
            }
            System.out.println("Frequency of char: " + charArr[i] + " is : " + charCount);
        }

        //Program to find the one time occurring character in a String
        System.out.println("--------------");
        String prodcut = "through";

        for(int i=0;i<prodcut.length();i++){
            int oneC = 0;
            for(int j=0;j<prodcut.length();j++){
                if(prodcut.charAt(i) == prodcut.charAt(j)){
                    oneC++;
                }
            }
            if(oneC == 1){
                System.out.println("One time occring char in string: "+prodcut+" is: "+prodcut.charAt(i));
            }
        }

        // program to find frequency of each character in a string using streams API
          Map<Character, Long> res = str.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        res.forEach((ch,count)-> System.out.println(ch+" - "+count));

        // Using Map
         String str = "madam";

        char[] arr = str.toCharArray();

        Map<Character, Integer> map =new HashMap<>();

        for(char c :arr){
            map.put(c, map.getOrDefault(c, 0)+1);
        }

        map.forEach((key,value)->
        {System.out.print(key+" :");
            System.out.println(value);});

      // to find freq of one character - d - for loop
        int count =0;
        for(char ch : arr){
            if(ch == 'a'){
                count++;
            }
        }
        System.out.println(count);

        System.out.println("----------");
        Map<Character, Integer> res = map.entrySet()
                .stream()
                .filter(entry -> entry.getKey() == 'a')
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        System.out.println(res);

        String str1 = "swiss";

        char[] arr1 = str1.toCharArray();
        Map<Character, Integer> mapp = new LinkedHashMap<>();
        for(char c : arr1){
            mapp.put(c, mapp.getOrDefault(c, 0)+1);
        }

        System.out.println(mapp);

        for(Map.Entry<Character, Integer> entry : mapp.entrySet())
        {
            if(entry.getValue() == 1){
                System.out.println(entry.getKey());
                break;
            }
        }
    }
}
