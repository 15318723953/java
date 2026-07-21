public class zhuce {
    private String username;
    private String password;
    private String confirmPassword;
    private String email;
    private String sex;
    private String age;

    public zhuce() {
    }

    public zhuce(String username, String password, String confirmPassword, String email, int sex, int age) {
        this.username = username;
        if (password.equals(confirmPassword)) {
            System.out.println("两次密码输入一致");
            this.password = password;
            this.confirmPassword = confirmPassword;
        } else {
            System.out.println("两次密码输入不一致");
        }
        if (sex == 1) {
            this.sex = "男";
        } else if (sex == 2) {
            this.sex = "女";
        } else {
            System.out.println("性别输入错误");
        }
        this.email = email;
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("年龄输入错误");
        }
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getSex() {
        return sex;
    }
    public void setSex(int sex) {
        if (sex == 1) {
            this.sex = "男";
        } else if (sex == 2) {
            this.sex = "女";
        } else {
            System.out.println("性别输入错误");
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("年龄输入错误");
        }
    }
}
