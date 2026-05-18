package com.amap.api.col.p0003nsl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.constant.bf;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class oe {
    private static Map<Class<? extends od>, od> d = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private oh f3047a;
    private SQLiteDatabase b;
    private od c;

    public oe(Context context, od odVar) {
        try {
            this.f3047a = new oh(context.getApplicationContext(), odVar.b(), odVar.c(), odVar);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.c = odVar;
    }

    public static synchronized od a(Class<? extends od> cls) throws IllegalAccessException, InstantiationException {
        od odVar;
        synchronized (oe.class) {
            try {
                if (d.get(cls) == null) {
                    d.put(cls, cls.newInstance());
                }
                odVar = d.get(cls);
            } catch (Throwable th) {
                throw th;
            }
        }
        return odVar;
    }

    private <T> void b(String str, Object obj) {
        a(str, obj);
    }

    private <T> List<T> c(String str, Class<T> cls) {
        ArrayList arrayList;
        of b;
        String a2;
        Cursor cursor;
        String str2;
        String str3;
        synchronized (this.c) {
            try {
                arrayList = new ArrayList();
                b = b((Class) cls);
                a2 = a(b);
                if (this.b == null) {
                    this.b = a();
                }
            } catch (Throwable th) {
                throw th;
            }
            if (this.b == null || TextUtils.isEmpty(a2) || str == null) {
                return arrayList;
            }
            try {
                cursor = this.b.query(a2, null, str, null, null, null, null);
            } catch (Throwable th2) {
                th = th2;
                cursor = null;
            }
            try {
            } catch (Throwable th3) {
                th = th3;
                try {
                    ns.a(th, "dbs", bf.ao);
                    try {
                        SQLiteDatabase sQLiteDatabase = this.b;
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                            this.b = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        str2 = "dbs";
                        str3 = bf.ao;
                        ns.a(th, str2, str3);
                        return arrayList;
                    }
                    return arrayList;
                } finally {
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Throwable th5) {
                            ns.a(th5, "dbs", bf.ao);
                        }
                    }
                    try {
                        SQLiteDatabase sQLiteDatabase2 = this.b;
                        if (sQLiteDatabase2 == null) {
                            throw th;
                        }
                        sQLiteDatabase2.close();
                        this.b = null;
                        throw th;
                    } catch (Throwable th6) {
                        ns.a(th6, "dbs", bf.ao);
                    }
                }
            }
            if (cursor == null) {
                this.b.close();
                this.b = null;
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Throwable th7) {
                        ns.a(th7, "dbs", bf.ao);
                    }
                }
                try {
                    SQLiteDatabase sQLiteDatabase3 = this.b;
                    if (sQLiteDatabase3 != null) {
                        sQLiteDatabase3.close();
                        this.b = null;
                    }
                } catch (Throwable th8) {
                    ns.a(th8, "dbs", bf.ao);
                }
                return arrayList;
            }
            while (cursor.moveToNext()) {
                arrayList.add(a(cursor, cls, b));
            }
            try {
                cursor.close();
            } catch (Throwable th9) {
                ns.a(th9, "dbs", bf.ao);
            }
            try {
                SQLiteDatabase sQLiteDatabase4 = this.b;
                if (sQLiteDatabase4 != null) {
                    sQLiteDatabase4.close();
                    this.b = null;
                }
            } catch (Throwable th10) {
                th = th10;
                str2 = "dbs";
                str3 = bf.ao;
                ns.a(th, str2, str3);
                return arrayList;
            }
            return arrayList;
            throw th;
        }
    }

    private <T> void b(T t) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.c) {
            SQLiteDatabase b = b();
            this.b = b;
            if (b == null) {
                return;
            }
            try {
                a(b, t);
                sQLiteDatabase = this.b;
            } catch (Throwable th) {
                try {
                    ns.a(th, "dbs", "itd");
                    SQLiteDatabase sQLiteDatabase2 = this.b;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.close();
                    }
                } catch (Throwable th2) {
                    SQLiteDatabase sQLiteDatabase3 = this.b;
                    if (sQLiteDatabase3 != null) {
                        sQLiteDatabase3.close();
                        this.b = null;
                    }
                    throw th2;
                }
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                this.b = null;
            }
        }
    }

    public final <T> void a(String str, Class<T> cls) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.c) {
            try {
                String a2 = a(b((Class) cls));
                if (TextUtils.isEmpty(a2)) {
                    return;
                }
                SQLiteDatabase b = b();
                this.b = b;
                if (b == null) {
                    return;
                }
                try {
                    b.delete(a2, str, null);
                    sQLiteDatabase = this.b;
                } catch (Throwable th) {
                    try {
                        ns.a(th, "dbs", OapsKey.KEY_DL_DESC);
                        SQLiteDatabase sQLiteDatabase2 = this.b;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.close();
                        }
                    } catch (Throwable th2) {
                        SQLiteDatabase sQLiteDatabase3 = this.b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteDatabase3.close();
                            this.b = null;
                        }
                        throw th2;
                    }
                }
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                    this.b = null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final <T> List<T> b(String str, Class<T> cls) {
        return c(str, cls);
    }

    private SQLiteDatabase b() {
        SQLiteDatabase sQLiteDatabase;
        try {
            sQLiteDatabase = this.b;
        } catch (Throwable th) {
            ns.a(th, "dbs", "gwd");
        }
        if (sQLiteDatabase != null) {
            if (sQLiteDatabase.isReadOnly()) {
            }
            return this.b;
        }
        SQLiteDatabase sQLiteDatabase2 = this.b;
        if (sQLiteDatabase2 != null) {
            sQLiteDatabase2.close();
        }
        this.b = this.f3047a.getWritableDatabase();
        return this.b;
    }

    private <T> void a(String str, Object obj) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.c) {
            try {
                if (obj == null) {
                    return;
                }
                of b = b((Class) obj.getClass());
                String a2 = a(b);
                if (TextUtils.isEmpty(a2)) {
                    return;
                }
                ContentValues a3 = a(obj, b);
                SQLiteDatabase b2 = b();
                this.b = b2;
                if (b2 == null) {
                    return;
                }
                try {
                    b2.update(a2, a3, str, null);
                    sQLiteDatabase = this.b;
                } catch (Throwable th) {
                    try {
                        ns.a(th, "dbs", "udd");
                        SQLiteDatabase sQLiteDatabase2 = this.b;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.close();
                        }
                    } catch (Throwable th2) {
                        SQLiteDatabase sQLiteDatabase3 = this.b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteDatabase3.close();
                            this.b = null;
                        }
                        throw th2;
                    }
                }
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                    this.b = null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    private static <T> of b(Class<T> cls) {
        Annotation annotation = cls.getAnnotation(of.class);
        if (annotation != null) {
            return (of) annotation;
        }
        return null;
    }

    public final void a(Object obj, String str) {
        synchronized (this.c) {
            try {
                List b = b(str, (Class) obj.getClass());
                if (b != null && b.size() != 0) {
                    b(str, obj);
                }
                a((oe) obj);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private <T> void a(T t) {
        b((oe) t);
    }

    private static <T> void a(SQLiteDatabase sQLiteDatabase, T t) {
        of b = b((Class) t.getClass());
        String a2 = a(b);
        if (TextUtils.isEmpty(a2) || sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.insert(a2, null, a(t, b));
    }

    public final <T> void a(List<T> list) {
        String str;
        String str2;
        synchronized (this.c) {
            try {
                if (list.size() == 0) {
                    return;
                }
                SQLiteDatabase b = b();
                this.b = b;
                if (b == null) {
                    return;
                }
                try {
                    b.beginTransaction();
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        a(this.b, it.next());
                    }
                    this.b.setTransactionSuccessful();
                } catch (Throwable th) {
                    try {
                        ns.a(th, "dbs", "ild");
                        try {
                            if (this.b.inTransaction()) {
                                this.b.endTransaction();
                            }
                        } catch (Throwable th2) {
                            ns.a(th2, "dbs", "ild");
                        }
                        try {
                            this.b.close();
                            this.b = null;
                        } catch (Throwable th3) {
                            th = th3;
                            str = "dbs";
                            str2 = "ild";
                            ns.a(th, str, str2);
                        }
                    } finally {
                        try {
                            if (this.b.inTransaction()) {
                                this.b.endTransaction();
                            }
                        } catch (Throwable th4) {
                            ns.a(th4, "dbs", "ild");
                        }
                        try {
                            this.b.close();
                            this.b = null;
                            throw th;
                        } catch (Throwable th5) {
                            ns.a(th5, "dbs", "ild");
                        }
                    }
                }
                try {
                    this.b.close();
                    this.b = null;
                } catch (Throwable th6) {
                    th = th6;
                    str = "dbs";
                    str2 = "ild";
                    ns.a(th, str, str2);
                }
            } catch (Throwable th7) {
                throw th7;
            }
        }
    }

    private static <T> T a(Cursor cursor, Class<T> cls, of ofVar) throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
        Field[] a2 = a((Class<?>) cls, ofVar.b());
        Constructor<T> declaredConstructor = cls.getDeclaredConstructor(null);
        declaredConstructor.setAccessible(true);
        T newInstance = declaredConstructor.newInstance(null);
        for (Field field : a2) {
            field.setAccessible(true);
            Annotation annotation = field.getAnnotation(og.class);
            if (annotation != null) {
                og ogVar = (og) annotation;
                int b = ogVar.b();
                int columnIndex = cursor.getColumnIndex(ogVar.a());
                switch (b) {
                    case 1:
                        field.set(newInstance, Short.valueOf(cursor.getShort(columnIndex)));
                        break;
                    case 2:
                        field.set(newInstance, Integer.valueOf(cursor.getInt(columnIndex)));
                        break;
                    case 3:
                        field.set(newInstance, Float.valueOf(cursor.getFloat(columnIndex)));
                        break;
                    case 4:
                        field.set(newInstance, Double.valueOf(cursor.getDouble(columnIndex)));
                        break;
                    case 5:
                        field.set(newInstance, Long.valueOf(cursor.getLong(columnIndex)));
                        break;
                    case 6:
                        field.set(newInstance, cursor.getString(columnIndex));
                        break;
                    case 7:
                        field.set(newInstance, cursor.getBlob(columnIndex));
                        break;
                }
            }
        }
        return newInstance;
    }

    private static void a(Object obj, Field field, ContentValues contentValues) {
        Annotation annotation = field.getAnnotation(og.class);
        if (annotation == null) {
        }
        og ogVar = (og) annotation;
        try {
            switch (ogVar.b()) {
                case 1:
                    contentValues.put(ogVar.a(), Short.valueOf(field.getShort(obj)));
                    break;
                case 2:
                    contentValues.put(ogVar.a(), Integer.valueOf(field.getInt(obj)));
                    break;
                case 3:
                    contentValues.put(ogVar.a(), Float.valueOf(field.getFloat(obj)));
                    break;
                case 4:
                    contentValues.put(ogVar.a(), Double.valueOf(field.getDouble(obj)));
                    break;
                case 5:
                    contentValues.put(ogVar.a(), Long.valueOf(field.getLong(obj)));
                    break;
                case 6:
                    contentValues.put(ogVar.a(), (String) field.get(obj));
                    break;
                case 7:
                    contentValues.put(ogVar.a(), (byte[]) field.get(obj));
                    break;
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    private static ContentValues a(Object obj, of ofVar) {
        ContentValues contentValues = new ContentValues();
        for (Field field : a(obj.getClass(), ofVar.b())) {
            field.setAccessible(true);
            a(obj, field, contentValues);
        }
        return contentValues;
    }

    private static Field[] a(Class<?> cls, boolean z) {
        if (cls == null) {
            return null;
        }
        if (z) {
            return cls.getSuperclass().getDeclaredFields();
        }
        return cls.getDeclaredFields();
    }

    private SQLiteDatabase a() {
        try {
            if (this.b == null) {
                this.b = this.f3047a.getReadableDatabase();
            }
        } catch (Throwable th) {
            ns.a(th, "dbs", "grd");
        }
        return this.b;
    }

    private static <T> String a(of ofVar) {
        if (ofVar == null) {
            return null;
        }
        return ofVar.a();
    }
}
