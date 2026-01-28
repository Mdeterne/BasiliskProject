package com.mateo.projectBasilisk.model;

import java.util.ArrayList;
import java.util.HashMap;

public class Player {
	
	private String name;
	private Color color;
	private int gold;
	private int value;
	private int totalStocks;
	private HashMap stocks;
	private int totalPropertys;
	private ArrayList<Property> propertys;
	private Position position;
	
	public Player(String name, Color color, int gold, HashMap stocks) {
		this.color = color;
		this.name = name;
		this.gold = gold;
		this.stocks = stocks;
		this.propertys = new ArrayList<Property>();
	}
	
	public void calculValue() {
		int result = 0;
		
		result = gold + totalStocks + totalPropertys;
		
		this.value = result;
	}
	
	public void calculPropertys() {
		int result = 0;
		for (int i = 0; i>propertys.size(); i++) {
			result = result + propertys.get(i).value();
		}
		totalPropertys = result;
	}
	
	public void calculStoks() {
		//TODO
	}

	public String name() {
		return name;
	}

	public Color color() {
		return color;
	}

	public int gold() {
		return gold;
	}

	public void addGold(int gold) {
		this.gold = gold;
	}

	public int value() {
		return value;
	}

	public Position Position() {
		return position;
	}

	public void setPosition(Position position) {
		this.position = position;
	}
	
	public ArrayList<Property> propertys(){
		return propertys;
	}
	
	public HashMap stocks() {
		return stocks;
	}
		
	
}
