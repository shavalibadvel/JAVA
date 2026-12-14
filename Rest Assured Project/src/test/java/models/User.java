package models;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.sql.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class User {
    private Integer id;
    private String email;
    private String first_name;
    private String last_name;
    private String avatar;


    public User() {}

    public User(String first_name, String last_name, String email) {
        this.first_name = first_name;
        this.last_name = last_name;
        this.email = email;
    }
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getFirst_name() {
        return first_name;
    }
    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }
    public String getLast_name() {
        return last_name;
    }
    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }
    public String getAvatar() {
        return avatar;
    }
    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final User user=new User();
        public Builder id(Integer id) {
            user.id=id;
            return this;
        };
        public Builder first_name(String first_name) {
            user.first_name = first_name;
            return this;
        }
        public Builder last_name(String last_name) {
            user.last_name = last_name;
            return this;
        }
        public Builder email(String email) {
            user.email = email;
            return this;
        }
        public Builder avatar(String avatar) {
            user.avatar = avatar;
            return this;
        }

        public User build() {
            return user;
        }
    }

}
