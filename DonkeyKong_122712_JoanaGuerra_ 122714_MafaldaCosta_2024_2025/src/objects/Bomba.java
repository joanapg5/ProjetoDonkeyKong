package objects;
import java.util.ArrayList;
import java.util.List;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Point2D;

public class Bomba extends GameObject implements Interactible{
	
	private boolean transposable = true;
	private int count = 0;
	private boolean pisada=false;
	private boolean apanhada = false;

	public Bomba(Room room) {
		super(room);
	}

	@Override
	public String getName() {
		return "Bomba";
	}

	@Override
	public int getLayer() {
		return 1;
	}

	
	@Override
	public boolean isTransposable(){
		return transposable;//depois de largada passa a false
	}
	
	
	
	public void setPisada() {
		this.pisada = true;
	}
	
	public void setApanhada(){
		this.apanhada=true;
	}
	
	public boolean isApanhada(){
		return apanhada;
	}

	@Override
	public void interact(){
		if (!apanhada && transposable) {
			setApanhada();
			ImageGUI.getInstance().removeImage(this);
			ImageGUI.getInstance().update();
		}
	}
	
	public void largada(){
		this.setPosition(getRoom().getManel().getPosition());
		this.transposable=false;
		this.apanhada=false;
		ImageGUI.getInstance().addImage(this);
		ImageGUI.getInstance().update();
	}
	
	public void updateBomba(){
		count++;
		if (count >= 5 || pisada) {
            explode();
        }
	}
	
	
	
	public void explode(){
		List<Point2D> neighbourhood = getPosition().getWideNeighbourhoodPoints();
	    for (Point2D area : neighbourhood) {
	        for (GameObject obj : new ArrayList<>(getRoom().getObjects())) {
	        	if(obj.getPosition().equals(area)){
	        		if (!(obj instanceof Wall) && !(obj instanceof Stairs) && !(obj instanceof Floor) && !(obj instanceof Trap) && !(obj instanceof Manel) && !(obj instanceof Door)) {
	        			getRoom().getObjects().remove(obj);
	        			ImageGUI.getInstance().removeImage(obj);
	        		}
	        		if (getRoom().getManel().getPosition().equals(area)) {
	        			getRoom().getManel().minusLives();
	        			ImageGUI.getInstance().setStatusMessage("A bomba explodiu-te com uma vida. Vida Restante:"+getRoom().getManel().getLives());
	        		}
	        	}
	        }
	        for (Banana obj : new ArrayList<>(getRoom().getProjectiles())) {
	        	if(obj.getPosition().equals(area)){
	        		getRoom().getProjectiles().remove(obj);
	        		ImageGUI.getInstance().removeImage(obj);
	        	}
	        }
	        
	    }
	    getRoom().getObjects().remove(this);
	    ImageGUI.getInstance().removeImage(this);
	    ImageGUI.getInstance().update();		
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

