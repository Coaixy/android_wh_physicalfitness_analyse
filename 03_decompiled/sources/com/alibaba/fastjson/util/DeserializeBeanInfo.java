package com.alibaba.fastjson.util;

import com.acse.ottn.p3;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONPOJOBuilder;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class DeserializeBeanInfo {
    private Method buildMethod;
    private final Class<?> builderClass;
    private final Class<?> clazz;
    private Constructor<?> creatorConstructor;
    private Constructor<?> defaultConstructor;
    private Method factoryMethod;
    private final List<FieldInfo> fieldList;
    private int parserFeatures;
    private final List<FieldInfo> sortedFieldList;

    public DeserializeBeanInfo(Class<?> cls) {
        this(cls, getBuilderClass(cls));
    }

    public static DeserializeBeanInfo computeSetters(Class<?> cls, Type type) {
        JSONField jSONField;
        JSONField jSONField2;
        int i;
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        Method method;
        int i6;
        int i7;
        String decapitalize;
        int i8;
        int i9;
        JSONField jSONField3;
        Method method2;
        Method method3;
        int i10;
        int i11;
        int i12;
        int i13;
        DeserializeBeanInfo deserializeBeanInfo = new DeserializeBeanInfo(cls);
        Class<?> builderClass = deserializeBeanInfo.getBuilderClass();
        Constructor<?> defaultConstructor = getDefaultConstructor(builderClass == null ? cls : builderClass);
        if (defaultConstructor != null) {
            TypeUtils.setAccessible(defaultConstructor);
            deserializeBeanInfo.setDefaultConstructor(defaultConstructor);
        } else if (defaultConstructor == null && !cls.isInterface() && !Modifier.isAbstract(cls.getModifiers())) {
            Constructor<?> creatorConstructor = getCreatorConstructor(cls);
            if (creatorConstructor != null) {
                TypeUtils.setAccessible(creatorConstructor);
                deserializeBeanInfo.setCreatorConstructor(creatorConstructor);
                for (int i14 = 0; i14 < creatorConstructor.getParameterTypes().length; i14++) {
                    Annotation[] annotationArr = creatorConstructor.getParameterAnnotations()[i14];
                    int length = annotationArr.length;
                    int i15 = 0;
                    while (true) {
                        if (i15 >= length) {
                            jSONField2 = null;
                            break;
                        }
                        Annotation annotation = annotationArr[i15];
                        if (annotation instanceof JSONField) {
                            jSONField2 = (JSONField) annotation;
                            break;
                        }
                        i15++;
                    }
                    if (jSONField2 == null) {
                        throw new JSONException("illegal json creator");
                    }
                    deserializeBeanInfo.add(new FieldInfo(jSONField2.name(), cls, creatorConstructor.getParameterTypes()[i14], creatorConstructor.getGenericParameterTypes()[i14], TypeUtils.getField(cls, jSONField2.name()), jSONField2.ordinal(), SerializerFeature.of(jSONField2.serialzeFeatures())));
                }
                return deserializeBeanInfo;
            }
            Method factoryMethod = getFactoryMethod(cls);
            if (factoryMethod == null) {
                throw new JSONException("default constructor not found. " + cls);
            }
            TypeUtils.setAccessible(factoryMethod);
            deserializeBeanInfo.setFactoryMethod(factoryMethod);
            for (int i16 = 0; i16 < factoryMethod.getParameterTypes().length; i16++) {
                Annotation[] annotationArr2 = factoryMethod.getParameterAnnotations()[i16];
                int length2 = annotationArr2.length;
                int i17 = 0;
                while (true) {
                    if (i17 >= length2) {
                        jSONField = null;
                        break;
                    }
                    Annotation annotation2 = annotationArr2[i17];
                    if (annotation2 instanceof JSONField) {
                        jSONField = (JSONField) annotation2;
                        break;
                    }
                    i17++;
                }
                if (jSONField == null) {
                    throw new JSONException("illegal json creator");
                }
                deserializeBeanInfo.add(new FieldInfo(jSONField.name(), cls, factoryMethod.getParameterTypes()[i16], factoryMethod.getGenericParameterTypes()[i16], TypeUtils.getField(cls, jSONField.name()), jSONField.ordinal(), SerializerFeature.of(jSONField.serialzeFeatures())));
            }
            return deserializeBeanInfo;
        }
        if (builderClass != null) {
            JSONPOJOBuilder jSONPOJOBuilder = (JSONPOJOBuilder) builderClass.getAnnotation(JSONPOJOBuilder.class);
            String withPrefix = jSONPOJOBuilder != null ? jSONPOJOBuilder.withPrefix() : null;
            if (withPrefix == null || withPrefix.length() == 0) {
                withPrefix = JsonPOJOBuilder.DEFAULT_WITH_PREFIX;
            }
            String str2 = withPrefix;
            Method[] methods = builderClass.getMethods();
            int length3 = methods.length;
            int i18 = 0;
            while (i18 < length3) {
                Method method4 = methods[i18];
                if (!Modifier.isStatic(method4.getModifiers()) && method4.getReturnType().equals(builderClass)) {
                    JSONField jSONField4 = (JSONField) method4.getAnnotation(JSONField.class);
                    if (jSONField4 == null) {
                        jSONField4 = TypeUtils.getSupperMethodAnnotation(cls, method4);
                    }
                    if (jSONField4 == null) {
                        method3 = method4;
                        i10 = i18;
                        i11 = length3;
                        i12 = 0;
                        i13 = 0;
                    } else if (jSONField4.deserialize()) {
                        int ordinal = jSONField4.ordinal();
                        int of = SerializerFeature.of(jSONField4.serialzeFeatures());
                        if (jSONField4.name().length() != 0) {
                            i10 = i18;
                            i11 = length3;
                            deserializeBeanInfo.add(new FieldInfo(jSONField4.name(), method4, (Field) null, cls, type, ordinal, of));
                            TypeUtils.setAccessible(method4);
                            i18 = i10 + 1;
                            length3 = i11;
                        } else {
                            method3 = method4;
                            i10 = i18;
                            i11 = length3;
                            i12 = ordinal;
                            i13 = of;
                        }
                    }
                    String name = method3.getName();
                    if (name.startsWith(str2) && name.length() > str2.length()) {
                        char charAt = name.charAt(str2.length());
                        if (Character.isUpperCase(charAt)) {
                            StringBuilder sb = new StringBuilder(name.substring(str2.length()));
                            sb.setCharAt(0, Character.toLowerCase(charAt));
                            deserializeBeanInfo.add(new FieldInfo(sb.toString(), method3, (Field) null, cls, type, i12, i13));
                            TypeUtils.setAccessible(method3);
                        }
                    }
                    i18 = i10 + 1;
                    length3 = i11;
                }
                i10 = i18;
                i11 = length3;
                i18 = i10 + 1;
                length3 = i11;
            }
            JSONPOJOBuilder jSONPOJOBuilder2 = (JSONPOJOBuilder) builderClass.getAnnotation(JSONPOJOBuilder.class);
            String buildMethod = jSONPOJOBuilder2 != null ? jSONPOJOBuilder2.buildMethod() : null;
            if (buildMethod == null || buildMethod.length() == 0) {
                buildMethod = JsonPOJOBuilder.DEFAULT_BUILD_METHOD;
            }
            try {
                method2 = builderClass.getMethod(buildMethod, null);
            } catch (NoSuchMethodException | SecurityException unused) {
                method2 = null;
            }
            if (method2 == null) {
                try {
                    method2 = builderClass.getMethod("create", null);
                } catch (NoSuchMethodException | SecurityException unused2) {
                }
            }
            if (method2 == null) {
                throw new JSONException("buildMethod not found.");
            }
            deserializeBeanInfo.setBuildMethod(method2);
            TypeUtils.setAccessible(method2);
        }
        Method[] methods2 = cls.getMethods();
        int length4 = methods2.length;
        int i19 = 0;
        while (true) {
            i = 1;
            if (i19 >= length4) {
                break;
            }
            Method method5 = methods2[i19];
            String name2 = method5.getName();
            if (name2.length() >= 4 && !Modifier.isStatic(method5.getModifiers()) && ((method5.getReturnType().equals(Void.TYPE) || method5.getReturnType().equals(cls)) && method5.getParameterTypes().length == 1)) {
                JSONField jSONField5 = (JSONField) method5.getAnnotation(JSONField.class);
                if (jSONField5 == null) {
                    jSONField5 = TypeUtils.getSupperMethodAnnotation(cls, method5);
                }
                if (jSONField5 == null) {
                    method = method5;
                    i6 = 0;
                    i7 = 0;
                } else if (jSONField5.deserialize()) {
                    int ordinal2 = jSONField5.ordinal();
                    i7 = SerializerFeature.of(jSONField5.serialzeFeatures());
                    if (jSONField5.name().length() != 0) {
                        deserializeBeanInfo.add(new FieldInfo(jSONField5.name(), method5, (Field) null, cls, type, ordinal2, i7));
                        TypeUtils.setAccessible(method5);
                    } else {
                        method = method5;
                        i6 = ordinal2;
                    }
                }
                if (name2.startsWith(p3.h)) {
                    char charAt2 = name2.charAt(3);
                    if (Character.isUpperCase(charAt2) || charAt2 > 512) {
                        decapitalize = TypeUtils.compatibleWithJavaBean ? TypeUtils.decapitalize(name2.substring(3)) : Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                    } else if (charAt2 == '_') {
                        decapitalize = name2.substring(4);
                    } else if (charAt2 == 'f') {
                        decapitalize = name2.substring(3);
                    } else if (name2.length() >= 5 && Character.isUpperCase(name2.charAt(4))) {
                        decapitalize = TypeUtils.decapitalize(name2.substring(3));
                    }
                    String str3 = decapitalize;
                    Field field = TypeUtils.getField(cls, str3);
                    if (field == null && method.getParameterTypes()[0] == Boolean.TYPE) {
                        field = TypeUtils.getField(cls, "is" + Character.toUpperCase(str3.charAt(0)) + str3.substring(1));
                    }
                    Field field2 = field;
                    if (field2 == null || (jSONField3 = (JSONField) field2.getAnnotation(JSONField.class)) == null) {
                        i8 = i6;
                        i9 = i7;
                    } else {
                        i8 = jSONField3.ordinal();
                        i9 = SerializerFeature.of(jSONField3.serialzeFeatures());
                        if (jSONField3.name().length() != 0) {
                            deserializeBeanInfo.add(new FieldInfo(jSONField3.name(), method, field2, cls, type, i8, i9));
                            i19++;
                        }
                    }
                    deserializeBeanInfo.add(new FieldInfo(str3, method, (Field) null, cls, type, i8, i9));
                    TypeUtils.setAccessible(method);
                    i19++;
                }
            }
            i19++;
        }
        int i20 = 0;
        Field[] fields = cls.getFields();
        int length5 = fields.length;
        int i21 = 0;
        while (i21 < length5) {
            Field field3 = fields[i21];
            if (!Modifier.isStatic(field3.getModifiers())) {
                Iterator<FieldInfo> it = deserializeBeanInfo.getFieldList().iterator();
                int i22 = i20;
                while (it.hasNext()) {
                    if (it.next().getName().equals(field3.getName())) {
                        i22 = i;
                    }
                }
                if (i22 == 0) {
                    String name3 = field3.getName();
                    JSONField jSONField6 = (JSONField) field3.getAnnotation(JSONField.class);
                    if (jSONField6 != null) {
                        int ordinal3 = jSONField6.ordinal();
                        int of2 = SerializerFeature.of(jSONField6.serialzeFeatures());
                        if (jSONField6.name().length() != 0) {
                            name3 = jSONField6.name();
                        }
                        str = name3;
                        i2 = ordinal3;
                        i3 = of2;
                    } else {
                        str = name3;
                        i2 = i20;
                        i3 = i2;
                    }
                    i4 = i21;
                    int i23 = i2;
                    i5 = i;
                    deserializeBeanInfo.add(new FieldInfo(str, (Method) null, field3, cls, type, i23, i3));
                    i21 = i4 + 1;
                    i = i5;
                    i20 = 0;
                }
            }
            i4 = i21;
            i5 = i;
            i21 = i4 + 1;
            i = i5;
            i20 = 0;
        }
        for (Method method6 : cls.getMethods()) {
            String name4 = method6.getName();
            if (name4.length() >= 4 && !Modifier.isStatic(method6.getModifiers()) && name4.startsWith(p3.f) && Character.isUpperCase(name4.charAt(3)) && method6.getParameterTypes().length == 0 && (Collection.class.isAssignableFrom(method6.getReturnType()) || Map.class.isAssignableFrom(method6.getReturnType()) || AtomicBoolean.class == method6.getReturnType() || AtomicInteger.class == method6.getReturnType() || AtomicLong.class == method6.getReturnType())) {
                JSONField jSONField7 = (JSONField) method6.getAnnotation(JSONField.class);
                String name5 = (jSONField7 == null || jSONField7.name().length() <= 0) ? Character.toLowerCase(name4.charAt(3)) + name4.substring(4) : jSONField7.name();
                if (deserializeBeanInfo.getField(name5) == null) {
                    deserializeBeanInfo.add(new FieldInfo(name5, method6, (Field) null, cls, type));
                    TypeUtils.setAccessible(method6);
                }
            }
        }
        return deserializeBeanInfo;
    }

    public boolean add(FieldInfo fieldInfo) {
        for (FieldInfo fieldInfo2 : this.fieldList) {
            if (fieldInfo2.getName().equals(fieldInfo.getName()) && (!fieldInfo2.isGetOnly() || fieldInfo.isGetOnly())) {
                if (!fieldInfo2.getFieldClass().isAssignableFrom(fieldInfo.getFieldClass())) {
                    return false;
                }
                this.fieldList.remove(fieldInfo2);
                this.fieldList.add(fieldInfo);
                this.sortedFieldList.add(fieldInfo);
                Collections.sort(this.sortedFieldList);
                return true;
            }
        }
        this.fieldList.add(fieldInfo);
        this.sortedFieldList.add(fieldInfo);
        Collections.sort(this.sortedFieldList);
        return true;
    }

    public Method getBuildMethod() {
        return this.buildMethod;
    }

    public Class<?> getBuilderClass() {
        return this.builderClass;
    }

    public Class<?> getClazz() {
        return this.clazz;
    }

    public Constructor<?> getCreatorConstructor() {
        return this.creatorConstructor;
    }

    public Constructor<?> getDefaultConstructor() {
        return this.defaultConstructor;
    }

    public Method getFactoryMethod() {
        return this.factoryMethod;
    }

    public FieldInfo getField(String str) {
        for (FieldInfo fieldInfo : this.fieldList) {
            if (fieldInfo.getName().equals(str)) {
                return fieldInfo;
            }
        }
        return null;
    }

    public List<FieldInfo> getFieldList() {
        return this.fieldList;
    }

    public int getParserFeatures() {
        return this.parserFeatures;
    }

    public List<FieldInfo> getSortedFieldList() {
        return this.sortedFieldList;
    }

    public void setBuildMethod(Method method) {
        this.buildMethod = method;
    }

    public void setCreatorConstructor(Constructor<?> constructor) {
        this.creatorConstructor = constructor;
    }

    public void setDefaultConstructor(Constructor<?> constructor) {
        this.defaultConstructor = constructor;
    }

    public void setFactoryMethod(Method method) {
        this.factoryMethod = method;
    }

    public DeserializeBeanInfo(Class<?> cls, Class<?> cls2) {
        this.fieldList = new ArrayList();
        this.sortedFieldList = new ArrayList();
        this.parserFeatures = 0;
        this.clazz = cls;
        this.builderClass = cls2;
        this.parserFeatures = TypeUtils.getParserFeatures(cls);
    }

    public static Class<?> getBuilderClass(Class<?> cls) {
        Class<?> builder;
        JSONType jSONType = (JSONType) cls.getAnnotation(JSONType.class);
        if (jSONType == null || (builder = jSONType.builder()) == Void.class) {
            return null;
        }
        return builder;
    }

    public static Constructor<?> getCreatorConstructor(Class<?> cls) {
        for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
            if (((JSONCreator) constructor.getAnnotation(JSONCreator.class)) != null) {
                return constructor;
            }
        }
        return null;
    }

    public static Constructor<?> getDefaultConstructor(Class<?> cls) {
        Constructor<?> constructor = null;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        int length = declaredConstructors.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Constructor<?> constructor2 = declaredConstructors[i];
            if (constructor2.getParameterTypes().length == 0) {
                constructor = constructor2;
                break;
            }
            i++;
        }
        if (constructor != null || !cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
            return constructor;
        }
        for (Constructor<?> constructor3 : cls.getDeclaredConstructors()) {
            if (constructor3.getParameterTypes().length == 1 && constructor3.getParameterTypes()[0].equals(cls.getDeclaringClass())) {
                return constructor3;
            }
        }
        return constructor;
    }

    public static Method getFactoryMethod(Class<?> cls) {
        for (Method method : cls.getDeclaredMethods()) {
            if (Modifier.isStatic(method.getModifiers()) && cls.isAssignableFrom(method.getReturnType()) && ((JSONCreator) method.getAnnotation(JSONCreator.class)) != null) {
                return method;
            }
        }
        return null;
    }
}
