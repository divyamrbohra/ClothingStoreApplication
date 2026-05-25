package com.example.clothingStore;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ClothingStoreApplication {

	public static void main(String[] args) {

        // Configuration of dot env file
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
        dotenv.entries().forEach(dotenvEntry -> System.setProperty(
                dotenvEntry.getKey(), dotenvEntry.getValue()
        ));
		SpringApplication.run(ClothingStoreApplication.class, args);
	}

}
