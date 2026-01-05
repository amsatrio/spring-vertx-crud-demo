package io.github.amsatrio.spring_vertx_crud_demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import io.github.amsatrio.spring_vertx_crud_demo.middleware.ApiExceptionHandler;
import io.github.amsatrio.spring_vertx_crud_demo.modules.health.HealthHandler;
import io.github.amsatrio.spring_vertx_crud_demo.modules.hello_world.HelloWorldHandler;
import io.vertx.core.Future;
import io.vertx.core.VerticleBase;
import io.vertx.core.http.HttpServerOptions;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.handler.BodyHandler;

@Component
public class ServerVerticle extends VerticleBase {
    @Override
    public Future<?> start() {
        HttpServerOptions options = new HttpServerOptions()
                .setSsl(false)
                .setCompressionSupported(true)
                .setCompressionContentSizeThreshold(2048);

        return vertx.createHttpServer(options)
                .requestHandler(router())
                .listen(9081, "0.0.0.0")
                .onSuccess(server -> {
                    System.out.println("HTTP server started on " + server.actualPort());
                });
    }

    @Autowired
    private HelloWorldHandler helloWorldHandler;
    @Autowired
    private HealthHandler healthHandler;
    @Autowired
    private ApiExceptionHandler apiExceptionHandler;

    private Router router() {
        Router router = Router.router(vertx);

        // PAYLOAD HANDLER
        BodyHandler bodyHandler = BodyHandler.create()
                .setDeleteUploadedFilesOnEnd(true)
                .setUploadsDirectory("tmp/file-uploads")
                .setBodyLimit(100 * 1024 * 1024); // set 100MB limit

        router.route().handler(bodyHandler);

        helloWorldHandler.init(router);
        healthHandler.init(router);

        // ERROR
        router.errorHandler(400, apiExceptionHandler::badRequest);
        router.errorHandler(405, apiExceptionHandler::invalidMethod);
        router.errorHandler(413, apiExceptionHandler::tooLarge);
        router.errorHandler(404, apiExceptionHandler::notFound);
        router.errorHandler(500, apiExceptionHandler::internalServerError);

        return router;
    }
}