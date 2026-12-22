package com.social.media.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
public class SocialUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Reverse side of SocialProfile.user; that field owns the database link.
    @OneToOne(mappedBy = "user")
    private SocialProfile socialProfile;

    // One user can have many posts. The Post.socialUser field owns the link,
    // so mappedBy must match that Java field name exactly.
    @OneToMany(mappedBy = "socialUser")
    private List<Post> posts=new ArrayList<>();

    // A user can belong to many groups, and each group can contain many users.
    @ManyToMany
    // This side owns the relationship and defines the table that stores user/group pairs.
    @JoinTable(
            name = "user_group", // Linking table between social_user and social_group.
            joinColumns = @JoinColumn(name = "user_id"), // References this SocialUser's id.
            inverseJoinColumns = @JoinColumn(name = "group_id") // References the SocialGroup's id.
    )
    private Set<SocialGroup> groups = new HashSet<>();
}
