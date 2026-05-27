package Multithreading;

public class GarbageCollection {
	public void finalize()//it is multithreading daemon thread and finalize method la deto
	//which it is called garbage collecter
	{
		System.out.println(Thread.currentThread().isDaemon());
		System.out.println("YEH KACHRA HAI _ ISKO SAAF KARO");
	}

	public static void main(String[] args) {
	GarbageCollection obj1=new GarbageCollection();
	obj1=null;
	
	GarbageCollection obj2=new GarbageCollection();
	obj2=null;
	
	GarbageCollection obj3=new GarbageCollection();
	System.out.println(obj3.hashCode());
	
	System.gc();//garbage collecter

	}

}
