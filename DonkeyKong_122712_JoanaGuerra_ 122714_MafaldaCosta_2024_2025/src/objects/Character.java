package objects;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.game.Room;

public abstract class Character extends GameObject{
	
	
	public Character(Room room){
		super(room);
	
	}
	
	public Character(Point2D p,Room room){
		super(p,room);
	}
	
	

}
