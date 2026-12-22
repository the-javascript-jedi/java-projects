package com.social.media.models;

import jakarta.persistence.*;

@Entity
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many posts can belong to the same user; each post refers to one user.
    @ManyToOne
    // Store the relationship as post.user_id, referencing social_user.id.
    @JoinColumn(name="user_id")
    private SocialUser socialUser;
}
