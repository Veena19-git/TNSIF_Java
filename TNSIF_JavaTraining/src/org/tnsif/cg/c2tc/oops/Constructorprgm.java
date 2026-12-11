package org.tnsif.cg.c2tc.oops;

class PUBGPlayer1
{
	int playerID;
	String playerName;
	String playerType;
	int health;
	
	PUBGPlayer1()
	{
		playerID=0;
		playerName="Guest";
		playerType="Soldier";
		health=100 ;
	}
	PUBGPlayer1(int playerID,String playerName, String playerType,int health )
	{
		this.playerID=playerID;
		this.playerName=playerName;
		this.playerType=playerType;
		this.health=health ;
	}
	
	void displayPlayer()
	{
		System.out.println("PlayerID :"+playerID);
		System.out.println("PlayerName : "+playerName);
		System.out.println("playerType : "+playerType);
		System.out.println("Health : "+health);
		System.out.println("--------");
	}

}
public class Constructorprgm {

	public static void main(String[] args) {
		PUBGPlayer1 pg1=new PUBGPlayer1();
		System.out.println("Guest Player");
		 pg1.displayPlayer();
		
		
		PUBGPlayer1 pg2=new PUBGPlayer1(12,"Hema","Army",30);
		 System.out.println("Registered Player");
		 pg2.displayPlayer();

	}

}