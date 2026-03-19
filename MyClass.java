package projectdavid;
import java.util.ArrayList;

public class MyClass {

    public static void main(String[] args){
    	ArrayList<ArrayList<Object>> people = new ArrayList<>();
    	
    	ArrayList<Object> person1 = new ArrayList<>();
    	person1.add("Abram");
    	person1.add(20);
    	
    	ArrayList<Object> person2 = new ArrayList<>();
    	person2.add("Bob");
    	person2.add(21);
    	
    	ArrayList<Object> person3 = new ArrayList<>();
    	person3.add("Calvin");
    	person3.add(22);
    	
    	people.add(person1);
    	people.add(person2);
    	people.add(person3);
    	
    	for (ArrayList<Object> person : people) {
    		System.out.println("Name: " + person.get(0) + ", Age: " + person.get(1));
    	
        }

    }
}