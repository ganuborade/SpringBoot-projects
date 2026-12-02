package day14Task2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class NotificationManager {

	@Autowired
	@Qualifier("sms")
	NotificationService notificationService;
	public void display()
	{
		notificationService.sendNotification();
	}
	
}
