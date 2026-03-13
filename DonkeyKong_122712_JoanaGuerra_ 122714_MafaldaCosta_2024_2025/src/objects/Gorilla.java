package objects;

import java.util.ArrayList;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Gorilla extends Character implements Action, Movable{
	
	private int health=100;
	private int lives=1;
	private int power=25;
	
	public Gorilla(Room room){
		super(room);
		
	}
	
	public Gorilla(Point2D initial, Room room){
		super(initial,room);
	}
	
	@Override
	public String getName() {
		return "DonkeyKong";
	}

	

	@Override
	public int getLayer() {
		// TODO Auto-generated method stub
		return 2;
	}
	@Override
	public void move() {
		if(getRoom().getRoomName()==null){
			moveToManel();
			return;
		}
		int numero = (int) (Math.random() * 2);
		if(numero==0){
			moveDirection(Direction.LEFT);
		}else{
			moveDirection(Direction.RIGHT);
		}
		
	}
	
	private void moveToManel(){
		Point2D manelPosition = getRoom().getManel().getPosition();
	    Point2D currentPosition = getPosition();
	    int dy = manelPosition.getY() - currentPosition.getY();
	    int dx = manelPosition.getX() - currentPosition.getX();

	    if(dy==0){
	    	if (dx > 0) {
	    		moveDirection(Direction.RIGHT);
	    	} else if (dx < 0) {
	    		moveDirection(Direction.LEFT);
	    	}
	    }else if(dy>0){
	    	//descer
	    	if(isStairsBelow()){
	    		moveDirection(Direction.DOWN);
	    	}else{
	    		moveToStairsBelow();
	    	}
	    	
	    }else if(dy<0){
	    	//subir
	    	if(isOnStairs()){
	    		moveDirection(Direction.UP);
	    	}else{
	    		//direcao as escadas da mesma linha
	    		moveToStairs(getPosition().getY());
	    	}
	    }
	}
	
	private void moveDirection(Direction d){
		Point2D newPosition = getPosition().plus(d.asVector());
    	if(newPosition.equals(getRoom().getManel().getPosition())) attack();
    	for (GameObject obj : new ArrayList<>(getRoom().getObjects())) {
	        if (obj.getPosition().equals(newPosition)) {
	            if(obj instanceof Bomba){
	            	if(!((Bomba)obj).isTransposable()){
	            		((Bomba)obj).setPisada();
	            	}
	            }
	        }
	    }
    	if (getRoom().isValidPosition(newPosition)) {
    		setPosition(newPosition);
    	}
	}
	
	private void moveToStairs(int y){ //vai receber o y do gorilla
		for(int x=0;x<=9;x++){
			Point2D p=new Point2D(x,y);
			for (GameObject obj : getRoom().getObjects()) {
		        if (obj instanceof Stairs && obj.getPosition().equals(p)) {
		        	int dx=x-getPosition().getX();
		        	if(dx>0){ //escadas a direita
		        		moveDirection(Direction.RIGHT);
		        	}else{ //escadas a esquerda
		        		moveDirection(Direction.LEFT);
		        	}
		        	return; //evita que se houver duas escadas ele ande de um lado para o outro, escolhe so as primeiras que encontrar
		        }
			}
		}
	}
	
	private void moveToStairsBelow(){ //o mesmo que move to stairs mas e para uma posicao que tenha escadas em baixo
		int y=getPosition().getY()+1;
		moveToStairs(y);
		
	}
	
	private boolean isOnStairs(){
		for (GameObject obj : getRoom().getObjects()) {
	        if (obj instanceof Stairs && obj.getPosition().equals(getPosition())) {
	            return true;
	        }
	    }
	    return false;
	}
	
	private boolean isStairsBelow() {
		Point2D below=getPosition().plus(Direction.DOWN.asVector());
	    for (GameObject obj : getRoom().getObjects()) {
	        if (obj instanceof Stairs && obj.getPosition().equals(below)) {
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
	public void attack(){
		getRoom().getManel().minusHealth(power);
		if(getRoom().getManel().getHealth()<=0){
			getRoom().getManel().minusLives();
			int h=getRoom().getManel().getHealth();
			getRoom().getManel().setHealth(100+h);
			getRoom().getManel().setP(getRoom().getInitialPM());
			ImageGUI.getInstance().update();
			
		}
		ImageGUI.getInstance().setStatusMessage("Manel atacado: Saude:"+getRoom().getManel().getHealth()+"/100 Vidas:"+getRoom().getManel().getLives());
	}
	@Override
	public void suffer(){
		health=health-getRoom().getManel().getPower();
		if(health<=0){
			lives--;
			health=100;
		}
		ImageGUI.getInstance().setStatusMessage("Gorilla atacado: Saude:"+health+"/100 Vidas:"+lives);
		if(lives<=0){
			getRoom().getObjects().remove(this);
		    ImageGUI.getInstance().removeImage(this);
		    ImageGUI.getInstance().update();
		    ImageGUI.getInstance().setStatusMessage("Gorilla morreu");
		}
		
		
	}
	
	public void lancaBanana(){
		Point2D belowPosition = getPosition().plus(Direction.DOWN.asVector());
		Banana banana=new Banana(getRoom());
		banana.setPosition(belowPosition);
		getRoom().getProjectiles().add(banana);
		ImageGUI.getInstance().addImage(banana);
	    ImageGUI.getInstance().update();
		
	}
	@Override
	public boolean isInteractible(){
		return false;
	}
	
	@Override
	public boolean doesAction(){
		return true;
	}

}
