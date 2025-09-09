package view;

public class Thread_SomaLinha extends Thread {
    private int[] linha;
    private int idLinha;

    public Thread_SomaLinha(int[] linha, int idLinha) {
        this.linha = linha;
        this.idLinha = idLinha;
    }

    @Override
    public void run() {
        int soma = 0;
        for (int valor : linha) {
            soma += valor;
        }
        System.out.println("Linha " + idLinha + " => Soma = " + soma);
    }
}
