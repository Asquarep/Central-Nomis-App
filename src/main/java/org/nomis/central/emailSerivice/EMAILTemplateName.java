package org.nomis.central.emailSerivice;

import lombok.Getter;

@Getter
public enum EMAILTemplateName {
    ACTIVATE_ACCOUNT("activate-account");
    private final String name;

    EMAILTemplateName(String name) {
        this.name = name;
    }
}
