package com.java.basics;
class Media {
	void play()
	{
		System.out.println("Playing Media");
	}
}
class MP4Video extends Media {
	@Override
	void play()
	{
		System.out.println("Playing Video");
	}
}
class MP3Audio extends Media{
	@Override
	void play()
	{
		System.out.println("Playing Audio");
	}
}
class LiveStreams extends Media{
	@Override
	void play()
	{
		System.out.println("Paying Live Stream");
	}
}

public class overridePoly_videoPlayer {

	public static void main(String[] args) {
		Media m;
	
		m=new MP4Video();
		m.play();
		
		m=new MP3Audio();
		m.play();
		
		m=new LiveStreams();
		m.play();

	}

}