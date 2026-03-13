package objects;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.game.Room;
import java.util.ArrayList;

public class Manel extends Character{
	
	private int health=100;
	private int lives=3;
	private int power=25;
	
	public Manel(Room room){
		super(room);
		
	}
	
	public Manel(Point2D initial, Room room){
		super(initial,room);
	}
	
	public void setP(Point2D p){
		setPosition(p);
	}
	

	public int getLives() {
		return lives;
	}

	public void setLives(int lives) {
		this.lives = lives;
	}
	
	public void plusLives() {
		lives++;
	}
	
	public void minusLives() {
		lives--;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	public void setPower(int power) {
		this.power = power;
	}

	public int getPower() {
		return power;
	}

	public void plusPower(int p) {
		power+=p;
	}

	public void minusHealth(int h) {
		health-=h;
	}
	
	public void plusHealth(int h) {
		health+=h;
	}

	public int getHealth() {
		return health;
	}

	@Override
	public String getName() {
		return "JumpMan";
	}



	@Override
	public int getLayer() {
		// TODO Auto-generated method stub
		return 2; //nota:todos os personagens ficam no layer 2 para evitar falhas visuais, enquanto as componentes da sala ficam no 1 e o floor no 0
	}
	
	public void move(Direction direction) {
		Point2D newPosition = getPosition().plus(direction.asVector());
		for (GameObject obj : new ArrayList<>(getRoom().getObjects())) {
	        if (obj.getPosition().equals(newPosition)) {
	            if(obj.doesAction()) ((Action) obj).suffer();
	            if(obj instanceof Bomba){
	            	if(!((Bomba)obj).isTransposable()){
	            		((Bomba)obj).setPisada();
	            	}
	            }
	        }
	        
	    }
		 if (getRoom().isValidPosition(newPosition)) {
		        setPosition(newPosition);
		        for (GameObject obj : new ArrayList<>(getRoom().getObjects())) {
		            if (obj.getPosition().equals(getPosition())) {
		            	if(obj.isInteractible()) ((Interactible) obj).interact();
		            }
		        }
		        for (GameObject obj : new ArrayList<>(getRoom().getProjectiles())) {
		            if (obj.getPosition().equals(getPosition())) {
		            	((Interactible) obj).interact();
		            }
		        }
			    Point2D belowPosition = getPosition().plus(Direction.DOWN.asVector());
			    for (GameObject obj : new ArrayList<>(getRoom().getObjects())) {
		            if (obj instanceof SecretTrap && obj.getPosition().equals(belowPosition)) {
		            	if(obj.isInteractible()) ((Interactible) obj).interact();
		            }
		        }
		 }
	}
	
	
	public void applyGravity() {
	    Point2D belowPosition = getPosition().plus(Direction.DOWN.asVector());
	    if(!isStairsBelow(belowPosition)){
	    	while (getRoom().isValidPosition(belowPosition)) {
	    		setPosition(belowPosition);
	    		for (GameObject obj : new ArrayList<>(getRoom().getObjects())) {
		            if (obj.getPosition().equals(getPosition())) {
		            	if(obj.isInteractible()) ((Interactible) obj).interact();
		            }
		        }
	    		belowPosition = getPosition().plus(Direction.DOWN.asVector());
	    	}
	    }
	}
	
	private boolean isStairsBelow(Point2D position) {
	    for (GameObject obj : getRoom().getObjects()) {
	        if (obj instanceof Stairs && obj.getPosition().equals(position)) {
	            return true;
	        }
	    }
	    return false;
	}
	
	public boolean isOnStairs() {
	    for (GameObject obj : getRoom().getObjects()) {
	        if (obj instanceof Stairs && obj.getPosition().equals(getPosition())) {
	            return true;
	        }
	    }
	    return false;
	}
	
	
	@Override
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
