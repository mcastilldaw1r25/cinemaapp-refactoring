import java.util.ArrayList;

public enum TipusReserva { ESTANDARD, PREESTRENA, VIP }

public class GestorReserves {
    private static final double DESCOMPTE_PREESTRENA = 0.10;
    private static final double BONUS_GRUP_GRAN = 0.05;
    private static final double DESCOMPTE_VIP = 0.20;
    private static final int MIDA_GRUP_GRAN = 10;

    private ArrayList<int[]> reservesRegistrades = new ArrayList<>();

    public boolean reservar(TipusReserva tipus, int[] seients, double preuPerSeient) {
        // Clàusula de guarda
        if (seients == null || seients.length == 0) return false;

        double total = calcularTotal(tipus, seients.length, preuPerSeient);
        registrarReserva(seients);
        mostrarResum(tipus, seients.length, total);
        return true;
    }

    private double calcularTotal(TipusReserva tipus, int numSeients, double preuBase) {
        double descompte = 0;
        if (tipus == TipusReserva.PREESTRENA) descompte = DESCOMPTE_PREESTRENA;
        if (tipus == TipusReserva.VIP) descompte = DESCOMPTE_VIP;
        
        if (numSeients >= MIDA_GRUP_GRAN) descompte += BONUS_GRUP_GRAN;
        
        return (preuBase * numSeients) * (1 - descompte);
    }

    private void registrarReserva(int[] seients) {
        reservesRegistrades.add(seients);
    }

    private void mostrarResum(TipusReserva tipus, int numSeients, double total) {
        System.out.println("Reserva " + tipus + ": " + numSeients + " seients. Total: " + total + "€");
    }
}
