class UserInfo {
    String name;
    String password;
    String[] loginInfo = { name, password };
    String birthday;
    String status;
    Double bankfunds;

    public void setName(String name) {
        this.name = name;
    }

    public void setPass(String password) {
        this.password = password;
    }

    public void setBday(String birthday) {
        this.birthday = birthday;
    }

    public void setStatu(String status) {
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String[] getLoginInfo() {
        return loginInfo;
    }

    public String getBirthday() {
        return birthday;
    }

    public String getStatus() {
        return status;
    }

    public Double getBankfunds() {
        return bankfunds;
    }

    
}