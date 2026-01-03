package com.hmtmcse.ocb

import org.apache.commons.codec.digest.DigestUtils

class AuthenticationService {

    private static final String AUTHORIZED = "AUTHORIZED"

    def setMemberAuthorization(Member member) {
        def authorization = [isLoggedIn: true, member: member]
        AppUtil.getAppSession()[AUTHORIZED] = authorization
    }

    boolean doLogin(String email, String password){
        // MD5 usando Apache Commons
        password = DigestUtils.md5Hex(password)
        Member member = Member.findByEmailAndPassword(email, password)
        if (member){
            setMemberAuthorization(member)
            return true
        }
        return false
    }

    boolean isAuthenticated(){
        def authorization = AppUtil.getAppSession()[AUTHORIZED]
        return authorization?.isLoggedIn ?: false
    }

    Member getMember(){
        def authorization = AppUtil.getAppSession()[AUTHORIZED]
        return authorization?.member
    }

    String getMemberName(){
        def member = getMember()
        return member ? "${member.firstName} ${member.lastName}" : ""
    }

    boolean isAdministratorMember(){
        def member = getMember()
        return member?.memberType == GlobalConfig.USER_TYPE.ADMINISTRATOR
    }

}
