public class Reloj {
    private int horas;
    private int minutos;
    private int segundos;

    public Reloj(int horas, int minutos, int segundos) {
        this.horas = horas % 24;
        this.minutos = minutos % 60;
        this.segundos = segundos % 60;
    }

    public void avanzar() {
        segundos++;
        if (segundos == 60) {
            segundos = 0;
            minutos++;
            if (minutos == 60) {
                minutos = 0;
                horas++;
                if (horas == 24) {
                    horas = 0;
                }
            }
        }
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", horas, minutos, segundos);
    }

    public static void main(String[] args) {
        Reloj reloj = new Reloj(23, 59, 59);
        System.out.println(reloj);
        reloj.avanzar();
        System.out.println(reloj);
    }
}