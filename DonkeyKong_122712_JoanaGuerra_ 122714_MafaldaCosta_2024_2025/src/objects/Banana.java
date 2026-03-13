package objects;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Banana extends GameObject implements Interactible,Movable{
	
	public Banana(Room room) {
		super(room);
	}

	@Override
	public String getName() {
		return "Banana";
	}

	@Override
	public int getLayer() {
		return 3; //passa por cima de tudo, evitar falhas visuais
	}

	
	@Override
	public boolean isTransposable(){
		return true;
	}
	
	@Override
	public void interact(){
		getRoom().getManel().minusHealth(10);
		if(getRoom().getManel().getHealth()<=0){
			getRoom().getManel().minusLives();
			int h=getRoom().getManel().getHealth();
			getRoom().getManel().setHealth(100+h);
			getRoom().getManel().setP(getRoom().getInitialPM());
			ImageGUI.getInstance().update();
			
		}
		
		ImageGUI.getInstance().setStatusMessage("-Saude. Saude:"+getRoom().getManel().getHealth()+"/100. Vidas:"+getRoom().getManel().getLives());
	}
	@Override
	public void move(){
		Point2D newPosition = getPosition().plus(Direction.DOWN.asVector());
		setPosition(newPosition);
		if(newPosition.equals(getRoom().getManel().getPosition())){
			interact();
		}
		if (newPosition.getY() > 9){
			getRoom().getProjectiles().remove(this);
			ImageGUI.getInstance().removeImage(this);
		    ImageGUI.getInstance().update();
			
		}
		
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
