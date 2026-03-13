package objects;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.game.Room;

public abstract class GameObject implements ImageTile{
	
	private Point2D position;
	private Room room;
	
	public GameObject(Point2D p, Room room){
		this.position=p;
		this.room=room;
	}
	
	public GameObject(Room room){
		this.room=room;
	}
	
	public Point2D getPosition() {
        return position;
    }
	
	

    public Room getRoom() {
		return room;
	}

	public void setPosition(Point2D position) {
        this.position = position;
    }
	
	public void setPosition(int x, int y) {
		Point2D p=new Point2D(x,y);
        this.position = p;
    }
	
	public void setRoom(Room room){
		this.room=room;
	}
	
	public static GameObject fromChar(char a, Room room){
		switch(a){
		case 'W': return new Wall(room);
		case 'S': return new Stairs(room);
		case 'H': return room.getManel();
		case 'G': return new Gorilla(room);
		case'P': return new Princesa(room);
		case 't': return new Trap(room);
		case 's': return new Sword(room);
		case 'm': return new Meat(room);
		case 'D':return new Door(room);
		case 'T':return new SecretTrap(room);
		case 'B':return new Morcego(room);
		case 'b': return new Bomba(room);
		}
		return null;
	}
		
		
			
		
	
	public abstract boolean isTransposable();
	
	public abstract boolean isInteractible();
	
	public abstract boolean doesAction();

}
