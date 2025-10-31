public class Main {
    static class Dugum {
        int veri;
        Dugum next;
        Dugum(int v) { veri = v; }
    }

    static class Liste {
        Dugum bas;

        // Başa eleman ekler
        void ekle(int veri) {
            Dugum yeni = new Dugum(veri);
            yeni.next = bas;
            bas = yeni;
        }

        // Baştantan eleman siler.
        void sil() {
            if (bas == null)
                System.out.println("Liste boş!");
            else {
                System.out.println("Silinen: " + bas.veri);
                bas = bas.next;
            }
        }

        // Yazdır
        void yazdir() {
            Dugum tmp = bas;
            while (tmp != null) {
                System.out.print(tmp.veri + " ");
                tmp = tmp.next;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Liste lst1 = new Liste();
        lst1.ekle(30);
        lst1.ekle(20);
        lst1.ekle(10);

        lst1.yazdir();  // 10 20 30
        lst1.sil();     // Baştan siler
        lst1.yazdir();  // 20 30
    }
}
