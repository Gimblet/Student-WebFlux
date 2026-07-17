package com.diego.student.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;

@Tag(name = "Student API")
@Configuration(proxyBeanMethods = false)
public class StudentRouter {

    @Bean
    public RouterFunction<ServerResponse> StudentRoutes(StudentHandler studentHandler) {
        return RouterFunctions
                .route(GET("/students").and(accept(MediaType.APPLICATION_JSON)), studentHandler::getStudents)
                .andRoute(POST("/students/new").and(accept(MediaType.APPLICATION_JSON)), studentHandler::newStudent);
    }
}

