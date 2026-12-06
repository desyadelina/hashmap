public final class Main {
    public static void main(String[] args) {
        HashMapManual<String, Integer> stok = new HashMapManual<>();

        // "Aa" dan "BB" punya hash yang sama, tetapi tetap menjadi dua key.
        stok.put("Aa", 10);
        stok.put("BB", 20);
        System.out.println("Aa = " + stok.get("Aa"));
        System.out.println("BB = " + stok.get("BB"));

        System.out.println("Nilai lama Aa = " + stok.put("Aa", 15));
        System.out.println("Nilai baru Aa = " + stok.get("Aa"));
        System.out.println("Nilai yang dihapus = " + stok.remove("BB"));
        System.out.println("BB masih ada? " + stok.containsKey("BB"));
        System.out.println("Jumlah entri = " + stok.size());
    }
}
