import java.util.Scanner;

public class AWSServiceMatcherIdentifiqueOServicoIdealParaCadaDemanda {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String solicitacao = scanner.nextLine();

        String texto = solicitacao.toLowerCase();

        // TODO: Imprima o serviço AWS correspondente de acordo com as palavras-chave presentes na solicitação.
        // Dica: Use if/else if/else e o método contains para identificar o serviço correto.
    
        //tratamento se falar de servidor de inteligencia artificial
        if (solicitacao.contains("inteligencia artificial") ||
            solicitacao.contains("inteligência artificial")) {
            
            System.out.println("Servico desconhecido");

        // ---- EC2: Servidor para rodar aplicações / máquina virtual ----
        } else if (
            (solicitacao.contains("servidor") || solicitacao.contains("máquina virtual") || solicitacao.contains("maquina virtual"))
            &&
            (solicitacao.contains("rodar") || solicitacao.contains("aplicac"))
        ) {
            System.out.println("EC2");

        // ---- S3: Armazenamento de arquivos/imagens/vídeos ----
        } else if (solicitacao.contains("armazenar") ||
                   solicitacao.contains("imagens") ||
                   solicitacao.contains("vídeos") || solicitacao.contains("videos") ||
                   solicitacao.contains("arquivos")) {

            System.out.println("S3");

        // ---- RDS: Banco de dados relacional ----
        } else if (solicitacao.contains("banco de dados") ||
                   solicitacao.contains("relacional")) {

            System.out.println("RDS");

        // ---- Lambda: Funções sem servidor ----
        } else if (solicitacao.contains("funcoes sem servidor") ||
                   solicitacao.contains("funções sem servidor") ||
                   solicitacao.contains("executar código") ||
                   solicitacao.contains("executar codigo")) {

            System.out.println("Lambda");

        } else {
            System.out.println("Servico desconhecido");
        }

        scanner.close();
    }
}