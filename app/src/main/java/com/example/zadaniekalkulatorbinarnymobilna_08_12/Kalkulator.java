package com.example.zadaniekalkulatorbinarnymobilna_08_12;

public class Kalkulator {

    public static int zamianaNaDziesietny(String liczba, int system){
        int wynik = 0;
        int potega = 1;
        for (int i = liczba.length()-1; i >= 0; i--) {
            int cyfra;
            if ((int)liczba.charAt(i) >= (int)'A' && (int)liczba.charAt(i) <= (int)'F'){
                cyfra = (int)liczba.charAt(i) - 55;
            }else {
                cyfra = Integer.parseInt(liczba.charAt(i)+"");
            }
            wynik = wynik + cyfra * potega;
            potega = potega * system;

        }

        return wynik;
    }

    public static String zamianaZSystemuDziesietnego(int liczba, int system){
        String wynik = "";
        while (liczba > 0){
            int cyfra = liczba % system;
            if (cyfra >= 10){
                wynik = (char)(cyfra + 55) + wynik;
            }else {
                wynik = cyfra + wynik;
            }
            liczba = liczba / system;
        }

        return wynik;
    }

}
