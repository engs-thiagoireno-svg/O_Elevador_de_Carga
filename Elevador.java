package Att_07;

public class Elevador {

    int andarAtual;
    double pesoAtual;
    double pesoMaximo;

    public Elevador(double pesoMaximo) {
        this.andarAtual = 0;
        this.pesoAtual = 0;
        this.pesoMaximo = pesoMaximo;
    }

    public void entrar(double pesoPessoa) {
        pesoAtual += pesoPessoa;
        System.out.println("Pessoa entrou. Peso atual: " + pesoAtual);

        if (pesoAtual > pesoMaximo) {
            System.out.println("ALERTA: Elevador sobrecarregado!");
        }
    }

    public void sair(double pesoPessoa) {
        pesoAtual -= pesoPessoa;

        if (pesoAtual < 0) {
            pesoAtual = 0;
        }

        System.out.println("Pessoa saiu. Peso atual: " + pesoAtual);
    }

    public void subir() {
        if (pesoAtual > pesoMaximo) {
            System.out.println("Não pode subir! Elevador sobrecarregado.");
        } else {
            andarAtual++;
            System.out.println("Subiu para o andar: " + andarAtual);
        }
    }
}