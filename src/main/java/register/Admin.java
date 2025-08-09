package register;

import java.io.Serializable;

public class Admin implements Serializable {
	private String uname;
	private String pass;
	private String fname;
	private String lname;
	private String email;
	private long phno;
	
	public Admin() {}

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getPass() {
		return pass;
	}

	public void setPass(String pass) {
		this.pass = pass;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public long getPhno() {
		return phno;
	}

	public void setPhno(long phno) {
		this.phno = phno;
	}

	@Override
	public String toString() {
		return "Admin [uname=" + uname + ", pass=" + pass + ", fname=" + fname + ", lname=" + lname + ", email=" + email
				+ ", phno=" + phno + "]";
	}
	
	
}
