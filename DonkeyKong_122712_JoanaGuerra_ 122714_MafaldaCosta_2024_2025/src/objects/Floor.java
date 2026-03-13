package objects;
import pt.iscte.poo.game.Room;


public class Floor extends GameObject{

	public Floor(Room room) {
		super(room);
	}

	@Override
	public String getName() {
		return "Floor";
	}

	@Override
	public int getLayer() {
		return 0;
	}

	
	
	public boolean isTransposable(){
		return true;
	}
	
	@Override
	public boolean isInteractible(){
		return false;
	}
	
	@Override
	public boolean doesAction(){
		return false;
	}


}
