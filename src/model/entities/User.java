package model.entities;

public class User {
    private Integer code;

    public User() {
    }

    public User(Integer code) {
        this.code = code;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        User user = (User) o;
        return getCode().equals(user.getCode());
    }

    @Override
    public int hashCode() {
        return getCode().hashCode();
    }
}
