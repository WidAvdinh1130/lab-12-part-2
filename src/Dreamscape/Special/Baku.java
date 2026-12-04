package Dreamscape.Special;

import Dreamscape.main.Item;

//after getting the anteater it can fight the NPC monster
public class Baku extends Item{
        private int health;
        private int damage;

    public Baku(String n, Boolean c, int h, int d) {
		super(n, c);
		health = h;
		damage = d;
	}
    public int attack() {
        int attack_pen = (int)(Math.random() * 26);
        int attack_dmg = damage - attack_pen;
        if(attack_dmg < 0){
            attack_dmg = 0;
        }
        return attack_dmg;
    }
    public void hurt(int recieved_dmg, boolean defend){
        if(defend){
            health = health - ((int) (recieved_dmg / 2));
        }
        else{
            health = health - recieved_dmg;
        }
        if(health < 0) {
            health = 0;
        }
    }
    public int getHealth(){
        return health;
    }
    public int getAttack(){
        return damage;
    }
    public void addHP(int healing) {
        health += healing;
    }
    public void setHealth(int h) {
        health = h;
    }
}
