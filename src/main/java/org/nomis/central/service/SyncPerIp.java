package org.nomis.central.service;

public interface SyncPerIp {

    Long getIpCode();
    String getIpName();
    int getFacilityCount();
    int getExpectedCount();
    String getQuarter();
}
