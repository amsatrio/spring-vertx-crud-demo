package io.github.amsatrio.spring_vertx_crud_demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.vertx.core.Vertx;
import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class SpringVertxCrudDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringVertxCrudDemoApplication.class, args);
	}

	@Autowired
	private ServerVerticle serverVerticle;

	@PostConstruct
    public void deployVerticle() {
        Vertx vertx = Vertx.vertx();
        vertx.deployVerticle(serverVerticle);
    }
}
