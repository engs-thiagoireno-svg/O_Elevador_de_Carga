package Att_07;

public class Main {
    
    public static void main(String[] args) {

        Elevador e = new Elevador(200);

        e.entrar(80);
        e.entrar(90);
        e.subir();

        e.entrar(50); 
        e.subir();   

        e.sair(100);
        e.subir();   
    }
}