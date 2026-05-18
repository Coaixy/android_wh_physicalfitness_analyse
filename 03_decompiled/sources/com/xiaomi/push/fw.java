package com.xiaomi.push;

import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class fw {

    /* renamed from: a, reason: collision with root package name */
    private static fw f12219a;

    /* renamed from: a, reason: collision with other field name */
    private Map<String, Object> f512a = new ConcurrentHashMap();
    private Map<String, Object> b = new ConcurrentHashMap();

    private fw() {
        m522a();
    }

    public static synchronized fw a() {
        fw fwVar;
        synchronized (fw.class) {
            try {
                if (f12219a == null) {
                    f12219a = new fw();
                }
                fwVar = f12219a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fwVar;
    }

    /* renamed from: a, reason: collision with other method in class */
    public Object m521a(String str, String str2) {
        return this.f512a.get(a(str, str2));
    }

    private String a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(str);
        sb.append("/>");
        if (str != null) {
            sb.append("<");
            sb.append(str2);
            sb.append("/>");
        }
        return sb.toString();
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m522a() {
        InputStream inputStream;
        Map<String, Object> map;
        Object obj;
        Map<String, Object> map2;
        Object obj2;
        try {
            for (ClassLoader classLoader : m520a()) {
                Enumeration<URL> resources = classLoader.getResources("META-INF/smack.providers");
                while (resources.hasMoreElements()) {
                    try {
                        inputStream = resources.nextElement().openStream();
                        try {
                            XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
                            newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                            newPullParser.setInput(inputStream, "UTF-8");
                            int eventType = newPullParser.getEventType();
                            do {
                                if (eventType == 2) {
                                    if (newPullParser.getName().equals("iqProvider")) {
                                        newPullParser.next();
                                        newPullParser.next();
                                        String nextText = newPullParser.nextText();
                                        newPullParser.next();
                                        newPullParser.next();
                                        String nextText2 = newPullParser.nextText();
                                        newPullParser.next();
                                        newPullParser.next();
                                        String nextText3 = newPullParser.nextText();
                                        String a2 = a(nextText, nextText2);
                                        if (!this.b.containsKey(a2)) {
                                            try {
                                                Class<?> cls = Class.forName(nextText3);
                                                if (fu.class.isAssignableFrom(cls)) {
                                                    map2 = this.b;
                                                    obj2 = cls.newInstance();
                                                } else if (fn.class.isAssignableFrom(cls)) {
                                                    map2 = this.b;
                                                    obj2 = cls;
                                                }
                                                map2.put(a2, obj2);
                                            } catch (ClassNotFoundException e) {
                                                e = e;
                                                e.printStackTrace();
                                                eventType = newPullParser.next();
                                            }
                                        }
                                    } else if (newPullParser.getName().equals("extensionProvider")) {
                                        newPullParser.next();
                                        newPullParser.next();
                                        String nextText4 = newPullParser.nextText();
                                        newPullParser.next();
                                        newPullParser.next();
                                        String nextText5 = newPullParser.nextText();
                                        newPullParser.next();
                                        newPullParser.next();
                                        String nextText6 = newPullParser.nextText();
                                        String a3 = a(nextText4, nextText5);
                                        if (!this.f512a.containsKey(a3)) {
                                            try {
                                                Class<?> cls2 = Class.forName(nextText6);
                                                if (fv.class.isAssignableFrom(cls2)) {
                                                    map = this.f512a;
                                                    obj = cls2.newInstance();
                                                } else if (fq.class.isAssignableFrom(cls2)) {
                                                    map = this.f512a;
                                                    obj = cls2;
                                                }
                                                map.put(a3, obj);
                                            } catch (ClassNotFoundException e2) {
                                                e = e2;
                                                e.printStackTrace();
                                                eventType = newPullParser.next();
                                            }
                                        }
                                    }
                                }
                                eventType = newPullParser.next();
                            } while (eventType != 1);
                            inputStream.close();
                        } catch (Throwable th) {
                            th = th;
                            try {
                                inputStream.close();
                            } catch (Exception unused) {
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = null;
                    }
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public void a(String str, String str2, Object obj) {
        if (!(obj instanceof fv) && !(obj instanceof Class)) {
            throw new IllegalArgumentException("Provider must be a PacketExtensionProvider or a Class instance.");
        }
        this.f512a.put(a(str, str2), obj);
    }

    /* renamed from: a, reason: collision with other method in class */
    private ClassLoader[] m520a() {
        ClassLoader[] classLoaderArr = {fw.class.getClassLoader(), Thread.currentThread().getContextClassLoader()};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 2; i++) {
            ClassLoader classLoader = classLoaderArr[i];
            if (classLoader != null) {
                arrayList.add(classLoader);
            }
        }
        return (ClassLoader[]) arrayList.toArray(new ClassLoader[arrayList.size()]);
    }
}
