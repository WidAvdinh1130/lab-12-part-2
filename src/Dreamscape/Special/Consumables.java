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
        if(!Game.getPersonalItem("Baby Anteater").equals(null)) {
            Game.getPersonalItem("Baby Anteater").addHP(healing);
            Game.rmItem(this);
            }
        }
}