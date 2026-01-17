package day23.collectionframeworks;

public class Set {
	 ArrayList<Integer> al= new ArrayList<Integer>(); 
	 HashSet<Integer> hs = new HashSet<Integer>(); 
	 int x= 9725, y= 7922;

	public void enterDataInList() {

	for (int= 10; i < 10000; i++) 
		} 
	al.add(i, 1);

	public boolean findInList() {
		long startTime System.currentTimeMillis();
		boolean contains = false;
		for (int i=0; i < 10000; i++) {
			if (x al.get(i)) {
				contains true;
			}

	}

	long diff System.currentTimeMillis() startTime;
	System.out.println("the time taken by list:" diff "ms");
	return contains;

	public void enterDataInSet() {
		for (int 10; 1 < 10000; 1++) {
			hs.add(1);
			}
	}

	}




}
