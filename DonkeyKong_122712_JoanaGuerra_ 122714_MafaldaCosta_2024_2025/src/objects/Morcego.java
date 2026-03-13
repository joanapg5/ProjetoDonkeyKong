package objects;


import java.util.ArrayList;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Morcego extends Character implements Action,Movable{
	
	
	private int power=25;
	
	public Morcego(Room room){
		super(room);
		
	}
	
	
	@Override
	public String getName() {
		return "Bat";
	}

	

	@Override
	public int getLayer() {
		// TODO Auto-generated method stub
		return 2;
	}
	@Override
	public void move() {
		Point2D newPosition = getPosition().plus(Direction.random().asVector());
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
		getRoom().getObjects().remove(this);
		ImageGUI.getInstance().removeImage(this);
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

