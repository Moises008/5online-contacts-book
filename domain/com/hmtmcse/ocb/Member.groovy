package com.hmtmcse.ocb

class Member {

    String firstName
    String lastName
    String email
    String password
    String memberType = GlobalConfig.USER_TYPE.REGULAR_MEMBER
    String identityHash
    Long identityHashLastUpdate
    Boolean isActive = true

    Date dateCreated
    Date lastUpdated

    static hasMany = [contacts: Contact, contactGroups: ContactGroup]

    static constraints = {
        email email: true, nullable: false, unique: true, blank: false
        password blank: false
        lastName nullable: true
        identityHash nullable: true
        identityHashLastUpdate nullable: true
    }

    def beforeInsert() {
        if (password) {
            this.password = this.password.encodeAsMD5()
        }
    }

    def beforeUpdate() {
        if (isDirty('password')) {
            this.password = this.password.encodeAsMD5()
        }
    }

    static mapping = {
        version false
        contacts cascade: 'all-delete-orphan'
        contactGroups cascade: 'all-delete-orphan'
    }
}
