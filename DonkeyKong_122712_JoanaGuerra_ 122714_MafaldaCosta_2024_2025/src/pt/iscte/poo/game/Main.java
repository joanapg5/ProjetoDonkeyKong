package pt.iscte.poo.game;
import pt.iscte.poo.gui.ImageGUI;

public class Main {

	public static void main(String[] args) {
		ImageGUI gui = ImageGUI.getInstance();
		GameEngine engine = new GameEngine();
		engine.loadRoom();
		gui.setStatusMessage("Boa sorte!");
		gui.registerObserver(engine);
		gui.go();
	}
	//ao executar vai ser pedido o nome do jogador na consola. Depois de inserir premir ENTER e carregar no ecra do jogo para sair da consola e comecar a conseguir usar as setas no contexto do jogo.
}
