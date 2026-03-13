package pt.iscte.poo.game;


public class Time implements Comparable<Time>{
	
	private final long totalSegundos;
	
	public Time(long segs) {
	    if (segs < 0) {
	        throw new IllegalArgumentException();
	    }
	    this.totalSegundos = segs;
	}
	
	public Time(String time) {
        String[]s= time.split(":");
        if (s.length != 2) {
            throw new IllegalArgumentException();
        }
        int minutes = Integer.parseInt(s[0]);
        int seconds = Integer.parseInt(s[1]);

        if (seconds < 0 || seconds >= 60 || minutes < 0) {
            throw new IllegalArgumentException();
        }

        this.totalSegundos = minutes * 60 + seconds;
    }
	

	
	public long getMinutes() {
        return totalSegundos / 60;
    }
	
	public long getSeconds() {
        return totalSegundos % 60;
    }

	public long getTotalSegundos() {
		return totalSegundos;
	}
	

	
	public Time subtract(Time other) {
        long sub=this.totalSegundos-other.getTotalSegundos();
        if (sub<0) {
            throw new IllegalArgumentException();
        }
        return new Time(sub);
    }
	
	
	@Override
	//descendente
    public int compareTo(Time other) {
		return (int)(this.totalSegundos-other.totalSegundos);
    }
		
	public String toString() {
        return getMinutes()+":"+getSeconds();
    }

}
