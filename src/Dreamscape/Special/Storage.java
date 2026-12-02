package Dreamscape.Special;

import Dreamscape.main.Game;
import Dreamscape.main.Item;


import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

//generic storege unit for nightmare chest, feverdream chest, backpack, fridge
public class Storage extends Item{
	private boolean openState;
    private boolean openable;
	public HashMap<String,Item> things;

	public Storage(String n, Boolean c, HashMap<String,Item> t) {
		super(n, c);
		openState = false;
        things = t;
        openable = true;
	}
    @Override
	public void open() {
		if (openState == false) {
			System.out.println("you opened the " + this.getName());
			openState = true;
            if(things.size() > 0){
                //spawn Items in chest to room inventory
                Iterator <Map.Entry<String, Item>> it = things.entrySet().iterator();
                while(it.hasNext()) {
                    Map.Entry<String, Item> entry = it.next();
                    Game.getLocation().addItem(entry.getValue());
                }
            }
			else {
				Game.print("There is nothing inside");
			}
        }
		else {
			Game.print("you can't open what's already opened");
		}
	}
    @Override
    public void close() {
		if(openState == true) {
			openState = false;
            //when chest closes remove items from chest when not in room
			Iterator <Map.Entry<String, Item>> it = things.entrySet().iterator();
            while(it.hasNext()) {
                Map.Entry<String, Item> entry = it.next();
                //if Item in chest not in Room remove Item from chest
                if(!entry.getValue().equals(Game.getLocation().getItem(entry.getKey()))) {
                    it.remove();
                }
            }
            if(things.size() > 0){
                Iterator <Map.Entry<String, Item>> itrm = things.entrySet().iterator();
                while(itrm.hasNext()) {
                    //if closed, removed the items from the room
                    Map.Entry<String, Item> entry = itrm.next();
                    Game.getLocation().removeItem(entry.getKey());
                }
		    }
        }
		else{
			Game.print("It's already closed");
		}
	}

    @Override
    public boolean getOpenable(){
        return openable;
    }
    @Override
    public String getOpenState(){
        String stri = "";
        if (openState){
            stri = "open";
        }
        else{
            stri = "closed";
        }
    return stri;
    }
}