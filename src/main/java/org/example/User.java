package org.example;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private String email;
    private List<Child> children = new ArrayList<>();

    public User(String name, String email, List<Child> children) {
        this.name = name;
        this.email = email;
        this.children = children;
    }

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void addChild(Child child){
        this.children.add(child);
    }

    public boolean isResponsibleFor(Child child){
        return this.children.contains(child);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Child> getChildren() {
        return children;
    }

    public void setChildren(List<Child> children) {
        this.children = children;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\n' +
                ", email='" + email + '\n' +
                ", children=" + children +
                '}';
    }
}
