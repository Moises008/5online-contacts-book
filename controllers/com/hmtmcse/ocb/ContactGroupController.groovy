package com.hmtmcse.ocb

class ContactGroupController {

    ContactGroupService contactGroupService

    def index() {
        def response = contactGroupService.list(params)
        [contactGroups: response.list, total: response.count]
    }

    def details() {
        Long id = params.id ? params.id.toLong() : null
        if (!id) {
            flash.message = "ID inválido"
            redirect(action: "index")
            return
        }

        def contactGroup = contactGroupService.get(id)
        if (!contactGroup) {
            flash.message = "Grupo de contato não encontrado"
            redirect(action: "index")
        } else {
            [contactGroup: contactGroup]
        }
    }

    def create() {
        [contactGroup: flash.redirectParams ?: [:]]
    }

    def save() {
        def response = contactGroupService.save(params)
        if (response.isSuccess) {
            flash.message = message(code: "saved")
            redirect(action: "index")
        } else {
            flash.redirectParams = response.model
            flash.message = message(code: "unable.to.save")
            redirect(action: "create")
        }
    }

    def edit() {
        Long id = params.id ? params.id.toLong() : null
        if (flash.redirectParams) {
            [contactGroup: flash.redirectParams]
        } else if (!id) {
            flash.message = "ID inválido"
            redirect(action: "index")
        } else {
            def contactGroup = contactGroupService.get(id)
            if (!contactGroup) {
                flash.message = message(code: "invalid.entity")
                redirect(action: "index")
            } else {
                [contactGroup: contactGroup]
            }
        }
    }

    def update() {
        Long id = params.id ? params.id.toLong() : null
        if (!id) {
            flash.message = message(code: "invalid.entity")
            redirect(action: "index")
            return
        }

        def contactGroup = contactGroupService.get(id)
        if (!contactGroup) {
            flash.message = message(code: "invalid.entity")
            redirect(action: "index")
            return
        }

        def response = contactGroupService.update(contactGroup, params)
        if (!response.isSuccess) {
            flash.redirectParams = response.model
            flash.message = message(code: "unable.to.update")
            redirect(action: "edit", params: [id: id.toString()])
        } else {
            flash.message = message(code: "updated")
            redirect(action: "index")
        }
    }

    def delete() {
        Long id = params.id ? params.id.toLong() : null
        if (!id) {
            flash.message = message(code: "invalid.entity")
            redirect(action: "index")
            return
        }

        def contactGroup = contactGroupService.get(id)
        if (!contactGroup) {
            flash.message = message(code: "invalid.entity")
        } else {
            def deleted = contactGroupService.delete(contactGroup)
            flash.message = deleted ? message(code: "deleted") : message(code: "unable.to.delete")
        }
        redirect(action: "index")
    }
}
