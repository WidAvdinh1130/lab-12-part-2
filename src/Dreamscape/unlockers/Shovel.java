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
				Game.getLocation().setDescription("Friend's Dream", "Heading into your Friend's dream you meet with them, camping out in the dark around a fire. Their favorite animals are ant eaters because of how funny they look and, myths about how they eat nightmares. Going South would be heading back to the Dream Scape. There is a hole big enough for you to fit into");
			}
		}
        else
			Game.print("You can't use this item here");
	}
}
