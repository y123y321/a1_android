package com.hn.library.view.floatmenu;

import android.view.View;

/**
 */

public class MenuItem {

	private String item;
	private int itemResId = View.NO_ID;


	public String getItem() {
		return item;
	}

	public void setItem(String item) {
		this.item = item;
	}

	public int getItemResId() {
		return itemResId;
	}

	public void setItemResId(int itemResId) {
		this.itemResId = itemResId;
	}
}
