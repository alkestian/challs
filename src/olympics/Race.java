package olympics;

import java.util.HashMap;
import java.util.Map;

public class Race {
	
	private static HashMap<String, Double> runners = new HashMap<String, Double>();
	
	private static Thread[] threads = new Thread[4];
	
	public static void main(String[] args) {
		runners.put("Usain Bolt", 09.810);
		runners.put("Justin Gatlin", 09.890);
		runners.put("Andre De Grasse", 09.910);
		runners.put("Yohan Blake", 09.930);
		
		try {
            System.out.println("ON YOUR MARKS...");
            Thread.sleep(2000);
            
            System.out.println("READY...");
            Thread.sleep(3000);
            
            System.out.println("BANG! Race Started");

            int i = 0;
            for (Map.Entry<String, Double> entry : runners.entrySet()) {
                Thread t = new Thread(new Runner(entry.getKey(), entry.getValue()));
                threads[i] = t;
                i++;
            }
            for (Thread t : threads) {
            	t.start();
            }
            
            String s = "Hello";
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
	}

}
