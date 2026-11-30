package com.autorization.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.security.annotation.Secured;
import io.micronaut.security.rules.SecuredAnnotationRule;

@Controller("/api/auth")
public class LoginController {

    @Get("/admin")
    @Secured(SecuredAnnotationRule.IS_ANONYMOUS)
    public HttpResponse<String>  testAdmin() {
        return HttpResponse.ok("OK, ADMIN");
    }

    @Get("/user")
    @Secured(SecuredAnnotationRule.IS_ANONYMOUS)
    public HttpResponse<String>  testUser() {
        return HttpResponse.ok("OK, USER");
    }
}
