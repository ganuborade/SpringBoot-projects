package day3Task;

import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class BankCustomer {

	@NonNull
	private String customerId,customerName;
	private String accountType,branchName;
	
}
