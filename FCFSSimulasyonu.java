public class FCFSSimulasyonu {

    public static void main(String[] args) {

        String[] isim = {"P1", "P2", "P3", "P4"};
        int[] varis = {0, 1, 2, 3};
        int[] sure  = {8, 4, 9, 5};

        int sayi = isim.length;

        int[] baslama = new int[sayi];
        int[] bitis   = new int[sayi];
        int[] bekleme = new int[sayi];
        int[] donus   = new int[sayi];

        int zaman = 0;

        for (int i = 0; i < sayi; i++) {

            if (zaman < varis[i]) {
                zaman = varis[i];
            }

            baslama[i] = zaman;
            bitis[i] = zaman + sure[i];
            zaman = bitis[i];

            donus[i] = bitis[i] - varis[i];
            bekleme[i] = donus[i] - sure[i];
        }

        System.out.println("=== ISLETIM SISTEMLERI: FCFS SIMULASYONU ===");
        System.out.println();

        System.out.println("Gantt Semasi:");
        for (int i = 0; i < sayi; i++) {
            System.out.print("| " + isim[i] + " ");
        }
        System.out.println("|");

        for (int i = 0; i < sayi; i++) {
            System.out.printf("%-5d", baslama[i]);
        }
        System.out.println(bitis[sayi - 1]);
        System.out.println();

        System.out.println("Surec\tVaris\tSure\tBitis\tDonus\tBekleme");
        int toplamBekleme = 0;
        int toplamDonus = 0;

        for (int i = 0; i < sayi; i++) {
            System.out.println(isim[i] + "\t" + varis[i] + "\t" + sure[i] + "\t"
                    + bitis[i] + "\t" + donus[i] + "\t" + bekleme[i]);
            toplamBekleme = toplamBekleme + bekleme[i];
            toplamDonus = toplamDonus + donus[i];
        }

        System.out.println();
        System.out.println("Ortalama Bekleme Suresi: " + (double) toplamBekleme / sayi);
        System.out.println("Ortalama Donus Suresi  : " + (double) toplamDonus / sayi);
    }
}
