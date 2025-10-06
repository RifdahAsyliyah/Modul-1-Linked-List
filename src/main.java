public class main {
    
    public static void main(String[] args) {
        JalinanTakdir list = new JalinanTakdir();
        
        System.out.println("=== Memulai Jalinan Takdir ===");
        
        System.out.println("\n1. Menambah Conspi Angelfish...");
        list.addLast("Conspi Angelfish", "Common", "Ocean", 3.53f);
        list.display();
        System.out.println();
        
        System.out.println("\n2. Menambah Pufferfish...");
        list.addLast("Pufferfish", "Epic", "Tropical Grove", 0.74f);
        list.display();
        System.out.println();
        
        System.out.println("\n3. Menambah Lionfish...");
        list.addLast("Lionfish", "Uncommon", "Coral Reefs", 7.1f);
        list.display();
        System.out.println();
        
        System.out.println("\n4. Menghapus ingatan terakhir (Lionfish)...");
        list.deleteLast();
        list.display();
        System.out.println();
        
        System.out.println("\n5. Menambah Dark Tentacle di depan...");
        list.addFirst("Dark Tentacle", "Rare", "Esoteric Depths", 1.32f);
        list.display();
        System.out.println();
        
        System.out.println("\n6. Menambah Magma Shark di depan...");
        list.addFirst("Magma Shark", "Mythic", "Kohana Volcano", 8590.0f);
        list.display();
        System.out.println();
        
        System.out.println("\n7. Menambah Lake Sturgeon di akhir...");
        list.addLast("Lake Sturgeon", "Legendary", "Fisherman Island", 477900.0f);
        list.display();
        System.out.println();
        
        System.out.println("\n8. Menambah Kraken paling depan...");
        list.addFirst("Kraken", "Secret", "Lost Isle", 389730.0f);
        list.display();
        System.out.println();
        
        System.out.println("\n9. Menghapus ingatan terakhir (Lake Sturgeon)...");
        list.deleteLast();
        list.display();
        System.out.println();
        
        System.out.println("\n10. Menghapus Sang Kunci di depan (Kraken)...");
        list.deleteFirst();
        list.display();
        System.out.println();
        
        System.out.println("===================================");
        System.out.println("=== Detail Jalinan Takdir Final ===");
        System.out.println("===================================");
        list.displayAll();
    }
}