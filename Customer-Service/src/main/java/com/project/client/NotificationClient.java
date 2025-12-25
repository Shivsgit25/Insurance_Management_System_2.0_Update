package com.project.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.project.model.Customer;
import com.project.model.InappNotificationDTO;


@FeignClient
(name = "NOTIFICATION-SERVICE",path ="/notify")
public interface NotificationClient {
	
	@PostMapping("/add")
    public void addNotification(@RequestBody InappNotificationDTO notification);
	
	@PostMapping("/customerRegistered")
	public void customerRegisteredMail(@RequestBody Customer customer);
}
