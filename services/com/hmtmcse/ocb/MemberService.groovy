package com.hmtmcse.ocb

import grails.gorm.transactions.Transactional
import grails.web.servlet.mvc.GrailsParameterMap

@Transactional
class MemberService {

    // Salva novo membro
    def save(GrailsParameterMap params) {
        Member member = new Member(params)
        if (!member.validate()) {
            return [isSuccess: false, model: member]
        }

        member.save(flush: true, failOnError: true)
        [isSuccess: true, model: member]
    }

    // Atualiza membro existente
    def update(Member member, GrailsParameterMap params) {
        member.properties = params
        if (!member.validate()) {
            return [isSuccess: false, model: member]
        }

        member.save(flush: true, failOnError: true)
        [isSuccess: true, model: member]
    }

    // Busca membro por ID
    Member getById(Serializable id) {
        Member.get(id)
    }

    // Lista membros com paginação e filtro
    def list(GrailsParameterMap params) {
        params.max = params.max ?: GlobalConfig.itemsPerPage()
        List<Member> memberList = Member.createCriteria().list(params) {
            if (params?.colName && params?.colValue) {
                like(params.colName, "%" + params.colValue + "%")
            }
            if (!params.sort) {
                order("id", "desc")
            }
        }
        [list: memberList, count: memberList.totalCount]
    }

    // Deleta membro
    boolean delete(Member member) {
        try {
            member.delete(flush: true)
            return true
        } catch (Exception e) {
            println(e.message)
            return false
        }
    }
}

