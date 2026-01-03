package com.hmtmcse.ocb

class SecurityInterceptor {

    AuthenticationService authenticationService

    SecurityInterceptor() {
        // Aplica a todos, exceto o controller de authentication
        matchAll().excludes(controller: "authentication")
    }

    boolean before() {
        if (!authenticationService.isAuthenticated()) {
            redirect(controller: "authentication", action: "login")
            return false
        }
        return true
    }

    boolean after() {
        true
    }

    void afterView() {
        // Não é necessário implementar se não for usar
    }
}
