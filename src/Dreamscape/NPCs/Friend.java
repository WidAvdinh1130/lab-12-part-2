package Dreamscape.NPCs;
import java.util.Scanner;

import Dreamscape.main.Game;
import Dreamscape.main.Item;
import Dreamscape.unlockers.Shovel;

public class Friend extends NPC {
    private int ConvoNum = 0;
    public Friend(String n) {
        super(n);
	}

    @Override
	public void give(Item i) {
		if(i.getName().equals("Shovel")) {
			say("thanks man, you're a good man");;
			Game.rmItem(i);
		}
		else {
			say("I don't want your garbage");
		}
	}

	@Override
	public void talk() {
		switch (ConvoNum) {
		case 0:
			talk0();
			break;
        case 1:
            talk1();
            break;
        case 2:
            talk2();
            break;
        case 3:
            talk3();
            break;
        case 21:    
            talk21();
            break;
        case 211:
            talk211();
            break;
        case 31:
            talk31();
            break;
        default:
            say("Uhh okay, for some reason I cannot hear you talk and I can't read lips, can you say that again, or say something else\n");
            break;
        }
	}

	public void talk0() {
		say(getName() + ":" + "Sup man how you doing?");
		String[] responses = { "1. What are you doing?", "2. what do you have", "3. Did you know that you are in a dream?\n" };
        int option = -1;
        try {
		    option = getResponse(responses);
        }
        catch(Exception e) {
            option = -1;
        }
		switch (option) {
            case 1:
                say("I am just camping, making some smores\n");
                ConvoNum = 1;
                break;
            case 2:
                say("I got a shovel on me and a backpack with some stuff in it");
                ConvoNum = 2;
                break;
            case 3:
                say("What the hell, are you a figment of my dream?\n");
                ConvoNum = 3;
                break;
            default:
                say("Uhh okay, for some reason I cannot hear you talk and I can't read lips, can you say that again, or say something else\n");
                ConvoNum = 0;
                break;
		}
	}
    public void talk1() {
		say(getName() + ":" + "No, make one yourself?");
		String[] responses = { "1. Why not", "2. How to make a smore", "3. Where are the smore recipes to make it myself", "4. can we go back to our first conversation, please\n" };
		int option = -1;
        try {
		    option = getResponse(responses);
        }
        catch(Exception e) {
            option = -1;
        }
		switch (option) {
            case 1:
                say("It's mine okay, I worked so hard for this one so I deserved it\n");
                ConvoNum = 0;
                break;
            case 2:
                say("You need a cracker, chocolate, and a marshmallow, then you roast the marshmallow on the fireplace and put it in between the graham cracker and chocolate\n");
                ConvoNum = 0;
                break;
            case 3:
                say("Sorry can't make smores in another person dream\n");
                ConvoNum = 0;
                break;
            case 4:
                say("Sure things\n");
                ConvoNum = 0;
                break;
            default:
                say("Uhh okay, for some reason I cannot hear you talk and I can't read lips, can you say that again, or say something else\n");
                break;
		}
	}

    public void talk2() {
        say(getName() + ":" + "Uhh, why do you want a shovel\n");
        String[] responses = { "1. It's to kill the giant cockroach in my dream", "2. it is to dig up that hole","3. Can we go back to our first conversation, please" };
        int option = -1;
        try {
		    option = getResponse(responses);
        }
        catch(Exception e) {
            option = -1;
        }
        switch (option) {
            case 1:
                say("Dude, you can't kill a dream, or nightmare with a shovel, you need special anteaters, you just gotta find them\n");
                ConvoNum = 21;
                break;
            case 2:
                if(Game.getPersonalItem("Shovel") != null) {
                    say("You already have a shovel, I don't have multiple\n");
                }
                else {
                    say("Alright then here you go\n");
                    Shovel Shovel1 = new Shovel("Shovel", true);
                    Game.addItem(Shovel1);
                    Game.print("You got a shovel from " + getName() + "\n");
                }
                ConvoNum = 0;
                break;
            case 3:
                say("Sure things\n");
                ConvoNum = 0;
                break;
            default:
                say("Uhh okay, for some reason I cannot hear you talk and I can't read lips, can you say that again, or say something else\n");
                break;
        }
    } 

