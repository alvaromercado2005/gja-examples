package cz.vutbr.fit.gja.l06.model;

import java.io.Serializable;

/** Hibernate 7 record-based @IdClass for the L06-E01 comparison. */
public record RegistrationId(Long studentId, Long workshopId) implements Serializable { }
