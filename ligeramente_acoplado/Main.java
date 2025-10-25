package ligeramente_acoplado;

interface Command {
    void execute();
}

class Luz {
    void ligar() {
        System.out.println("Luz ligada");
    }
    void desligar() {
        System.out.println("Luz desligada");
    }
}

class LigarLuzCommand implements Command {
    private Luz luz;
    LigarLuzCommand(Luz luz) {
        this.luz = luz;
    }

    public void execute() {
        luz.ligar();
    }
}

class DesligarLuzCommand implements Command {
    private Luz luz;
    DesligarLuzCommand(Luz luz) {
        this.luz = luz;
    }

    public void execute() {
        luz.desligar();
    }
}

class ControleRemoto {
    private Command comando;
    void setComand(Command comando) {
        this.comando = comando;
    }

    void apertarBotao() {
        comando.execute();
    }
}

public class Main {
    public static void main(String[] args) {
        Luz luz = new Luz();
        Command ligar = new LigarLuzCommand(luz);
        Command desligar = new DesligarLuzCommand(luz);

        ControleRemoto controle = new ControleRemoto();

        controle.setComand(ligar);
        controle.apertarBotao();

        controle.setComand(desligar);
        controle.apertarBotao();
    }
}