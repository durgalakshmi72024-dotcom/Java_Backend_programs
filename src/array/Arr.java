package array;
public class Arr {
	public static void main(String[] args) { 
	int a[]= {4,7,0,8};
		int b[]= {0,0,0,0};
		int count=0;
		for(int i=1;i<=a.length;i++) {
			if(i !=0) {
              count=count+1;
              System.out.println(a[i]);
			}
		}for(int i=1;i<=a.length;i++) {
		System.out.println(b[i]);
		
		}
		
	}

}
