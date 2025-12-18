package com.kodnest.setterinjectionspringproject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class Department {

    private int id;
    private String name;
    private String location;

    public Department() {

    }
    public Department(int id,String name,String location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }

    public int getId() {
        return id;
    }
    @Autowired
    public void setId(@Value("${dept.id}")int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    @Autowired
    public void setName(@Value("${dept.name}") String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    @Autowired
    public void setLocation(@Value("${dept.location}") String location) {
        this.location = location;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Department that = (Department) o;
        return id == that.id && Objects.equals(name, that.name) && Objects.equals(location, that.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, location);
    }

    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                '}';
    }
}
