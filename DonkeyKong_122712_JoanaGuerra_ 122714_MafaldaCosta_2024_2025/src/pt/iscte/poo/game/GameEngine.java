package pt.iscte.poo.game;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;
import java.awt.event.KeyEvent;
import objects.*;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import java.io.PrintWriter;


public class GameEngine implements Observer {
	
	private Room currentRoom = new Room();
	private int lastTickProcessed = 0;
	private boolean gameOver=false;
	private Time startGameTime; 
	private Time endGameTime;
	private Time thisGameTime;
    private List<HighScore> highScores = new ArrayList<>(); //lista de highscores
    private String playerName;

	
	public GameEngine() {
		System.out.println("Insire o teu nome!: ");
        Scanner input = new Scanner(System.in);
        String name = input.nextLine().trim();
        this.playerName=name;
        loadHighScores();
        ImageGUI.getInstance().update(); 
		startGameTime = new Time(System.currentTimeMillis()/1000);
	}

	@Override
	public void update(Observed source) {
		
		if (ImageGUI.getInstance().wasKeyPressed()) {
			int k = ImageGUI.getInstance().keyPressed();
			System.out.println("Keypressed " + k);
			if (Direction.isDirection(k)) {
				System.out.println("Direction! ");
				currentRoom.moveManel(Direction.directionFor(k));
			}
			if(k==KeyEvent.VK_B){
				for (GameObject obj : new ArrayList<>(currentRoom.getObjects())) {
	    			if(obj instanceof Bomba){
	    				if(((Bomba)obj).isApanhada()) ((Bomba)obj).largada();
	    			}
				}
			}
		}
		
		int t = ImageGUI.getInstance().getTicks();
		while (lastTickProcessed < t) {
			processTick();
		}
		ImageGUI.getInstance().update();
	}

	private void processTick() {
		if (gameOver) {
	        return;  // Se o jogo acabou, nao faz mais nada
	    }
		System.out.println("Tic Tac : " + lastTickProcessed);
		for (GameObject obj : new ArrayList<>(currentRoom.getObjects())) {
			if(obj instanceof Gorilla){
				int numero = (int) (Math.random() * 2);
				if(numero==0){
					((Movable) obj).move();
				}else{
					((Gorilla) obj).lancaBanana();
				}
			}
			if (obj instanceof Morcego) {
	            ((Movable) obj).move();
	        }
			if (obj instanceof Meat) {
	            ((Meat) obj).ageMeat();
	        }
			if (obj instanceof Bomba) {
	            if(!((Bomba) obj).isTransposable()) ((Bomba) obj).updateBomba();
	        }
	    }
		for (Banana obj : new ArrayList<>(currentRoom.getProjectiles())) {
			obj.move();
		}
		currentRoom.getManel().applyGravity();
		checkGameState();
		lastTickProcessed++;
	}

	public Room getCurrentRoom() {
		return currentRoom;
	}
	
