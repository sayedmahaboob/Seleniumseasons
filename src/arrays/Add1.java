package arrays;

public class Add1 {
	
		public Add1() {
			System.out.println("you have entered a constructor");
		}
		public void add(int...a) {
			int res=0;
			for(int i=0;i<a.length;i++) {
				res=res+a[i];
			}
			System.out.println("sum of integers is "+res);
		
		}
		public void add(double...a) {
			double res=0;
			for(int i=0;i<a.length;i++) {
				res=res+a[i];
			}
			System.out.println("sum of double is "+res);
		
			
			
		}
		public void add(long x,long y) {
			
		}
		public void add(int x, int y, int z) {
			System.out.println("sum of x, y and z is "+(x+y+z));
			
		}

	}


