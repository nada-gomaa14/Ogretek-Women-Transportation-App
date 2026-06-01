package com.example.ogretek;

public class User {
    String firstName;
    String lastName;
    private String email;
    private String password;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    User(String email, String password){
        this.email = email;
        this.password = password;

    }

    User(String firstName, String lastName, String email, String password){   //constructor that creates an object of User
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    public boolean emailValidation(String email){   //checking if email contains characters and numbers followed by '@' then characters '.' followed by 2-3 letters
        if(email.matches("[a-z0-9._!#$]+@[a-z]+\\.[a-z]{2,3}"))
            return true;
        else{
            return false;
        }
    }

    public boolean passwordValidation(String password){   //checking if password contains at least 1 uppercase and lowercase character, 1 digit, 1 special character and is at least 8 characters long
        int digit=0;
        int lower=0;
        int upper=0;
        if(password.length()<8)
            return false;
        else{
            for(int i =0; i<password.length()-1; i++){
                char c=password.charAt(i);
                if(Character.isWhitespace(c))
                    return false;
                else if(Character.isDigit(c))
                    digit++;
                else if(Character.isLowerCase(c))
                    lower++;
                else if(Character.isUpperCase(c))
                    upper++;
            }
        }
        if(digit==0 || lower==0 || upper==0){
            return false;
        }
        else return true;
    }

    public boolean nameValidation(String firstName, String lastName){
        if(firstName.matches("[A-Za-z]+") && lastName.matches("[A-Za-z]+")){
            return true;
        }
        else return false;
    }

    public boolean accountValidation(String email, String password){  //checking if both email and password are valid
        if(emailValidation(email)==true && passwordValidation(password)==true){
            return true;
        }
        else return false;
    }
}
