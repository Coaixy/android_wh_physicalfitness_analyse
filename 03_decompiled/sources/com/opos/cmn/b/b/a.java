package com.opos.cmn.b.b;

import java.lang.reflect.Field;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Class<?> f7288a;

    public a(Class<?> cls) {
        this.f7288a = cls;
    }

    public Field a(String str) {
        try {
            if (this.f7288a == null || com.opos.cmn.an.d.a.a(str)) {
                return null;
            }
            return this.f7288a.getDeclaredField(str);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ReflectEngine", "getDeclareField", e);
            return null;
        }
    }

    public void a(Field field, Object obj, Object obj2) {
        try {
            if (this.f7288a == null || field == null || obj == null) {
                return;
            }
            field.setAccessible(true);
            field.set(obj, obj2);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ReflectEngine", "setFieldValue", e);
        }
    }
}
