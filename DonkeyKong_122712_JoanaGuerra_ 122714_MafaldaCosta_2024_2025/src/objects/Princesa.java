package objects;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;

public class Princesa extends Character{
	
	public Princesa(Point2D initialPosition, Room room){
		super(initialPosition,room);
	}
	
	public Princesa(Room room){
		super(room);
	}
	
	@Override
	public String getName() {
		return "Princess";
	}

	

	@Override
	public int getLayer() {
		// TODO Auto-generated method stub
		return 2;
	}
	
	public boolean isTransposable(){
		return false;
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
