package io.github.amsatrio.spring_vertx_crud_demo.modules.health;

import org.springframework.stereotype.Component;

import io.github.amsatrio.spring_vertx_crud_demo.dto.Response;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;

@Component
public class HealthHandler {
    public void init(Router router) {
        String baseApiUrl = "/v1/health";
        router.get(baseApiUrl + "/status").handler(this::status);
    }

    public void status(RoutingContext routingContext) {
        Response<String> response = Response.success(200, routingContext.normalizedPath(), "up");

        routingContext.response()
                .putHeader("Content-Type", "application/json")
                .setStatusCode(response.getStatus()).end(response.toBuffer());
    }
}
