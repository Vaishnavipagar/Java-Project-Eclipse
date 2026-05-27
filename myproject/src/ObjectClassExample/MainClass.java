package ObjectClassExample;

public class MainClass {
	public static void main(String args[]){
        Songs s1 = new Songs(101,"National Anthem","Sarala Devi chaudhurani","Bharat");
        Songs s2 = new Songs(202,"Shirmant Dagdusheth","Sonu nigam","Ganapati Bappar Morya");
        Songs s3 = new Songs(301,"Lag ja gale","Lata Mangeshkar","Woh kaun Thi?");
        Songs s4 = new Songs(404,"Dhinka Chika","Milka Singh","Ready");
        Songs s5 = new Songs(505,"Kehna hi kya","Chitra","Bombay");

//        System.out.println(s1.toString());   //same output as below(song details)
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4.getClass().getName());   //it will give pacakge name
        System.out.println(s5.getClass().hashCode());   //generate hashcode for s5(same op as below)
        System.out.println(s5.hashCode());
    }
}


