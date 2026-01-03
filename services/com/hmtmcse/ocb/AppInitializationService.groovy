package com.hmtmcse.ocb

import grails.gorm.transactions.Transactional

@Transactional
class AppInitializationService {

    void initialize() {
        initMember()
    }

    private void initMember() {
        if (Member.count() == 0) {
            Member member = new Member(
                    firstName: "System",
                    lastName: "Administrator",
                    email: "ocb@domain.com",
                    password: "123456",
                    memberType: GlobalConfig.USER_TYPE.ADMINISTRATOR
            )
            member.save(flush: true, failOnError: true)
        }
    }
}

