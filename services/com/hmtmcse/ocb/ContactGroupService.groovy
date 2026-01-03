package com.hmtmcse.ocb

import grails.gorm.transactions.Transactional
import grails.web.servlet.mvc.GrailsParameterMap

@Transactional
class ContactGroupService {

    AuthenticationService authenticationService

    Map save(GrailsParameterMap params) {
        ContactGroup contactGroup = new ContactGroup()
        bindData(contactGroup, params)  // Mais seguro que properties = params
        contactGroup.member = authenticationService.getMember()

        def response = AppUtil.saveResponse(false, contactGroup)

        if (contactGroup.validate()) {
            contactGroup.save(flush: true, failOnError: true)
            response.isSuccess = true
        }
        return response
    }

    Map update(ContactGroup contactGroup, GrailsParameterMap params) {
        bindData(contactGroup, params)
        def response = AppUtil.saveResponse(false, contactGroup)

        if (contactGroup.validate()) {
            contactGroup.save(flush: true, failOnError: true)
            response.isSuccess = true
        }
        return response
    }

    ContactGroup get(Serializable id) {
        return ContactGroup.findById(id)
    }

    Map list(GrailsParameterMap params) {
        params.max = params.max ?: GlobalConfig.itemsPerPage()
        def contactGroupList = ContactGroup.createCriteria().list(params) {
            if (params?.colName && params?.colValue) {
                like(params.colName, "%${params.colValue}%")
            }
            if (!params.sort) {
                order("id", "desc")
            }
            eq("member", authenticationService.getMember())
        }
        return [list: contactGroupList, count: contactGroupList.totalCount]
    }

    List<ContactGroup> getGroupList() {
        return ContactGroup.createCriteria().list {
            eq("member", authenticationService.getMember())
        }
    }

    void cleanGroupContactById(Integer id) {
        ContactGroup contactGroup = ContactGroup.findById(id)
        if (!contactGroup) return

        // Remove relacionamento bidirecional
        contactGroup.contact.each { contact ->
            contact.removeFromContactGroup(contactGroup)
        }
        contactGroup.save(flush: true, failOnError: true)
    }

    boolean delete(ContactGroup contactGroup) {
        try {
            cleanGroupContactById(contactGroup.id)
            contactGroup.delete(flush: true, failOnError: true)
        } catch (Exception e) {
            log.error("Failed to delete ContactGroup: ${e.message}", e)
            return false
        }
        return true
    }
}
