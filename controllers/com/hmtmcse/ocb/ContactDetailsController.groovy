package com.hmtmcse.ocb

import grails.converters.JSON

class ContactDetailsController {

    ContactDetailsService contactDetailsService
    ContactService contactService

    // Formulário de criação de detalhes do contato
    def create() {
        Long contactId = params.long('id')
        if (!contactId) {
            flash.message = "ID do contato é obrigatório"
            redirect(controller: "contact", action: "index")
            return
        }

        Contact contact = contactService.get(contactId)
        if (!contact) {
            flash.message = "Contato não encontrado"
            redirect(controller: "contact", action: "index")
            return
        }

        [contactDetails: contactDetailsService.getContactDetailsListByContact(contact)]
    }

    // Deleta detalhes de um contato
    def delete() {
        Long id = params.long('id')
        if (!id) {
            render([success: false, message: "ID inválido"] as JSON)
            return
        }

        boolean deleted = contactDetailsService.deleteContactDetails(id)
        if (deleted) {
            render([success: true, message: "Detalhe deletado com sucesso"] as JSON)
        } else {
            render([success: false, message: "Não foi possível deletar"] as JSON)
        }
    }
}
