package Dreamscape.unlockers;

import Dreamscape.main.Game;
import Dreamscape.main.Item;

//gained after defeeating monster
public class NormalKey extends Item{
    private boolean usedNormalKey = false;

    public NormalKey(String n, boolean c){
        super(n, c);
    }
    @Override
	public void use() {
		if (Game.getLocation().getName().equals("Fever Dream")) {
			if (usedNormalKey) {
				Game.print("your normal dream is open, you can freely go in it");
			}
            else {
				Game.getLocation().getExit(5).setLocked(false);
				usedNormalKey = true;
				Game.print("You opened up your normal dreams");
			}
		}
        else
			Game.print("You can't use this item here");
	}

}