    public void talk21() {
        say(getName() + ":" + "Dude, you can't kill a dream, or nightmare with a shovel, you need special anteaters, you just gotta find them\n");
        String[] responses = { "1. Then where is this special anteater?", "2. Can we go back to our first conversation, please" };
        int option = -1;
        try {
		    option = getResponse(responses);
        }
        catch(Exception e) {
            option = -1;
        }
        switch (option) {
            case 1:
                say("normally they are on the surface, but the ones in dreams are underground, you gotta dig for them\n");
                ConvoNum = 211;
                break;
            case 2:
                say("Sure things\n");
                ConvoNum = 0;
                break;
            default:
                say("Uhh okay, for some reason I cannot hear you talk and I can't read lips, can you say that again, or say something else\n");
                break;
        }
    }
    
    public void talk211() {
        say(getName() + ":" + "You might have to dig to find these ant eaters\n");
        String[] responses = { "1. Can I borrow your shovel to find one?", "2. Can we go back to our first conversation, please" };
        int option = -1;
        try {
		    option = getResponse(responses);
        }
        catch(Exception e) {
            option = -1;
        }
        switch (option) {
            case 1:
                if(Game.getPersonalItem("Shovel") != null) {
                    say("You already have a shovel, I don't have multiple\n");
                }
                else {
                    say("Alright then here you go\n");
                    Shovel Shovel1 = new Shovel("Shovel", true);
                    Game.addItem(Shovel1);
                    Game.print("You got a shovel from " + getName() + "\n");
                }
                ConvoNum = 0;
                break;
            case 2:
                say("Sure things\n");
                ConvoNum = 0;
                break;
            default:
                say("Uhh okay, for some reason I cannot hear you talk and I can't read lips, can you say that again, or say something else\n");
                break;
        }
    }

    public void talk3() {
        say(getName() + ":" + "Are you real or fake?\n");
        String[] responses = { "1. No no no no, I am real, I am real, I am just having a fever dream and for some reason I cannot wake up and there is a giant cockroach and I am scared of cockroaches and then I am able to go to other people's dreams and now I am here", "2. Can we go back to our first conversation, please" };
        int option = -1;
        try {
		    option = getResponse(responses);
        }
        catch(Exception e) {
            option = -1;
        }
        switch (option) {
            case 1:
                say("Okay, sounds like a nightmare, you would need a special anteater to defeat your worst nightmares and escape\n");
                ConvoNum = 31;
                break;
            case 2:
                say("no, I must know if you are real or not\n");
                break;
            default:
                say("Uhh okay, for some reason I cannot hear you talk and I can't read lips, can you say that again, or say something else\n");
                break;
        }
    }
    public void talk31() {
        say(getName() + ":" + "If you wanna find these ant eaters then you gotta dig underground, for these special dream consuming ant eaters\n");
        String[] responses = { "1. Okay, should I use my hands?", "2. Can we go back to our first conversation, please" };
        int option = -1;
        try {
		    option = getResponse(responses);
        }
        catch(Exception e) {
            option = -1;
        }
        switch (option) {
            case 1:
                say("that would be way too long, I could lend you a shovel if you'd like\n");
                Scanner input = new Scanner(System.in);
				String confirm = input.nextLine();
                if (confirm.equals("yes") && Game.getPersonalItem("Shovel") != null) {
                    say("You already have a shovel, I don't have multiple\n");
                }
                else if (confirm.equals("yes")) {
                    say("Alright then here you go\n");
                    Shovel Shovel1 = new Shovel("Shovel", true);
                    Game.addItem(Shovel1);
                    Game.print("You got a shovel from " + getName() + "\n");
                }
                else{
                    say("okay then if you need anything I'll be here?");
                }
                break;
            case 2:
                say("Sure things\n");
                ConvoNum = 0;
                break;
            default:
                say("Uhh okay, for some reason I cannot hear you talk and I can't read lips, can you say that again, or say something else\n");
                break;
        }
    }
    @Override
    public void fight() {
		Game.print("you tried fighting your friend but any attacks you make goes through him");
	}
}
