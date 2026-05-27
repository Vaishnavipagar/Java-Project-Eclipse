package ObjectClassExample;

public class Songs {
	 private int id;
	    private String name;
	    private String singer;
	    private String movie;

	    public Songs() {

	    }

	    public Songs(int id, String name, String singer, String movie) {
	        this.id = id;
	        this.name = name;
	        this.singer = singer;
	        this.movie = movie;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public int getId() {
	        return id;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setSalary(String siner) {
	        this.singer = singer;
	    }

	    public String getsinger() {
	        return singer;
	    }

	    public void setmovie(String movie) {
	        this.movie = movie;
	    }

	    public String getmovie() {
	        return movie;
	    }
	    public String toString(){
	        return "Songs [id=" + id + ", name=" + name +", singer=" + singer + ",movie=" +movie + "]";
	    }
	}
	//we took here toString that's why we directly print in main class without creating display method
	//right click,quick fix,source,generate toString,Select All,Generate

