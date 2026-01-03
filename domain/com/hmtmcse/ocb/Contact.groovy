package com.hmtmcse.ocb

class Contact {

    String name
    String image
    Member member

    Date dateCreated
    Date lastUpdated

    static hasMany = [
            contactDetails: ContactDetails,
            contactGroups : ContactGroup  // no Grails 5 é recomendável usar plural aqui
    ]

    static constraints = {
        image nullable: true, blank: true
    }

    static mapping = {
        version false
        contactDetails cascade: 'all-delete-orphan'
        contactGroups cascade: 'all-delete-orphan' // adicionando cascade também
    }
}

