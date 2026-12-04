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
				Game.getLocation().setDescription("DreamScape", "Inside the Dream Scape you see many different portals to other people's dreams playing out. Some dreams start appearing while others close, signaling the end of REM sleep. Maybe you could go somewhere, in order to get out of your dreams Going west means going back to your fever dream portal. Heading North you see a portal of your friend camping");

			}
		}
        else
			Game.print("You can't use this item here");
	}

}