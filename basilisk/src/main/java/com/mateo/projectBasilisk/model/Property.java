package com.mateo.projectBasilisk.model;

public class Property {

	private int value;
	private int baseValue;
	private int price;
	private int maxCapital;
	private PropertyType type;
	
	public Property(int value, PropertyType type) {
		this.baseValue = value;
		this.type = type;
	}
	
	public int value() {
		return value;
	}
	
	public int maxCapital() {
		return maxCapital;
	}
	
	public PropertyType type() {
		return type;
	}
}
