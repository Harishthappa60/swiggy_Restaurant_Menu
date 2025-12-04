package swiggy_restaurant_menu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SwiggyRestaurantMenuApplication {

	public static void main(String[] args) {
		SpringApplication.run(SwiggyRestaurantMenuApplication.class, args);
	}

}
