package com.hmtmcse.ocb

import grails.gorm.transactions.Transactional
import grails.databinding.BindUsing

@Transactional
class ContactDetailsService {

    private Map getContactDetailsParamsParse(Contact contact, Map params, Integer id = null) {
        def map = [
                id     : null,
                mobile : null,
                phone  : null,
                email  : null,
                website: null,
                address: null,
                type   : null,
                contact: contact
        ]

        if (id == null && params.detailsId) {
            map.id = params.detailsId
        } else if (id != null && params["detailsId"]?.size() > id) {
            map.id = params["detailsId"][id]
        }

        ['mobile','phone','email','website','address','type'].each { field ->
            if (id == null && params[field]) {
                map[field] = params[field]
            } else if (id != null && params[field]?.size() > id) {
                map[field] = params[field][id]
            }
        }

        return map
    }

    private ContactDetails saveOrUpdate(Map map){
        ContactDetails contactDetails
        if (map.id) {
            contactDetails = getById(map.id) ?: new ContactDetails()
        } else {
            contactDetails = new ContactDetails()
        }
        bindData(contactDetails, map)
        contactDetails.save(flush: true, failOnError: true)
        return contactDetails
    }

    void createOrUpdateDetails(Contact contact, Map params) {
        if (params.type instanceof String) {
            saveOrUpdate(getContactDetailsParamsParse(contact, params))
        } else if (params.type instanceof List) {
            params.type.eachWithIndex { t, idx ->
                saveOrUpdate(getContactDetailsParamsParse(contact, params, idx))
            }
        }
    }

    ContactDetails getById(Serializable id){
        return ContactDetails.findById(id)
    }

    Map deleteContactDetails(Serializable id) {
        ContactDetails contactDetails = getById(id)
        if (contactDetails) {
            contactDetails.delete(flush: true)
            return AppUtil.infoMessage("Deleted")
        }
        return AppUtil.infoMessage("Unable to Delete", false)
    }

    List<ContactDetails> getContactDetailsListByContact(Contact contact) {
        if (!contact) return []
        return ContactDetails.createCriteria().list {
            eq("contact", contact)
        }
    }
}
