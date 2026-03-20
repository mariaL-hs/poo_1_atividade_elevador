public class Main {

    public static void main(String[] args) {
        
        System.out.println("Sistema do Elevador Iniciado");

        Elevador elevadorAtual = new Elevador(8);

        System.out.println("Andar inicial: ");
        elevadorAtual.exibir_andarAtual();

        System.out.println("Porta aberta? ");
        elevadorAtual.exibir_statusPorta();

        /*
        Testes feitos:
        System.out.println("\n--- TESTANDO RESTRIÇÕES DE PORTA ---");
        // Tentar subir com a porta aberta
        elevadorSocial.abrirPorta();
        elevadorSocial.subirElevador(); -- > erro

        System.out.println("\n--- TESTANDO SUBIDA ---");
        // Fechar a porta e subir até o andar 2
        elevadorSocial.fecharPorta();
        elevadorSocial.subirElevador(); -- > Vai pro 1
        elevadorSocial.subirElevador(); -- > Vai pro 2

        System.out.println("\n--- TESTANDO DESCIDA E LIMITE DO TÉRREO ---");
        // Descer até tentar passar do térreo
        elevadorSocial.descerElevador(); -- > Vai pro 1
        elevadorSocial.descerElevador(); -- > Vai pro 0 (térreo)
        elevadorSocial.descerElevador(); -- > erro 
        
        System.out.println("\n--- TESTANDO LIMITE DO ÚLTIMO ANDAR ---");
        // Subir até o topo e tentar passar
        elevadorSocial.subirElevador(); -- > 1
        elevadorSocial.subirElevador(); -- > 2
        elevadorSocial.subirElevador(); -- > 3
        elevadorSocial.subirElevador(); -- > 4
        elevadorSocial.subirElevador(); -- > 5
        elevadorSocial.subirElevador();

        */
    }
}