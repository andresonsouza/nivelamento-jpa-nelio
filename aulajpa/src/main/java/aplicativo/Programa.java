package aplicativo;

import dominio.Pessoa;

public class Programa {
    public  static void main(String[] args) {

        Pessoa p1 = new Pessoa(1, "andresonteste@gmail.com", "Andreson Souza");
        Pessoa p2 = new Pessoa(2, "eduardateste@gmail.com", "Eduarda Oliveira");
        Pessoa p3 = new Pessoa(3, "relampgaoteste@gmail.com", "Relâmpago Marquinho");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
    }

}
