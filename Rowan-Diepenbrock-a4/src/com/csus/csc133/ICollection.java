package com.csus.csc133;

interface ICollection {
	public void add(Object newObject);
	public IIterator getIterator();
	public int getSize();
	boolean contains(Object object);
	void remove(Object object);
}
