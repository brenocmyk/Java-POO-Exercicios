//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Celular c1 = new Celular();
        c1.modelo = "Samsung s21 fe";
        c1.cor = "branco";
        c1.quantidadecameras = 3;
        c1.estacomcapa = false;
        c1.ligado = true;
        c1.protegido = false;
        c1.tirarcapa();
        c1.status();

    }
    }