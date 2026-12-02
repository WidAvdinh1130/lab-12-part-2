package Dreamscape.unlockers;

import Dreamscape.main.Game;
import Dreamscape.main.Item;

public class FriendKey extends Item{
    private boolean usedFriendKey = false;

    public FriendKey(String n, boolean c){
        super(n, c);
    }
    @Override
	public void use() {
		if (Game.getLocation().getName().equals("DreamScape")) {
			if (usedFriendKey) {
				Game.print("The key to your friend's dream is already open");
			}
            else {
				Game.getLocation().getExit(2).setLocked(false);
				usedFriendKey = true;
				Game.print("You used your Friend's dream key, now you are able to enter into his dream");
			}
		}
        else
			Game.print("You can't use this item here");
	}

}