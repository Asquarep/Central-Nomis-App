package org.nomis.central.service.email;

import lombok.Getter;

@Getter
public enum EMAILTemplateName {
    ACTIVATE_ACCOUNT("activate-account"),
    FORGOT_PASSWORD("forgot-password"),
    ENABLE_MFA("enable-MFA");

    private final String name;

    EMAILTemplateName(String name) {
        this.name = name;
    }
}
