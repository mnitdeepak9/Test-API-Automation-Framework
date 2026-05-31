package com.api.model.request;

public class SignUpRequest {

        private String username;
         private String password;
        private String email;
        private String firstName;
        private String lastName;
        private String mobileNumber;

    public SignUpRequest(String mobileNumber, String lastName, String firstName, String email, String password, String username) {
        this.mobileNumber = mobileNumber;
        this.lastName = lastName;
        this.firstName = firstName;
        this.email = email;
        this.password = password;
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "SignUpRequest{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                '}';
    }

    public static class Builder{
        private String username;
        private String password;
        private String email;
        private String firstName;
        private String lastName;
        private String mobileNumber;

        public Builder userName(String username){
            this.username=username;
            return this;
        }

        public Builder password(String password){
            this.password=password;
            return  this;
        }

        public Builder email(String email){
            this.email=email;
            return  this;
        }

        public Builder firstname(String firstName){
            this.firstName=firstName;
            return  this;
        }

        public Builder lastname(String lastName){
            this.lastName=lastName;
            return  this;
        }

        public Builder mobileNumber(String mobileNumber){
            this.mobileNumber=mobileNumber;
            return  this;
        }

        public SignUpRequest build(){
            SignUpRequest signUpRequest = new SignUpRequest(mobileNumber,lastName,firstName,email,password,username);
            return signUpRequest;
        }

    }
}
