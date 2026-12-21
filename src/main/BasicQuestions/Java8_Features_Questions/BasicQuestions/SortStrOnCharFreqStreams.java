public class SortStrOnCharFreqStreams{
  public static void main(String[] args){

    // Sort string on char freq

        String str = "apple";

        // using streams

        // sorted string in ASC order - based on char freq
        str.chars()
                .mapToObj(ch->(char)ch)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Comparator.comparingLong(Map.Entry::getValue))
                .forEach(entry -> {
                    for(int i=1;i<=entry.getValue();i++){
                        System.out.print(entry.getKey());
                    }
                });

        System.out.println();
        System.out.println("-------------");

        // sorted string in DECS order - based on char freq
        str.chars()
                .mapToObj(ch -> (char)ch)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<Character, Long>comparingByValue().reversed())
                .forEach(entry ->{
                        for(int i=1;i<=entry.getValue();i++){
                            System.out.print(entry.getKey());
                        }
                });
    
  }
}
