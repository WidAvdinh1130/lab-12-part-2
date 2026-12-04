package Dreamscape.main;

import java.io.Serializable;

public class Item implements Serializable{
    private String name;
    private boolean carry;
	//constructor
	public Item(String n, boolean c) {
		name = n;
		carry = c;
	}
    	public String getName(){
		return name;
	}
    	public void setName(String n){
		name = n;
	}
    	public void use() {
    		Game.print("You cannot use this item stupid");
    	}
    	public boolean canCarry(){
    		return carry;
    	}
    	public void open()	 {
    		Game.print("you can't open anything");
    	}
    	public void close() {
    		Game.print("You can't close anything");
    	}
    	public void read() {
    		Game.print("you read the item, but there is nothing to read because there is no words");
    	}
		public int attack() {
			Game.print("you screwed up somewhere to see the Attack");
			return 0;
    	}
    	public void hurt(int recieved_dmg, boolean defend){
			Game.print("you screwed up somewhere to see hurt");
    	}
    	public int getHealth(){
			Game.print("you screwed up to see the health of something");
    	    return 0;
    	}
    	public int getAttack(){
			Game.print("you screwed up to see attack of something");
        	return 0;
    	}
		public void addHP(int healing){
			Game.print("how the hell did you see this");
		}
		public int getHeal() {
        	return 0;
    	}
		public void eat() {
			Game.print("what");
		}
		public void setHealth(int h) {
		Game.print("you screwed up to set the health of something");
		}
		public boolean getOpenable(){
    		return false;
    	}
    	public String getOpenState(){
            return "openstate problem";
        }
    	public String toString() {
			String s = "";
			s += name;
			return s;
	}
}