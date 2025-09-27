package Example;

import java.io.Serializable;

@SuppressWarnings("serial")
public class BankBean implements Serializable
{
  private int acc;
  private String name;
  private long phno;
  private String add;
  private double balance;
  
  public BankBean() {}

public int getAcc() {
	return acc;
}

public void setAcc(int acc) {
	this.acc = acc;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public long getPhno() {
	return phno;
}

public void setPhno(long phno) {
	this.phno = phno;
}

public String getAdd() {
	return add;
}

public void setAdd(String add) {
	this.add = add;
}

public double getBalance() {
	return balance;
}

public void setBalance(double balance) {
	this.balance = balance;
}
  
  
}
