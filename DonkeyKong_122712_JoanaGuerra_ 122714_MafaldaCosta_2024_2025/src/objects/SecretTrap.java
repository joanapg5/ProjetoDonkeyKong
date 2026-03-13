package objects;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;


public class SecretTrap extends GameObject implements Interactible{

	
	
	public SecretTrap(Room room) {
		super(room);
	}

	@Override
	public String getName() {
		return "Wall";
	}

	@Override
	public int getLayer() {
		return 1;
	}

	
	@Override
	public boolean isTransposable(){
		return false;
	}
	
	@Override
	public void interact(){
		Trap t=new Trap(getRoom());
		t.setPosition(getPosition());
		getRoom().getObjects().remove(this);
		ImageGUI.getInstance().removeImage(this);
		getRoom().getObjects().add(t);
		ImageGUI.getInstance().addImage(t);
	    ImageGUI.getInstance().update();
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