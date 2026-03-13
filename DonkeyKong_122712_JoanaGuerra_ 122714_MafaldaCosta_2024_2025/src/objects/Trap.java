package objects;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;


public class Trap extends GameObject implements Interactible{

	public Trap(Room room) {
		super(room);
	}

	@Override
	public String getName() {
		return "Trap";
	}

	@Override
	public int getLayer() {
		return 1;
	}

	
	@Override
	public boolean isTransposable(){
		return true;
	}
	
	@Override
	public void interact(){
		getRoom().getManel().minusHealth(50);
		if(getRoom().getManel().getHealth()<=0){
			getRoom().getManel().minusLives();
			int h=getRoom().getManel().getHealth();
			getRoom().getManel().setHealth(100+h);
			getRoom().getManel().setP(getRoom().getInitialPM());
			ImageGUI.getInstance().update();
			
		}
		
		ImageGUI.getInstance().setStatusMessage("-Saude. Saude:"+getRoom().getManel().getHealth()+"/100. Vidas:"+getRoom().getManel().getLives());
	}
	
	@Override
	public boolean isInteractible(){
		return true;
	}
	
	@Override
	public boolean doesAction(){
		return false;
	}

	
}
