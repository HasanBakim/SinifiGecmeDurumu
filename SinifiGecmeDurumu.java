import java.util.Scanner;
public class SinifiGecmeDurumu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int mat,fiz,kim,tur,muzik;
        int ortalamayaKatilacakDersSayisi = 5;

        System.out.print("Matematik Notunuz:");
        mat = input.nextInt();
        if(mat < 0 || 100 < mat){
            mat = 0;
            ortalamayaKatilacakDersSayisi--;
        }

        System.out.print("Fizik Notunuz:");
        fiz = input.nextInt();
        if(fiz < 0 || 100 < fiz){
            fiz = 0;
            ortalamayaKatilacakDersSayisi--;
        }

        System.out.print("Kimya Notunuz:");
        kim = input.nextInt();
        if(kim < 0 || 100 < kim){
            kim = 0;
            ortalamayaKatilacakDersSayisi--;
        }

        System.out.print("Türkçe Notunuz:");
        tur = input.nextInt();
        if(tur < 0 || 100 < tur){
            tur = 0;
            ortalamayaKatilacakDersSayisi--;
        }

        System.out.print("Müzik Notunuz:");
        muzik = input.nextInt();
        if(muzik < 0 || 100 < muzik){
            muzik = 0;
            ortalamayaKatilacakDersSayisi--;
        }

        double ortalama = (mat + fiz + kim + tur + muzik) / ortalamayaKatilacakDersSayisi;

        if(ortalama < 55){
            System.out.println("Ortalamanız:" + ortalama);
            System.out.println("Sınıfta Kaldınız.");
        } else {
            System.out.println("Ortalamanız:" + ortalama);
            System.out.println("Tebrikler, Sınıfı Geçtiniz!");
        }
    }
    
}
