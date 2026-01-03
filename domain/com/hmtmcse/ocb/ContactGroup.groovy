package com.hmtmcse.ocb

class ContactGroup {

    String name
    Member member

    Date dateCreated
    Date lastUpdated

    static hasMany = [contacts: Contact]   // um grupo pode ter vários contatos
    static belongsTo = Member               // cada grupo pertence a um membro

    static constraints = {
        name blank: false, nullable: false
        member nullable: true
    }

    static mapping = {
        version false
        contacts cascade: 'all-delete-orphan'  // deletar contatos do grupo quando grupo for deletado
    }
}
