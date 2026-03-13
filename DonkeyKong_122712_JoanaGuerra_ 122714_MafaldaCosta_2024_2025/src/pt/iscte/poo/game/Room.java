package pt.iscte.poo.game;
import pt.iscte.poo.utils.Direction;
import objects.*;
import pt.iscte.poo.utils.Point2D;
import java.util.List;
import java.util.ArrayList;


public class Room {
	private List<GameObject>objects=new ArrayList<>();
	private List<Banana> projectiles = new ArrayList<>(); //as bananas sao tratadas numa lista a parte por serem um tipo de objeto mais volatil
	private Manel manel;
	private Point2D initialPM; //posicao inicial do manel
	private String roomName;
	
	public Room() {
		manel = new Manel(this);
		this.roomName="room0.txt";
	}
	
	
	
	public Point2D getInitialPM() {
		return initialPM;
	}
	
	



	public List<Banana> getProjectiles() {
		return projectiles;
	}



	public void setProjectiles(List<Banana> projectiles) {
		this.projectiles = projectiles;
	}



	public void setInitialPM(Point2D initialPM) {
		this.initialPM = initialPM;
	}



	public List<GameObject> getObjects() {
		return objects;
	}


	public Manel getManel(){
		return manel;
	}
	
	public String getRoomName(){
		return roomName;
	}
	
	public void setRoomName(String roomName) {
		this.roomName = roomName;
	}
	
	public void clearObjects() {
        objects.clear();
    }

	public void moveManel(Direction direction) {
		manel.move(direction);
	}
	
	public boolean isValidPosition(Point2D position) {
		if (position.getY() > 9) {
	        return false;
	    }

	    if (position.getY() < 0) {
	        return false;
	    }
	    if (position.getX() > 9) {
	        return false;
	    }

	    if (position.getX() < 0) {
	        return false;
	    }
	    for (GameObject object : objects) {
	        if (object.getPosition().equals(position) && !object.isTransposable()) {
	            return false;
	        }
	    }
	    return true;
	}
	
	public boolean isLevelComplete() {
	    for (GameObject obj : objects) {
	        if (obj instanceof Door && obj.getPosition().equals(manel.getPosition()) || obj instanceof Princesa && obj.getPosition().equals(manel.getPosition().plus(Direction.LEFT.asVector()))) {
	            return true;
	        }
	    }
	    return false;
	}
	
	
	
}