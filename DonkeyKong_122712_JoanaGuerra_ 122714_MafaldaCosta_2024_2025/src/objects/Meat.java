package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;

public class Meat extends GameObject implements Interactible{
	
	private boolean isBad;
	private int age;
	
	public Meat(Room room) {
		super(room);
		isBad=false;
	}
	
	@Override
	public String getName() {
		if(isBad) return "BadMeat";
		else return "GoodMeat";
	}

	@Override
	public int getLayer() {
		return 1;
	}

	
	@Override
	public boolean isTransposable(){
		return true;
	}
	
	public void ageMeat(){
		age++;
		if (age>10){
			ImageGUI.getInstance().removeImage(this);
			isBad=true;
			ImageGUI.getInstance().addImage(this);
		    ImageGUI.getInstance().update();
		}
	}
	
	@Override
	public void interact(){
		getRoom().getObjects().remove(this);
	    ImageGUI.getInstance().removeImage(this);
	    ImageGUI.getInstance().update();
	    if(!isBad){
	    	getRoom().getManel().plusHealth(25);
	    	if(getRoom().getManel().getHealth()>100){
	    		if(getRoom().getManel().getLives()<3){
	    			getRoom().getManel().plusLives();
	    			int h=getRoom().getManel().getHealth();
	    			getRoom().getManel().setHealth(h-100);
	    		}else{
	    			//se as vidas ja estiverem a 3 e passar dos 100 fica nos 100(ele apanhou o bife com a vida no maximo)
	    			getRoom().getManel().setHealth(100);
	    		
	    		}
	    	}
	    	ImageGUI.getInstance().setStatusMessage("+Saude. Saude:"+getRoom().getManel().getHealth()+"/100. Vidas:"+getRoom().getManel().getLives());
	    }else{
	    	getRoom().getManel().minusHealth(25);
			if(getRoom().getManel().getHealth()<=0){
				getRoom().getManel().minusLives();
				int h=getRoom().getManel().getHealth();
    			getRoom().getManel().setHealth(100+h);
				getRoom().getManel().setP(getRoom().getInitialPM());
				ImageGUI.getInstance().update();
				
			}
	    }
	    ImageGUI.getInstance().setStatusMessage("-Saude. Saude:"+getRoom().getManel().getHealth()+"/100. Vidas:"+getRoom().getManel().getLives());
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