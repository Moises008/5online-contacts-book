package com.hmtmcse.ocb

import grails.gorm.transactions.Transactional

class AuthenticationController {

    AuthenticationService authenticationService
    MemberService memberService

    /**
     * Exibe a página de login
     */
    def login() {
        if (authenticationService.isAuthenticated()) {
            redirect(controller: "dashboard", action: "index")
        }
        // caso não esteja autenticado, render a view padrão
    }

    /**
     * Realiza login
     */
    @Transactional(readOnly = true)
    def doLogin() {
        String email = params.email
        String password = params.password

        if (authenticationService.doLogin(email, password)) {
            redirect(controller: "dashboard", action: "index")
        } else {
            flash.message = AppUtil.infoMessage("Email Address or Password not valid.", false)
            redirect(action: "login") // não precisa repetir o controller se é o mesmo
        }
    }

    /**
     * Logout do usuário
     */
    def logout() {
        session.invalidate()
        redirect(action: "login")
    }

    /**
     * Página de registro
     */
    def registration() {
        [member: flash.redirectParams] // mantém dados do formulário
    }

    /**
     * Realiza registro de usuário
     */
    @Transactional
    def doRegistration() {
        def response = memberService.save(params)

        if (response.isSuccess) {
            authenticationService.setMemberAuthorization(response.model)
            redirect(controller: "dashboard", action: "index")
        } else {
            flash.redirectParams = response.model
            redirect(action: "registration") // mantemos no mesmo controller
        }
    }
}
