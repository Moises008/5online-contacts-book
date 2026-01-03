package com.hmtmcse.ocb

class MemberInterceptor {

    AuthenticationService authenticationService

    MemberInterceptor() {
        matchAll() // Aplica a todos os controllers/ações. Ajuste se quiser filtrar.
    }

    boolean before() {
        if (authenticationService.isAdministratorMember()) {
            return true
        }
        flash.message = AppUtil.infoMessage("You are not Authorized for this Action.", false)
        redirect(controller: "dashboard", action: "index")
        return false
    }

    boolean after() { true }

    void afterView() {
        // Não precisa implementar se não for usar
    }
}
