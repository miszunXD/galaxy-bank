package pl.kurs.java.galaxy_bank;

import java.util.List;

/*
1.Opisz, co dzieje się na Stosie (Stack) w momencie wywołania Twojej metody raportującej.
Na stosie tworzy się nowa ramka ze zmiennymi i referencjami.
2.Jak zasada LIFO (Last In, First Out) odnosi się do kończenia pracy przez tę metodę i czyszczenia
pamięci?
2. Last In First Out, czyli po przejściu przez metodę jej ramka się zamyka i usuwane
są jej zmienne lokalne.
3. Dlaczego do porównywania kwot w BigDecimal należy użyć compareTo(), a nie .equals()?
Metoda equals porównuje wartość matematyczną jak również skalę (ilość miejsc po przecinku)
Przykładowo BigDecimal"1.0".equals(BigDecimal"1.00") zwraca false.
Metoda compareTo porównuje jedynie wartość matematyczną.
 */

public class TransactionService {
    public String generateSenderReport(List<Transaction> transactions) {
        var sb = new StringBuilder();

        /*
        Użycie znaku + w pętli spowodowałoby tworzenie nowych obiektów typu String
        na stercie przy każdej iteracji, co zaśmiecałoby pamięć w oczekiwaniu na sprzątanie przez
        GarbageCollector. StringBuilder modyfikuje jeden obiekt typu String.
         */

        for (int i = 0; i < transactions.size(); i++) {
            sb.append(transactions.get(i).getSender());

            if (i < transactions.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}
