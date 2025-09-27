package Example;

import java.io.Serializable;

@SuppressWarnings("serial")
public class AdminBean implements Serializable
{
  private String fullname,email,username,pass;
  
  public AdminBean() {}

public String getFullname() {
	return fullname;
}

public void setFullname(String fullname) {
	this.fullname = fullname;
}

public String getEmail() {
	return email;
}

public void setEmail(String email) {
	this.email = email;
}

public String getUsername() {
	return username;
}

public void setUsername(String username) {
	this.username = username;
}

public String getPass() {
	return pass;
}

public void setPass(String pass) {
	this.pass = pass;
}
  
  
}
