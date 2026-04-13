package SnakeCode;

import java.io.BufferedInputStream;
import java.io.FileInputStream;

import javazoom.jl.player.Player;
/**Has a method MusicPlayer(String filename),
 * which able programmer use a short and meanful name as a string,
 * to play specified music.
 *
 * @Author Sizhou Yang-modified
 * @since 21
 */
public class MusicPlayer extends Thread
{
	private String filename;
	private Player player;

	public MusicPlayer(String filename)
	{
		this.filename = filename;
	}

	public void play()
	{
		new Thread()
		{
			@Override
			public void run()
			{
				super.run();
				try
				{
					BufferedInputStream bufferredMusic = new BufferedInputStream(new FileInputStream(filename));
					player = new Player(bufferredMusic);
					player.play();

				} catch (Exception e)
				{
					System.out.println(e);
				}
			}
		}.start();
	}



	public static void getMusicPlay(String filename)
	{
	MusicPlayer musicPlayer = new MusicPlayer(filename);
	musicPlayer.play();
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public Player getPlayer() {
		return player;
	}

	public void setPlayer(Player player) {
		this.player = player;
	}
}
