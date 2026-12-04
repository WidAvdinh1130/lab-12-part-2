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
				Game.getLocation().setDescription("Fever Dream", "The world is no longer spinning around you, the sky stabalizing color to a cyan blue. Buildings are staying in one place, entites'forms are stabalizing. To the east is a portal that leads to the DreamScape. The nightmare portal is still there. Below you is a portal to a more stable dream");
			}
		}
        else
			Game.print("You can't use this item here");
	}

}