	public void loadRoom() {
        try (Scanner scanner = new Scanner(new File("rooms/" +currentRoom.getRoomName()))) {
        	currentRoom.clearObjects();
            ImageGUI.getInstance().clearImages();
            String firstLine = null;
            if (scanner.hasNextLine()) {
                firstLine = scanner.nextLine();
            }
            if (firstLine.startsWith("#")) {
                String[] parts = firstLine.split(";");

          
                currentRoom.setRoomName(parts[1]); // guarda o proximo ficheiro no atributo nome do current
            
            }else{
            	//o ultimo ficheiro(ultimo nivel)comeca com uma linha branca sem nada escrito para se diferenciar dos outros
            	currentRoom.setRoomName(null);
            }
            int y = 0;
            while (scanner.hasNextLine()) {
            	//nota: (no contexto do comentario anterior) foi adicionada uma linha branca no inicio do ultimo ficheiro tambem porque daria problemas neste while. 
            	// O que iria acontecer e que ia comecar uma linha a mais do q queriamos devido ao ficheiro ter inicialmente
            	//menos uma linha do que o resto dos ficheiros (estava inicialmente assim no zip que nos foi dado)
                String line = scanner.nextLine();
                if (line.isEmpty()) { //espaços brancos contam como não empty
                    throw new IllegalArgumentException("Falta uma linha em y=" + y);
                }
                for (int x = 0; x < line.length(); x++) {
                    char c = line.charAt(x);
                    
                    Point2D position = new Point2D(x, y);
                    
                    Floor f=new Floor(currentRoom);
                    f.setPosition(position);
                    currentRoom.getObjects().add(f);
                    ImageGUI.getInstance().addImage(f);
                    if (c == ' ') {
                        continue; // passa para o proximo caractere
                    }
                    try {
                    	GameObject obj = GameObject.fromChar(c, currentRoom);
                    	if (obj != null) {
                    		obj.setPosition(position);
                    		if(obj instanceof Manel) currentRoom.setInitialPM(position);
                    		currentRoom.getObjects().add(obj);
                    		ImageGUI.getInstance().addImage(obj);
                    	}else{
                    		throw new Exception("Caractere desconhecido em x=" + x + ", y=" + y + ": '" + c + "'");
                    	}
                    }catch(Exception e){
                    	 System.err.println(e.getMessage());
                    }
                }
                y++;
            }
        }
        catch (FileNotFoundException e) {
            System.err.println("Ficheiro não existe");
            System.out.println("Insere o nome do ficheiro para carregar o próximo nível:");
            Scanner input = new Scanner(System.in);
            String fileName = input.nextLine().trim();
            currentRoom.setRoomName(fileName);
            loadRoom();
        }
        catch (IllegalArgumentException e) {
            //falta uma linha
            System.err.println("Erro na estrutura do ficheiro: " + e.getMessage());
            ImageGUI.getInstance().dispose();
            System.exit(1);
        }
        
    }
	
	public void restartGame() {
	    currentRoom.setRoomName("room0.txt");
	    loadRoom();
	    currentRoom.getManel().setPower(25);
	    currentRoom.getManel().setHealth(100);
	    currentRoom.getManel().setLives(3);
	    startGameTime = new Time(System.currentTimeMillis()/1000);
	    
	}
	
	
	
	
	public void handleNextRoom() {
		if (currentRoom.getRoomName() == null) {
			ImageGUI.getInstance().setStatusMessage("Ganhaste!");
			gameOver = true;
			ImageGUI.getInstance().dispose();
	        endGameTime = new Time(System.currentTimeMillis()/1000);
	        thisGameTime = endGameTime.subtract(startGameTime); // calcula o tempo de jogo
	        updateHighScores(thisGameTime);                    // atualiza os highscores
	        printHighScores();
		} else {
			loadRoom();
		}
    }
	
	private void checkGameState() {
	    if (hasPlayerLost()) {
	        ImageGUI.getInstance().setStatusMessage("Perdeste :( A recomeçar...");
	        restartGame();
	    } else if (currentRoom.isLevelComplete()) {
	        handleNextRoom();
	    }
	}
	
	
	
	
	public boolean hasPlayerLost() {
        return currentRoom.getManel().getLives()<=0;
    }
	
	

    private void loadHighScores() {
        try (Scanner scanner = new Scanner(new File("highscores.txt"))) { 
            while (scanner.hasNextLine()) {
            	String line=scanner.nextLine();
            	String[]parts=line.split(";");
            	Time time = new Time(parts[1]);
                highScores.add(new HighScore(parts[0],time));
            }
            Collections.sort(highScores);
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Ficheiro não encontrado.");
        }
    }

    private void saveHighScores() {
        try (PrintWriter writer = new PrintWriter(new File("highscores.txt"))) {
            for (HighScore score : highScores) {
                writer.println(score.toString());
            }
        } catch (FileNotFoundException e) {
            System.err.println("Erro ao salvar highscores");
        }
    }
    
    
    private void updateHighScores(Time thisGameTime) {
    	highScores.add(new HighScore(playerName,thisGameTime));
        Collections.sort(highScores);
        if (highScores.size() > 10) {
            highScores = highScores.subList(0, 10);
        }
        saveHighScores();
    }
    
    private void printHighScores() {
    	System.out.println("Highscores:"); 
    	for (HighScore t : highScores) {
    		System.out.println(t);
    	}
    }

   



}
