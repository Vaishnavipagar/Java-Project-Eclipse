package com.listExample;

import java.util.LinkedList;

public class MainSong {

	public static void main(String[] args) {
		 LinkedList<song> list = new LinkedList<song>();
		
		song song1=new song(1, "Kesariya", "Arijit Singh", "Brahmastra");
        song song2=new song(2, "Apna Bana Le", "Arijit Singh", "Bhediya");
        song song3=new song(3, "Tum Hi Ho", "Arijit Singh", "Aashiqui 2");
        song song4=new song (4, "Shayad", "Arijit Singh", "Love Aaj Kal");
        song song5=new song (5, "Tera Ban Jaunga", "Akhil Sachdeva", "Kabir Singh");
        song song6=new song(6, "Raabta", "Arijit Singh", "Agent Vinod");
        song song7=new song(7, "Bekhayali", "Sachet Tandon", "Kabir Singh");
        song song8=new song(8, "Raatan Lambiyan", "Jubin Nautiyal", "Shershaah");
        song song9=new song(9, "Galliyan", "Ankit Tiwari", "Ek Villain");
        song song10=new song(10, "Jeene Laga Hoon", "Atif Aslam", "Ramaiya Vastavaiya");
        
        
        list.add(song1);
        list.add(song2);
        list.add(song3);
        list.add(song4);
        list.add(song5);
        list.add(song6);
        list.addFirst(song7);
        list.add(song8);
        list.add(song9);
        list.add(song10);
        
        for (song s : list) {
            System.out.println(s);
        }
       }
		
  
	}


