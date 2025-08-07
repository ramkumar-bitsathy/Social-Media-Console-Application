package org.example.model;

import java.io.Serializable;

public class Profile implements Serializable {

    private int profileId;
    private String profileName;
    private String bio;
    private String location;
    private String website;
    private String phone;
    private String email;

    // no-arg constructor
    public Profile(){

    }

    public Profile(int profileId,String profileName, String bio, String location, String website, String phone, String email) {
        this.profileId = profileId;
        this.profileName = profileName;
        this.bio = bio;
        this.location = location;
        this.website = website;
        this.phone = phone;
        this.email = email;
    }

    public int getProfileId() {
        return profileId;
    }

    public void setProfileId(int profileId) {
        this.profileId = profileId;
    }

    public String getProfileName() {
        return profileName;
    }

    public void setProfileName(String profileName) {
        this.profileName = profileName;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Profile{" +
                "phone='" + phone + '\'' +
                ", profileId=" + profileId +
                ", profileName='" + profileName + '\'' +
                ", bio='" + bio + '\'' +
                ", location='" + location + '\'' +
                ", website='" + website + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
