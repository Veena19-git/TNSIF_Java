package org.tnsif.cg.c2tc.multipleinheritance;


interface Camera
{
	void takePhoto();
}

interface MusicPlayer
{
	void playMusic();
}


class SmartPhone implements Camera, MusicPlayer
{

	@Override
	public void playMusic()
	{
		System.out.println("Playing music in smartphone");
	}

	@Override
	public void takePhoto() 
	{
		System.out.println("Taking the photo with the smartphone");
	}	
}


public class MultipleInheritanceDemo {

	public static void main(String[] args)
	{
		SmartPhone sp=new SmartPhone();
		sp.playMusic();
		sp.takePhoto();
	}

}
