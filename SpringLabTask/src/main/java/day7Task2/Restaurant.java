package day7Task2;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Restaurant {

	private List<String> menuItems;
	private Set<String> availableCuisines;
	private Map<String,Double> itemPrices;
	private List<String> deliveryAreas;
	public Restaurant() {
		super();
	}
	public List<String> getMenuItems() {
		return menuItems;
	}
	public void setMenuItems(List<String> menuItems) {
		this.menuItems = menuItems;
	}
	public Set<String> getAvailableCuisines() {
		return availableCuisines;
	}
	public void setAvailableCuisines(Set<String> availableCuisines) {
		this.availableCuisines = availableCuisines;
	}
	public Map<String, Double> getItemPrices() {
		return itemPrices;
	}
	public void setItemPrices(Map<String, Double> itemPrices) {
		this.itemPrices = itemPrices;
	}
	public List<String> getDeliveryAreas() {
		return deliveryAreas;
	}
	public void setDeliveryAreas(List<String> deliveryAreas) {
		this.deliveryAreas = deliveryAreas;
	}
	@Override
	public String toString() {
		return "Restaurant [menuItems=" + menuItems + ", availableCuisines=" + availableCuisines + ", itemPrices="
				+ itemPrices + ", deliveryAreas=" + deliveryAreas + "]";
	}
	
	
}
