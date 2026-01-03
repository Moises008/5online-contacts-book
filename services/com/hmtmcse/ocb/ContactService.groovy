package com.hmtmcse.ocb

import grails.gorm.transactions.Transactional
import grails.web.servlet.mvc.GrailsParameterMap
import org.springframework.web.multipart.MultipartFile

@Transactional
class ContactService {

    AuthenticationService authenticationService
    ContactDetailsService contactDetailsService

    // Salva novo contato
    def save(GrailsParameterMap params, MultipartFile contactImage = null) {
        Contact contact = new Contact(params)
        contact.member = authenticationService.getMember()

        if (!contact.validate()) {
            return [isSuccess: false, model: contact]
        }

        contact.save(flush: true, failOnError: true)
        contactDetailsService.createOrUpdateDetails(contact, params)

        if (contactImage && !contactImage.isEmpty()) {
            uploadImage(contact, contactImage)
        }

        return [isSuccess: true, model: contact]
    }

    // Atualiza contato existente
    def update(Contact contact, GrailsParameterMap params, MultipartFile contactImage = null) {
        contact.properties = params

        if (!contact.validate()) {
            return [isSuccess: false, model: contact]
        }

        contact.save(flush: true, failOnError: true)
        contactDetailsService.createOrUpdateDetails(contact, params)

        if (contactImage && !contactImage.isEmpty()) {
            uploadImage(contact, contactImage)
        }

        return [isSuccess: true, model: contact]
    }

    // Busca contato por ID
    Contact get(Serializable id) {
        Contact.get(id)
    }

    // Lista contatos do usuário
    def list(GrailsParameterMap params) {
        params.max = params.max ?: GlobalConfig.itemsPerPage()
        List<Contact> contactList = Contact.createCriteria().list(params) {
            if (params?.colName && params?.colValue) {
                like(params.colName, "%" + params.colValue + "%")
            }
            if (!params.sort) {
                order("id", "desc")
            }
            eq("member", authenticationService.getMember())
        }
        [list: contactList, count: contactList.totalCount]
    }

    // Deleta contato
    boolean delete(Contact contact) {
        try {
            contact.delete(flush: true)
            return true
        } catch (Exception e) {
            println(e.message)
            return false
        }
    }

    // Upload de imagem
    private void uploadImage(Contact contact, MultipartFile contactImage) {
        String image = FileUtil.uploadContactImage(contact.id, contactImage)
        if (image) {
            contact.image = image
            contact.save(flush: true)
        }
    }
}
