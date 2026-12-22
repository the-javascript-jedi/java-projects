package com.social.media.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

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
}
