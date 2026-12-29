package com.brewly.userservice.model;

import jakarta.persistence.*;
import lombok.*;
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
