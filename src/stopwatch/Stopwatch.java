package stopwatch;

public class Stopwatch implements Runnable {

	public void run() {
		System.out.println(Thread.currentThread().getName() + " has started counting");
		int timeElapsed = 0;

		for (int i = 0; i < 120; i++) {
			try {
				Thread.sleep(1000);
				timeElapsed++;
			} catch (InterruptedException e) {
				handleResult(timeElapsed);
				return;
			}
		
		}
	}
	
	private void handleResult(int timeElapsed) {
	    int difference = timeElapsed - 30;
	    
	    if (timeElapsed < 30) {
	        System.out.printf("Too early! You pressed after only %d seconds. (%d seconds off)\n", timeElapsed, difference);
	    } else if (timeElapsed == 30) {
	        System.out.println("Congrats! You pressed after exactly 30 seconds!");
	    } else {
	        System.out.printf("Too late! You pressed after %d seconds. (+%d seconds off)\n", timeElapsed, difference);
	    }
	}
}

