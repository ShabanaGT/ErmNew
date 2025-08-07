package com.example.EntityRelationalMapping.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
public class Resume {
    public Resume(int resId, String content, User user) {
        this.resId = resId;
        this.content = content;
        this.user = user;
    }

    public int getResId() {
        return resId;
    }

    public void setResId(int resId) {
        this.resId = resId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int resId;

    public Resume() {
    }

    private String content;

//    @OneToOne
//    @JsonBackReference
//    @JsonIgnore
//    //@JsonIgnoreProperties("user")
//    @JoinColumn(name = "user_id")
//    private User user;
@OneToOne
@JoinColumn(name = "user_id")
@JsonBackReference
private User user;


}
