public class Elevador {
    private int andarAtual;
    private int totalAndares;
    private boolean statusPorta; // true = aberta; false = fechada

    public Elevador(int totalAndaresPredio) {
        this.totalAndares = totalAndaresPredio;
        this.andarAtual = 0;
        this.statusPorta = false; 
    }

        public void abrirPorta() {
            this.statusPorta = true;
            System.out.println("Porta foi aberta");
        }

        public void fecharPorta() {
            this.statusPorta = false;
            System.out.println("Porta foi fechada");
        }

        public void exibir_andarAtual() {
            System.out.println(andarAtual);
        }
        
        public void exibir_statusPorta() {
            System.out.println(statusPorta);
        }

        public void subirElevador() {
            if (this.statusPorta == true) {
                System.out.println("Elevador não pode subir: Porta está aberta");
            }
            else if (this.andarAtual >= this.totalAndares) {
                System.out.println("Elevador já está no último andar");
            }

            else {
                this.andarAtual = this.andarAtual + 1;
                System.out.println("Elevador subiu: Andar atual: " + this.andarAtual);
            }
        }

        public void descerElevador() {
            if (this.statusPorta == true) {
                System.out.println("Elevador não pode descer: Porta está aberta");
            }

            else if (this.andarAtual <= 0) {
                System.out.println("Elevador já está no térreo andar");
            }

            else {
                this.andarAtual = this.andarAtual - 1;
                System.out.println("Elevador desceu: Andar atual: " + this.andarAtual);
            }
        }
}
