package com.brewly.userservice.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "USER_PROFILES")
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@SequenceGenerator(name = "USER_PROFILE_ID_SEQ", sequenceName = "USER_PROFILE_ID_SEQ", allocationSize = 1)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserProfile extends BaseAudit {
    @Id
    @GeneratedValue(generator = "USER_PROFILE_ID_SEQ")
    @Column(name = "USER_PROFILE_ID")
    Long userProfileId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "USER_ID",
            referencedColumnName = "USER_ID",
            nullable = false,
            unique = true
    )
    Users user;

    @Column(name = "FIRST_NAME")
    String firstName;

    @Column(name = "LAST_NAME")
    String lastName;

    @Column(name = "PHONE_NUMBER")
    String phoneNumber;

    @Column(name = "ADDRESS")
    String address;

    @Column(name = "CITY")
    String city;

    @Column(name = "STATE")
    String state;

    @Column(name = "COUNTRY")
    String country;

    @Column(name = "POSTAL_CODE")
    String postalCode;

    @Column(name = "PREFERRED_NAME")
    String preferredName;
}
