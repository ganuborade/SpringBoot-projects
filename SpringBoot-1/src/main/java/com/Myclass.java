package com;

import java.util.Arrays;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class Myclass implements ApplicationRunner{

	@Override
	public void run(ApplicationArguments args) throws Exception {
		System.out.println("application");

	    // 1. Get raw arguments (same as main's String[] args)
	    System.out.println("Raw args: " + Arrays.toString(args.getSourceArgs()));

	    // 2. Get non-option arguments (values without "--", e.g., ["hello", "world"])
	    System.out.println("Non-option args: " + args.getNonOptionArgs());

	    // 3. Get option names (keys starting with "--", e.g., ["user", "port"])
	    System.out.println("Option names: " + args.getOptionNames());

	    // 4. Check and read a specific option value (e.g., --user=admin)
	    if (args.containsOption("user")) {
	        System.out.println("User option value: " + args.getOptionValues("user"));
	    }
	}

}
