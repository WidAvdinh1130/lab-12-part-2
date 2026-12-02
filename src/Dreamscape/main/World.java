package Dreamscape.main;

import Dreamscape.Special.Consumables;
import Dreamscape.unlockers.FriendKey;
import Dreamscape.Special.Storage;
import Dreamscape.NPCs.NPC;
import Dreamscape.Special.Baku;
import Dreamscape.NPCs.Friend;

import java.util.HashMap;

public class World {
	public static HashMap<String,Room> houseData = new HashMap<>();
	public static Room buildWorld() {

		Room feverDream = new Room("Fever Dream", false);
		Room dreamScape = new Room("DreamScape", false);
		Room friendDream = new Room("Friend's Dream", true);
		Room nightmare = new Room("Nightmare", false);
		Room bakuPlace = new Room("Anteater's Paradise", true);
		Room normalDream = new Room("Your dream", true);
		
		Item dalokah_bar = new Consumables("Dalokah Bar", true, 10);
		Item giga_ant = new Consumables("Giga-Ant", true, 15);
		Item friend_key = new FriendKey("Friend's key", true);
		Item mushrooms = new Consumables("Mushrooms", true, 5);
		Item car = new Item("upside-down car", false);
		Item zenith = new Item("Zenith", false);
		Item Fischbach = new Item("Mr. Fischbach", false);
		Item egg = new Consumables("Egg", true, 0);
		Item bad_memory = new Consumables("Bad Memory", true, 25);
		Item F_heal = new Consumables("Full Heal potion", true, 100);
		Item stars = new Item("Star", false);
		Item platinum = new Item("Platinum", false);
		Item sheep = new Item("Jumping Sheep", false);
		Item thermostat = new Item("Thermostat", true);
		Item cloud = new Consumables("Cottom Candy Clouds", true, 15);
		Item marshmellow = new Consumables("Marshmellow", true, 10);
		Item marshmellow_artist = new Item("Marshmellow the artist", false);
		Item cracker = new Consumables("Cracker", true, 10);
		Item chocolate = new Consumables("Chocolate bar", true, 10);
		Item tent = new Item("Tent", false);
		Item fire = new Item("Fire", false);
		Item frozen_ant = new Consumables("Frozen Ants", true, 30);
		Item mega_nut = new Consumables("Mega nut", true, 50);
		Item baby_anteater = new Baku("Baby Anteater", true, 100, 25);
		Item jukebox = new Item("Jukebox", true);
		Item dream_minecraft = new Item("Dream from Minecraft", false);
		Item condensed_nightmare = new Consumables("Condensed Nightmare", true, 90);

		HashMap<String, Item> FD_map = new HashMap<>();
		FD_map.put(dalokah_bar.getName(), dalokah_bar);
		FD_map.put(egg.getName(), egg);
		FD_map.put(bad_memory.getName(), bad_memory);

		
		HashMap<String, Item> NM_map = new HashMap<>();
		NM_map.put(F_heal.getName(), F_heal);

		HashMap<String, Item> BP_map = new HashMap<>();
		BP_map.put(marshmellow.getName(),marshmellow);
		BP_map.put(cracker.getName(), marshmellow);
		BP_map.put(chocolate.getName(), chocolate);

		HashMap<String, Item> F_map = new HashMap<>();
		F_map.put(condensed_nightmare.getName(), condensed_nightmare);
		
		Item fever_chest = new Storage("Chest", false, FD_map);
		Item nightmare_chest = new Storage("Chest", false, NM_map);
		Item backpack = new Storage("Backpack", false, BP_map);
		Item dream_fridge = new Storage("Dream Fridge", false, F_map);

		feverDream.addItem(giga_ant);
		feverDream.addItem(friend_key);
		feverDream.addItem(mushrooms);
		feverDream.addItem(car);
		feverDream.addItem(zenith);
		feverDream.addItem(Fischbach); 
		dreamScape.addItem(stars);
		dreamScape.addItem(platinum);
		dreamScape.addItem(sheep);
		dreamScape.addItem(thermostat);
		dreamScape.addItem(cloud);
		friendDream.addItem(marshmellow_artist);
		friendDream.addItem(tent);
		friendDream.addItem(fire);
		bakuPlace.addItem(frozen_ant);
		bakuPlace.addItem(mega_nut);
		bakuPlace.addItem(baby_anteater);
		bakuPlace.addItem(jukebox);
		bakuPlace.addItem(dream_minecraft);

		feverDream.addItem(fever_chest);
		nightmare.addItem(nightmare_chest);
		bakuPlace.addItem(dream_fridge);
		friendDream.addItem(backpack);

		NPC pootisbird = new Friend("megaknight");
		kitchen.putRoomPop(pootisbird.getName(), pootisbird);

		feverDream.addExit(dreamScape, 0);
		dreamScape.addExit(feverDream, 1);
		feverDream.addExit(nightmare, 4);
		nightmare.addExit(feverDream, 5);
		feverDream.addExit(normalDream,5);
		normalDream.addExit(feverDream,4);
		dreamScape.addExit(friendDream, 2);
		friendDream.addExit(dreamScape, 3);
		friendDream.addExit(bakuPlace, 5);
		bakuPlace.addExit(friendDream, 4);
		return feverDream;
	}
}
