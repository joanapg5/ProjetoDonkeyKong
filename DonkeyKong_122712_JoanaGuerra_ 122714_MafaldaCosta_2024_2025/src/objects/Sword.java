package objects;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;


public class Sword extends GameObject implements Interactible{

	public Sword(Room room) {
		super(room);
	}

	@Override
	public String getName() {
		return "Sword";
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
		 getRoom().getObjects().remove(this);
		 ImageGUI.getInstance().removeImage(this);
		 ImageGUI.getInstance().update();
		 getRoom().getManel().plusPower(25);
		 ImageGUI.getInstance().setStatusMessage("+Poder. Poder:"+getRoom().getManel().getPower());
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
