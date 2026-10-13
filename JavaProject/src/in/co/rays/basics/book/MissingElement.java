package in.co.rays.basics.book;

public class MissingElement {
	public static void main(String[] args)
	{
		int[] a= {20,30,24,14,37,40};
		int[] b= {20,14,30,37,40,2};
		int miss=0;
		for(int i=0;i<a.length;i++) {
           for(int j=0;j<b.length;j++) {
        	    if(a[i]==b[j])
        	    	  continue;   	    	 
        	    else
        	    	    miss=b[j];
           }
     
		}
		System.out.println(miss);
	}

}
