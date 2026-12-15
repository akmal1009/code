import java.util.Scanner;
public class satu{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //1. Input 5 bilangan; tampilkan jumlah dan rata-rata.
        int[] a = new int[5];
        int jumlah = 0;
        for (int i = 0; i < a.length; i++) { System.out.print("Bilangan " + (i + 1) + ": "); a[i] = in.nextInt(); jumlah += a[i]; }
        System.out.println("Jumlah " + jumlah );
        System.out.println("rata-rata " + (double) jumlah / a.length);

        //2. Cetak elemen genap beserta indeksnya.    
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) { 
                System.out.println("a[" + i + "] = " + a[i]);
                System.out.println(" (genap)"); 
            }
        }

        //3. Cari nilai terbesar dan terkecil beserta indeksnya.
        int iMaks = 0, iMin = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] > a[iMaks]) { iMaks = i; }
            if (a[i] < a[iMin]) { iMin = i; }
        }
        System.out.println("Maks " + a[iMaks] + " (indeks " + iMaks + ") "); 
        System.out.println("min " + a[iMin] + " (indeks " + iMin + ")");

        //4. Cari sebuah angka dalam array (pencarian linear).
        System.out.print("Cari: ");
        int t = in.nextInt(), pos = -1;
        for (int i = 0; i < a.length && pos == -1; i++) { if (a[i] == t) { pos = i; } }
        System.out.println(pos == -1 ? t + " tidak ditemukan" : t + " ada di indeks " + pos);
    }
}

    