package day11Task;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@NoArgsConstructor
public class FoodOrder {

	private int foodId;
	private String foodName;
	private int foodItem;
	private double amount;
	
	
}
