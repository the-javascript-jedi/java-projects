package com.social.media.models;

import jakarta.persistence.*;

@Entity
public class SocialProfile {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    // Each profile belongs to one user, and each user can have at most one profile.
    @OneToOne
    // Store the link in social_profile.social_user, referencing social_user.id.
    @JoinColumn(name="social_user")
    private SocialUser user;
}
