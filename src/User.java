public class User implements ClonableObject<User> {
    private long userId;
    private String username;
    private String email;
    private int age;
    private UserType userType;

    public User(long userId,String username,String email,int age,UserType userType){
        this.userId=userId;
        this.username=username;
        this.email=email;
        this.age=age;
        this.userType=userType;

    }

    private User(User u)
    {
        this.userId=u.userId;
        this.username=u.username;
        this.email=u.email;
        this.age=u.age;
        this.userType=u.userType;

    }


    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public UserType getUserType() {
        return userType;
    }

    public void setUserType(UserType userType) {
        this.userType = userType;
    }

    @Override
    public User cloneObject() {
        return new User(this);
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", userType=" + userType +
                '}';
    }
}
