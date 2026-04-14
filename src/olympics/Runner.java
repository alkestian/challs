package olympics;

public class Runner implements Runnable {

	private String name;
	private double recordTime;
	
	public Runner(String name, double recordTime) {
		this.name = name;
		this.recordTime = recordTime;
	}
	
	@Override
	public void run() {
		try {
			Thread.sleep((long)recordTime * 1000);
			
			System.out.printf("FINISH: %s took %.2f to finish\n", name, recordTime);
		} catch (Exception e) {
			Thread.currentThread().interrupt();
		}
	}

}
