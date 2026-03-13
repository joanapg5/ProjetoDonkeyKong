package objects;
import pt.iscte.poo.game.Room;

public class Stairs extends GameObject{
	
	public Stairs(Room room) {
		super(room);
	}

	@Override
	public String getName() {
		return "Stairs";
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
	public boolean isInteractible(){
		return false;
	}
	
	@Override
	public boolean doesAction(){
		return false;
	}


}
