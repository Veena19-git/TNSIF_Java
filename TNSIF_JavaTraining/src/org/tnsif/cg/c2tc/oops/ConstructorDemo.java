package org.tnsif.cg.c2tc.oops;


class PUBGPlayer{
	int playerId;
	String playerName;
	String playerType;
	int health;
	
}
public class ConstructorDemo {

	public static void main(String[] args) {
		PUBGPlayer pg=new PUBGPlayer();
		System.out.println("PlayerID:" +pg.playerId);
		System.out.println("Player Name:" +pg.playerName);
		System.out.println("Player Type:" +pg.playerType);
		System.out.println("Health:" +pg.health);

	}

}
