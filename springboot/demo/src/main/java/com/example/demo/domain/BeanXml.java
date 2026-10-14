package com.example.demo.domain;

public class BeanXml {
    private String name;
    private String age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "BeanXml{" +
                "name='" + name + "\'" + ",age='" + age + "\'" + "}";

    }
}
