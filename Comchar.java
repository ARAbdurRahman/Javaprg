package programs;
import java.util.ArrayList;
import java.util.HashMap;
public class Comchar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  char c[]=new char[5];
  c[0]='a';
  c[1]='b';
  c[2]='c';
  c[3]='d';
  c[4]='e';
  ArrayList<Character> cha = new ArrayList<Character>();
  ArrayList<Character> sam = new ArrayList<Character>();

  
  cha.add('j');
  cha.add('b');
  cha.add('c');
  cha.add('m');
  cha.add('k');
  
  for(int i=0;i<c.length;i++)
  {
	  char g=c[i];
	  if(cha.contains(g))
	  {
		  sam.add(g);
	  }
  }
  System.out.println(sam);
  
	int[] fir=new int[4];
	fir[0]=1;
	fir[1]=2;
	fir[2]=3;
	fir[3]=4;
	int[] sec=new int[4];
	sec[0]=4;
	sec[1]=7;
	sec[2]=2;
	sec[3]=9;
	ArrayList<Integer> inte = new ArrayList<Integer>();
	for(int i=0;i<fir.length;i++)
	{
		for(int j=0;j<sec.length;j++)
		
	{
			if(fir[i]==sec[j])
			{
				int news=fir[i];
				inte.add(news);
			}
	}
		
	}
	System.out.println(inte);
	
	// select * from employ where salary=(select max(salary) from employ where salary<(select max(salary) from employ where salary<(select max(salary) from employ)));

	
	char[] ori = {'A', 'B', 'C', 'D', 'E'};

   
    ArrayList<Character> rev = new ArrayList<>();
    for (int i = ori.length - 1; i >= 0; i--) {
        rev.add(ori[i]);
    }

   
    boolean ans = true;
    for (int i = 0; i < ori.length; i++) {
        if (ori[i] != rev.get(ori.length - 1 - i)) {
            ans = false;
            break;
        }
    }

    if (ans) {
        System.out.println(" The ArrayList is the reverse of the array.");
    } else {
        System.out.println(" The ArrayList is NOT the reverse of the array.");
    }
    
    String input = "anand";

    ArrayList<Character> single = new ArrayList<Character>();
    for (char sin : input.toCharArray()) {
        single.add(sin);
    }

    HashMap<Character, Integer> count = new HashMap<>();
    for (char  sin: single) {
        if (count.containsKey(sin)) {
        	count.put(sin, count.get(sin) + 1);
        } else {
            count.put(sin, 1);
        }
    }

    // Step 3: Display the results
    System.out.println("Character counts:");
    for (char tot : count.keySet()) {
        System.out.println(tot + " → " + count.get(tot));
    }
	}
}
