package Dreamscape.NPCs;
import java.util.HashMap;
import java.util.Scanner;

import Dreamscape.main.Game;
import Dreamscape.main.Item;
import Dreamscape.unlockers.NormalKey;

public class Giant_Cockroach extends NPC {
    private int fightnum = 0;
    private int health = 200;
    public Giant_Cockroach(String name) {
        super(name);
    }
    @Override
    public void fight() {
        if (Game.getPersonalItem("Anteater") == null) {
            say("You don't have anything strong enough to fight it");
            return;
        }
        else if(health <= 0) {
                win();
            }
        else if(Game.getPersonalItem("Anteater").getHealth() <= 0) {
                lose();
            }
        else {
            say("Health: " + health);
		    say("You are going to fight you greatest nightmare, the giant cockroach with your wee little anteater, good luck\n");
            fightnum = (int)(Math.random() * 4);
            switch (fightnum) {
                case 0:
                case 1:
                case 2:
                    fightNormal();
                    break;
                case 3:
                    fightCrit();
                    break;
                default:
                    say("What did you do?\n");
                    break;
            }

        }
	}

	public void fightNormal() {
        boolean defend = false;
        say("giant cockroach is preparing a normal attack\n");
		String[] responses = { "1. Attack", "2. Defend", "3. Heal\n" };
        int option = 0;
        try {
		    option = getResponse(responses);
        }
        catch (Exception e) {
            option = 0;
        }
		switch (option) {
            case 1:
                say("You attack the cockroach with your anteater\n");
                int damage = Game.getPersonalItem("Anteater").attack();
                say("Anteater dealth " + damage + " damage to the cockroach\n");
                health -= damage;
                break;
            case 2:
                say("Your anteater takes a defensive position");
                defend = true;
                break;
            case 3:
                say("Consumables to use:\n");
                if(Game.getInventory().size()>0){
                    for (int i = 0; i < Game.getInventory().size(); i++) {
                        Item c = Game.getInventory().get(i);
                        say(i + ": " + c.getName() + " heals " + c.getHeal() + " health\n");
                    }
                    say("which one do you want your animal to eat");
                    int choice = 0;
                    try {
		                choice = Game.getChoices(Game.getInventory());
                    }
                    catch (Exception e) {
                        choice = 0;
                    }
                    if (choice <= 0 || choice >= Game.getInventory().size()) {
                        System.out.println("Invalid choice!");
                    }
                    else if(Game.getInventory().get(choice).getHeal() > 0){
                        Game.getInventory().get(choice).eat();
                        say("you are healed");
                    }
                    else{
                        say("that is not edible");
                    }
                }
                break;
            default:
                say("you did something randomly\n");
                break;
		}
        int dealt = (int)(Math.random() * 21);
        say("The cockroach attacks and dealth " + dealt + " damage to your anteater\n");
        Game.getPersonalItem("Anteater").hurt(dealt, defend);
        defend = false;
            say("Anteater health: " + Game.getPersonalItem("Anteater").getHealth());
	}
    public void fightCrit() {
        boolean defend = false;
        say("giant cockroach is preparing a massive attack\n");
		String[] responses = { "1. Attack", "2. Defend", "3. Heal\n" };
		int option = 0;
        try {
		    option = getResponse(responses);
        }
        catch (Exception e) {
            option = 0;
        }
		switch (option) {
            case 1:
                say("You attack the cockroach with your anteater\n");
                int damage = Game.getPersonalItem("Anteater").attack();
                say("Anteater dealth " + damage + " damage to the cockroach\n");
                health -= damage;
                break;
            case 2:
                say("Your anteater takes a defensive position");
                defend = true;
                break;
            case 3:
                say("Consumables to use:\n");
                if(Game.getInventory().size()>0){
                    for (int i = 0; i < Game.getInventory().size(); i++) {
                        Item c = Game.getInventory().get(i);
                        say(i + ": " + c.getName() + " heals " + c.getHeal() + " health\n");
                    }
                    say("which one do you want your animal to eat");
		            int choice = Game.getChoices(Game.getInventory());
                    if (choice < 0 || choice >= Game.getInventory().size()) {
                        System.out.println("Invalid choice!");
                    }
                    else if(Game.getInventory().get(choice).getHeal() > 0){
                        Game.getInventory().get(choice).eat();
                        say("you are healed");
                    }
                    else{
                        say("that is not edible");
                    }
                }
                break;
            default:
                say("you did something randomly\n");
                break;
            }
        int dealt = (int)(Math.random()+1) * 20;
        say("The cockroach attacks and dealth " + dealt + " damage to your anteater\n");
        Game.getPersonalItem("Anteater").hurt(dealt, defend);
        defend = false;
            say("Anteater health: " + Game.getPersonalItem("Anteater").getHealth());
	}
    public void win() {
        say("You have defeated the cockroach\n");
        NormalKey nKey = new NormalKey("Normal Key", true);
        Game.addItem(nKey);
        Game.getLocation().getRoomPop().remove(getName());
    }
    public void lose() {
        say("Your anteater has fainted, bring it back home to revive it\n");
    }
    @Override
    public void talk() {
		Game.print("You can't reason witht he roach");
    }


}
