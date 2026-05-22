/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.apache.commons.lang3.reflect;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Field;

import org.junit.jupiter.api.Test;

/**
 * Additional tests for {@link FieldUtils} to improve branch and complexity coverage.
 */
class FieldUtilsAdditionalTest {

    static class Parent {
        public String publicField = "public";
        protected String protectedField = "protected";
        private String privateField = "private";
        String packageField = "package";
    }

    static class Child extends Parent {
        public String childPublicField = "childPublic";
        private String childPrivateField = "childPrivate";
    }

    @Test
    void testGetFieldParentClass() {
        Field field = FieldUtils.getField(Child.class, "publicField");
        assertNotNull(field);
        assertEquals("publicField", field.getName());
    }

    @Test
    void testGetFieldForceAccess() {
        Field field = FieldUtils.getField(Child.class, "privateField", true);
        assertNotNull(field);
        assertEquals("privateField", field.getName());
    }

    @Test
    void testGetFieldNonExistent() {
        Field field = FieldUtils.getField(Child.class, "nonExistent");
        assertNull(field);
    }

    @Test
    void testGetDeclaredField() {
        Field field = FieldUtils.getDeclaredField(Parent.class, "publicField");
        assertNotNull(field);
    }

    @Test
    void testGetDeclaredFieldForceAccess() {
        Field field = FieldUtils.getDeclaredField(Parent.class, "privateField", true);
        assertNotNull(field);
    }

    @Test
    void testGetDeclaredFieldNonExistent() {
        Field field = FieldUtils.getDeclaredField(Parent.class, "nonExistent");
        assertNull(field);
    }

    @Test
    void testGetAllFields() {
        Field[] fields = FieldUtils.getAllFields(Child.class);
        assertNotNull(fields);
        assertTrue(fields.length > 0);
    }

    @Test
    void testGetAllFieldsList() {
        assertNotNull(FieldUtils.getAllFieldsList(Child.class));
        assertTrue(FieldUtils.getAllFieldsList(Child.class).size() > 0);
    }

    @Test
    void testGetFieldsWithAnnotation() {
        Field[] fields = FieldUtils.getFieldsWithAnnotation(Child.class, Deprecated.class);
        assertNotNull(fields);
    }

    @Test
    void testReadField() throws IllegalAccessException {
        Parent obj = new Parent();
        Object value = FieldUtils.readField(obj, "publicField");
        assertEquals("public", value);
    }

    @Test
    void testReadFieldForceAccess() throws IllegalAccessException {
        Parent obj = new Parent();
        Object value = FieldUtils.readField(obj, "privateField", true);
        assertEquals("private", value);
    }

    @Test
    void testWriteField() throws IllegalAccessException {
        Parent obj = new Parent();
        FieldUtils.writeField(obj, "publicField", "modified");
        assertEquals("modified", obj.publicField);
    }

    @Test
    void testWriteFieldForceAccess() throws IllegalAccessException {
        Parent obj = new Parent();
        FieldUtils.writeField(obj, "privateField", "modified", true);
        Object value = FieldUtils.readField(obj, "privateField", true);
        assertEquals("modified", value);
    }

    @Test
    void testReadDeclaredField() throws IllegalAccessException {
        Parent obj = new Parent();
        Object value = FieldUtils.readDeclaredField(obj, "publicField");
        assertEquals("public", value);
    }

    @Test
    void testWriteDeclaredField() throws IllegalAccessException {
        Parent obj = new Parent();
        FieldUtils.writeDeclaredField(obj, "publicField", "modified");
        assertEquals("modified", obj.publicField);
    }

    @Test
    void testNullClassThrows() {
        assertThrows(NullPointerException.class, () -> FieldUtils.getField(null, "field"));
    }

    @Test
    void testNullFieldNameThrows() {
        assertThrows(IllegalArgumentException.class, () -> FieldUtils.getField(Parent.class, null));
    }
}
