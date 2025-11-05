public class Program{
    public static void main(String[] args) {
        Cache<Integer> cache = new Cache<>(3);

        cache.add(1);
        cache.add(2);
        cache.add(3);
        
        System.out.println("First: " + cache.GetFirst()); 
        System.out.println("Last: " + cache.GetLast());

        cache.add(4);

        System.out.println("First after adding 4: " + cache.GetFirst());
        System.out.println("Last after adding 4: " + cache.GetLast());

        System.out.println("Exists 2: " + cache.exists(2));
        System.out.println("Exists 1: " + cache.exists(1));

        cache.remove(2);
        System.out.println("Exists 2 after removal: " + cache.exists(2));

        System.out.println("Item at index 0: " + cache.getItemByIndex(0));
        System.out.println("Item at index 1: " + cache.getItemByIndex(1));
        System.out.println("Item at index 2: " + cache.getItemByIndex(2));
    }
}
