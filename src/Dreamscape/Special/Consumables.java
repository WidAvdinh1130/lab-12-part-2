package Dreamscape.Special;

import Dreamscape.main.Game;
import Dreamscape.main.Item;

public class Consumables extends Item{
    private int healing;
	//constructor
	public Consumables(String n, boolean c, int h) {
		super(n, c);
        healing = h;
	}
    public void eat() {
            //when chosen heal the anteater 
            Game.getPersonalItem("Anteater").addHP(healing);
            Game.rmItem(this);
    }
    public int getHeal() {
        return healing;
    }
}