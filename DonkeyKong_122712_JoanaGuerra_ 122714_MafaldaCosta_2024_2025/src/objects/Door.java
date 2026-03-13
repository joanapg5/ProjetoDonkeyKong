package objects;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;


public class Door extends GameObject implements Interactible{

	private boolean open;
	
	public Door (Room room) {
		super(room);
		this.open=false;
	}

	@Override
	public String getName() {
		if(!open) return "DoorClosed";
		else return "DoorOpen";
	}

	@Override
	public int getLayer() {
		return 1;
	}
	
	public boolean isOpen() {
		return open;
	}


	@Override
	public boolean isTransposable(){
		return true;
	}
	
	
	@Override
	public void interact(){
		ImageGUI.getInstance().removeImage(this);
		open=true;
		ImageGUI.getInstance().addImage(this);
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
