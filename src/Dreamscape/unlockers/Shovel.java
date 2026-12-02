package Dreamscape.unlockers;

import Dreamscape.main.Game;
import Dreamscape.main.Item;

//gained after talking to friend
public class Shovel extends Item{
    private boolean usedShovel = false;

    public Shovel(String n, boolean c){
        super(n, c);
    }
    @Override
	public void use() {
		if (Game.getLocation().getName().equals("Friend's Dream")) {
			if (usedShovel) {
				Game.print("The hole is already open");
			}
            else {
				Game.getLocation().getExit(5).setLocked(false);
				usedShovel = true;
				Game.print("You used the shovel, inside there is a cave");
			}
		}
        else
			Game.print("You can't use this item here");
	}
}
