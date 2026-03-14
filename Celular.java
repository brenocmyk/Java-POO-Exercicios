public class Celular {
    String modelo;
    String cor;
    int quantidadecameras;
    boolean estacomcapa;
    boolean ligado;
    boolean protegido;

    void colocarcapa(){
        this.estacomcapa = true;
        this.protegido = true;
        }
    void tirarcapa(){
        this.estacomcapa = false;
        this.protegido = false;
    }
    void ligarcelular(){
        this.ligado = true;
    }
    void status(){
        System.out.println("Modelo: " + modelo);
        System.out.println("Cor:" + cor);
        System.out.println("Quantidade de cameras: " + quantidadecameras);
        System.out.println("Está com capa? " + estacomcapa);
        System.out.println("Está ligado? " + ligado);
        System.out.println("Está protegido? " +protegido);

    }

}
