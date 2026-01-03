package com.hmtmcse.ocb

class MemberController {

    MemberService memberService

    def index() {
        def response = memberService.list(params)
        [memberList: response.list, total: response.count]
    }

    def details(Long id) {
        def response = memberService.getById(id)
        if (!response) {
            redirect(controller: "member", action: "index")
        } else {
            [member: response]
        }
    }

    def create() {
        [member: flash.redirectParams]
    }

    def save() {
        def response = memberService.save(params)
        if (!response.isSuccess) {
            flash.redirectParams = response.model
            flash.message = AppUtil.infoMessage(g.message(code: "unable.to.save"), false)
            redirect(action: "create")
        } else {
            flash.message = AppUtil.infoMessage(g.message(code: "saved"))
            redirect(action: "index")
        }
    }

    def edit(Long id) {
        if (flash.redirectParams) {
            [member: flash.redirectParams]
        } else {
            def response = memberService.getById(id)
            if (!response) {
                flash.message = AppUtil.infoMessage(g.message(code: "invalid.entity"), false)
                redirect(action: "index")
            } else {
                [member: response]
            }
        }
    }

    def update() {
        def response = memberService.getById(params.id as Long)
        if (!response) {
            flash.message = AppUtil.infoMessage(g.message(code: "invalid.entity"), false)
            redirect(action: "index")
        } else {
            response = memberService.update(response, params)
            if (!response.isSuccess) {
                flash.redirectParams = response.model
                flash.message = AppUtil.infoMessage(g.message(code: "unable.to.update"), false)
                redirect(action: "edit")
            } else {
                flash.message = AppUtil.infoMessage(g.message(code: "updated"))
                redirect(action: "index")
            }
        }
    }

    def delete(Long id) {
        def response = memberService.getById(id)
        if (!response) {
            flash.message = AppUtil.infoMessage(g.message(code: "invalid.entity"), false)
        } else {
            response = memberService.delete(response)
            if (!response) {
                flash.message = AppUtil.infoMessage(g.message(code: "unable.to.delete"), false)
            } else {
                flash.message = AppUtil.infoMessage(g.message(code: "deleted"))
            }
        }
        redirect(action: "index")
    }
}

