package org.nomis.central.domain.dto;

public interface SyncPerFacility {
    Long getFacilityId();
    String getFacilityName();
    int getFacilityCount();
    String getQuarter();
}
