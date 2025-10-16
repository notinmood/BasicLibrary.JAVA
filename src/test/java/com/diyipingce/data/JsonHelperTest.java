/*
 * Copyright (c) General. 2022-2025. All rights reserved.
 * @file     : JsonHelperTest.java
 * @time     : 08:25:48
 * @date     : 2025/10/16
 * @mail     : 9727005@qq.com
 * @creator  : ShanDong Xiedali
 * @objective: 测试JsonHelper类的正确性和边界情况
 */

package com.diyipingce.data;

import com.alibaba.fastjson2.JSONException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JsonHelperTest {

    // 测试正常对象转JSON字符串
    @Test
    void testToJson_HappyPath() {
        Person person = new Person("张三", 30);
        String json = JsonHelper.toJson(person);
        assertEquals("{\"age\":30,\"name\":\"张三\"}", json);
    }

    // 测试空对象转JSON字符串
    @Test
    void testToJson_NullObject() {
        String json = JsonHelper.toJson(null);
        assertEquals("null", json);
    }

    // 测试正常JSON字符串转对象
    @Test
    void testFromJson_HappyPath() {
        String json = "{\"age\":30,\"name\":\"张三\"}";
        Person person = JsonHelper.fromJson(json, Person.class);
        assertNotNull(person);
        assertEquals("张三", person.getName());
        assertEquals(30, person.getAge());
    }

    // 测试空JSON字符串转对象
    @Test
    void testFromJson_NullString() {
        // noinspection all
        Person person = JsonHelper.fromJson(null, Person.class);
        // noinspection all
        assertNull(person);
    }

    // 测试无效JSON字符串转对象
    @Test
    void testFromJson_InvalidJsonString() {
        String json = "invalid json";
        assertThrows(JSONException.class, () -> JsonHelper.fromJson(json, Person.class));
    }

    // 测试空JSON对象转对象
    @Test
    void testFromJson_EmptyJsonObject() {
        String json = "{}";
        Person person = JsonHelper.fromJson(json, Person.class);
        assertNotNull(person);
        assertNull(person.getName());
        assertEquals(0, person.getAge()); // 假设Person类的age默认值为0
    }

    // 测试部分字段的JSON字符串转对象
    @Test
    void testFromJson_PartialFieldsJsonObject() {
        String json = "{\"name\":\"张三\"}";
        Person person = JsonHelper.fromJson(json, Person.class);
        assertNotNull(person);
        assertEquals("张三", person.getName());
        assertEquals(0, person.getAge()); // 假设Person类的age默认值为0
    }

    // 测试JSON字符串转null对象
    @Test
    void testFromJson_NullJsonObject() {
        String json = "null";
        Person person = JsonHelper.fromJson(json, Person.class);
        assertNull(person);
    }

    // 辅助类用于测试
    static class Person {
        private String name;
        private int age;

        public Person() {
        }

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }
    }
}
