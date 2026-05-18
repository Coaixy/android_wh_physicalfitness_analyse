package com.opos.cmn.biz.ststrategy.utils;

import android.content.Context;
import com.opos.cmn.biz.ststrategy.entity.STConfigEntity;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static final String f7359a = "e";
    private static final ReentrantReadWriteLock b = new ReentrantReadWriteLock();
    private static final ReentrantReadWriteLock c = new ReentrantReadWriteLock();
    private static STConfigEntity d = null;

    public static int a(Context context, JSONObject jSONObject) {
        int i = 0;
        if (context != null && jSONObject != null) {
            try {
                if (jSONObject.has("data") && !jSONObject.isNull("data")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    if (jSONObject2.has("currTime") && !jSONObject2.isNull("currTime")) {
                        i = jSONObject2.getInt("currTime");
                    }
                }
            } catch (JSONException e) {
                com.opos.cmn.an.f.a.c(f7359a, "", e);
            }
        }
        com.opos.cmn.an.f.a.b(f7359a, "currTime=" + i);
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject b(android.content.Context r8) {
        /*
            java.lang.String r0 = ""
            r1 = 0
            if (r8 == 0) goto Lc8
            java.util.concurrent.locks.ReentrantReadWriteLock r2 = com.opos.cmn.biz.ststrategy.utils.e.c     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = r2.readLock()     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
            r2.lock()     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
            boolean r2 = c(r8)     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
            if (r2 == 0) goto La7
            java.lang.String r2 = com.opos.cmn.biz.ststrategy.utils.e.f7359a     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
            java.lang.String r3 = "st config file exists."
            com.opos.cmn.an.f.a.b(r2, r3)     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
            java.lang.String r3 = d(r8)     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
            java.io.FileInputStream r8 = r8.openFileInput(r3)     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
            if (r8 == 0) goto L75
            int r3 = r8.available()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            if (r3 <= 0) goto L75
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            r3.<init>()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            java.lang.String r4 = "fileInputStream="
            r3.append(r4)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            int r4 = r8.available()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            r3.append(r4)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            com.opos.cmn.an.f.a.b(r2, r3)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            byte[] r3 = a(r8)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            if (r3 == 0) goto L7a
            int r4 = r3.length     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            if (r4 <= 0) goto L7a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            r4.<init>()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            java.lang.String r5 = "bytes="
            r4.append(r5)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            int r5 = r3.length     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            r4.append(r5)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            com.opos.cmn.an.f.a.b(r2, r4)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            int r5 = r3.length     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            java.lang.String r6 = "UTF-8"
            r7 = 0
            r4.<init>(r3, r7, r5, r6)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            r1 = r2
            goto L7a
        L71:
            r2 = move-exception
            goto L9a
        L73:
            r2 = move-exception
            goto L8b
        L75:
            java.lang.String r3 = "fileInputStream=null."
            com.opos.cmn.an.f.a.b(r2, r3)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
        L7a:
            if (r8 == 0) goto Lae
            r8.close()     // Catch: java.lang.Throwable -> L80 java.io.IOException -> L82
            goto Lae
        L80:
            r8 = move-exception
            goto Lbe
        L82:
            r8 = move-exception
            java.lang.String r2 = com.opos.cmn.biz.ststrategy.utils.e.f7359a     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
        L85:
            com.opos.cmn.an.f.a.c(r2, r0, r8)     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
            goto Lae
        L89:
            r8 = move-exception
            goto Lb8
        L8b:
            java.lang.String r3 = com.opos.cmn.biz.ststrategy.utils.e.f7359a     // Catch: java.lang.Throwable -> L71
            com.opos.cmn.an.f.a.c(r3, r0, r2)     // Catch: java.lang.Throwable -> L71
            if (r8 == 0) goto Lae
            r8.close()     // Catch: java.lang.Throwable -> L80 java.io.IOException -> L96
            goto Lae
        L96:
            r8 = move-exception
            java.lang.String r2 = com.opos.cmn.biz.ststrategy.utils.e.f7359a     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
            goto L85
        L9a:
            if (r8 == 0) goto La6
            r8.close()     // Catch: java.lang.Throwable -> L80 java.io.IOException -> La0
            goto La6
        La0:
            r8 = move-exception
            java.lang.String r3 = com.opos.cmn.biz.ststrategy.utils.e.f7359a     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
            com.opos.cmn.an.f.a.c(r3, r0, r8)     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
        La6:
            throw r2     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
        La7:
            java.lang.String r8 = com.opos.cmn.biz.ststrategy.utils.e.f7359a     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
            java.lang.String r2 = "st config file not exists!!!"
            com.opos.cmn.an.f.a.a(r8, r2)     // Catch: java.lang.Throwable -> L80 java.io.FileNotFoundException -> L89
        Lae:
            java.util.concurrent.locks.ReentrantReadWriteLock r8 = com.opos.cmn.biz.ststrategy.utils.e.c
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r8 = r8.readLock()
            r8.unlock()
            goto Lc8
        Lb8:
            java.lang.String r2 = com.opos.cmn.biz.ststrategy.utils.e.f7359a     // Catch: java.lang.Throwable -> L80
            com.opos.cmn.an.f.a.c(r2, r0, r8)     // Catch: java.lang.Throwable -> L80
            goto Lae
        Lbe:
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.opos.cmn.biz.ststrategy.utils.e.c
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.unlock()
            throw r8
        Lc8:
            java.lang.String r8 = com.opos.cmn.biz.ststrategy.utils.e.f7359a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "get local STConfig json="
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.opos.cmn.an.f.a.b(r8, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.biz.ststrategy.utils.e.b(android.content.Context):org.json.JSONObject");
    }

    public static boolean c(Context context) {
        if (context != null) {
            try {
                return new File(context.getFilesDir(), d(context)).exists();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c(f7359a, "", e);
            }
        }
        return false;
    }

    public static String d(Context context) {
        com.opos.cmn.an.f.a.b(f7359a, "getSTConfigFileName=acs_st_config_merge.ini");
        return "acs_st_config_merge.ini";
    }

    public static STConfigEntity a() {
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = b;
            reentrantReadWriteLock.readLock().lock();
            STConfigEntity sTConfigEntity = d;
            reentrantReadWriteLock.readLock().unlock();
            return sTConfigEntity;
        } catch (Throwable th) {
            b.readLock().unlock();
            throw th;
        }
    }

    public static synchronized boolean b(Context context, JSONObject jSONObject) {
        String str;
        boolean z;
        boolean z2;
        STConfigEntity a2;
        synchronized (e.class) {
            try {
                str = f7359a;
                com.opos.cmn.an.f.a.b(str, "saveOrMergeSTConfig begin");
                z = false;
            } catch (Throwable th) {
                throw th;
            }
            if (context != null && jSONObject != null) {
                if (c(context)) {
                    com.opos.cmn.an.f.a.b(str, "onlineJsonArray getMetaListArray");
                    JSONArray a3 = c.a(context, jSONObject);
                    if (a3 == null || a3.length() <= 0) {
                        z2 = false;
                    } else {
                        HashSet<String> b2 = c.b(context, jSONObject);
                        JSONObject b3 = b(context);
                        z2 = true;
                        if (b3 != null) {
                            com.opos.cmn.an.f.a.b(str, "localJsonArray getMetaListArray");
                            JSONArray a4 = c.a(context, b3);
                            if (a4 != null && a4.length() > 0) {
                                z2 = c.a(a4, a3, b2);
                            }
                        }
                    }
                    if (z2 && (a2 = g.a(jSONObject)) != null) {
                        a(a2);
                        z = c(context, jSONObject);
                    }
                } else {
                    STConfigEntity a5 = g.a(jSONObject);
                    if (a5 != null) {
                        a(a5);
                        z = c(context, jSONObject);
                    }
                }
                throw th;
            }
            com.opos.cmn.an.f.a.b(str, "saveOrMergeSTConfig end result:" + z);
        }
        return z;
    }

    private static boolean c(Context context, JSONObject jSONObject) {
        byte[] d2;
        boolean a2 = (context == null || jSONObject == null || (d2 = d(context, jSONObject)) == null || d2.length <= 0) ? false : a(context, d2);
        com.opos.cmn.an.f.a.b(f7359a, "savejsonObjectSTConfig to file result: " + a2);
        return a2;
    }

    private static byte[] d(Context context, JSONObject jSONObject) {
        byte[] bArr = null;
        if (context != null && jSONObject != null) {
            try {
                String jSONObject2 = jSONObject.toString();
                if (jSONObject2 != null) {
                    try {
                        bArr = jSONObject2.getBytes("UTF-8");
                    } catch (Exception unused) {
                        bArr = jSONObject2.getBytes();
                    }
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c(f7359a, "", e);
            }
        }
        String str = f7359a;
        StringBuilder sb = new StringBuilder();
        sb.append("getJsonObjectBytes bytes is null ?");
        sb.append(bArr == null ? "true" : "false");
        com.opos.cmn.an.f.a.b(str, sb.toString());
        return bArr;
    }

    public static synchronized STConfigEntity a(Context context) {
        STConfigEntity a2;
        synchronized (e.class) {
            if (context != null) {
                try {
                    boolean z = a() == null;
                    String str = f7359a;
                    com.opos.cmn.an.f.a.b(str, "get stConfig Entity，is read from file=" + z);
                    if (z) {
                        STConfigEntity a3 = g.a(context);
                        if (a() != null || a3 == null) {
                            com.opos.cmn.an.f.a.b(str, "getSTConfigEntity != null || tempSTConfigEntity == null");
                        } else {
                            a(a3);
                        }
                    }
                    a2 = a();
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                a2 = null;
            }
        }
        return a2;
    }

    public static JSONObject a(Context context, com.opos.cmn.func.a.a.e eVar) {
        InputStream inputStream;
        byte[] a2;
        JSONObject jSONObject = null;
        if (context != null && eVar != null && (inputStream = eVar.c) != null && (a2 = a(inputStream)) != null && a2.length > 0) {
            try {
                JSONObject jSONObject2 = new JSONObject(new String(a2, 0, a2.length, "UTF-8"));
                if (jSONObject2.has("code") && !jSONObject2.isNull("code")) {
                    int i = jSONObject2.getInt("code");
                    if (i == 0) {
                        try {
                            if (jSONObject2.has("data") && !jSONObject2.isNull("data")) {
                                JSONObject jSONObject3 = jSONObject2.getJSONObject("data");
                                if (jSONObject3.has("strategy") && !jSONObject3.isNull("strategy")) {
                                    JSONObject jSONObject4 = jSONObject3.getJSONObject("strategy");
                                    if (jSONObject4.has("nxLimit") && !jSONObject4.isNull("nxLimit")) {
                                        long j = jSONObject4.getLong("nxLimit");
                                        com.opos.cmn.an.f.a.b(f7359a, "set ntLimit=" + j);
                                        d.a(context, j);
                                    }
                                    if (jSONObject4.has("dtLimit") && !jSONObject4.isNull("dtLimit")) {
                                        int i2 = jSONObject4.getInt("dtLimit");
                                        com.opos.cmn.an.f.a.b(f7359a, "set dtLimit=" + i2);
                                        d.a(context, i2);
                                    }
                                    if (jSONObject4.has("blackListLimit") && !jSONObject4.isNull("blackListLimit")) {
                                        int i3 = jSONObject4.getInt("blackListLimit");
                                        com.opos.cmn.an.f.a.b(f7359a, "set blaLimit=" + i3);
                                        d.b(context, i3);
                                    }
                                }
                            }
                            d.a(context, com.opos.cmn.biz.a.d.a(context));
                        } catch (Exception e) {
                            e = e;
                            jSONObject = jSONObject2;
                            com.opos.cmn.an.f.a.c(f7359a, "", e);
                            com.opos.cmn.an.f.a.a(f7359a, "netResponseToJsonObject result:" + jSONObject);
                            return jSONObject;
                        }
                    } else if (-3 != i) {
                        String string = jSONObject2.getString("msg");
                        String str = f7359a;
                        StringBuilder sb = new StringBuilder();
                        sb.append("netResponseToJsonObject code=");
                        sb.append(i);
                        sb.append(",msg=");
                        if (string == null) {
                            string = "";
                        }
                        sb.append(string);
                        sb.append(",json=");
                        sb.append(jSONObject2.toString());
                        com.opos.cmn.an.f.a.b(str, sb.toString());
                    }
                    jSONObject = jSONObject2;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        com.opos.cmn.an.f.a.a(f7359a, "netResponseToJsonObject result:" + jSONObject);
        return jSONObject;
    }

    private static void a(STConfigEntity sTConfigEntity) {
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = b;
            reentrantReadWriteLock.writeLock().lock();
            d = sTConfigEntity;
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            b.writeLock().unlock();
            throw th;
        }
    }

    private static boolean a(Context context, byte[] bArr) {
        boolean z = false;
        if (context != null && bArr != null && bArr.length > 0) {
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    c.writeLock().lock();
                    fileOutputStream = context.openFileOutput(d(context), 0);
                    if (fileOutputStream != null) {
                        fileOutputStream.write(bArr, 0, bArr.length);
                        fileOutputStream.flush();
                        com.opos.cmn.an.f.a.b(f7359a, "fileOutputStream flush!!!");
                        z = true;
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e) {
                            e = e;
                            com.opos.cmn.an.f.a.c(f7359a, "", e);
                            c.writeLock().unlock();
                            return z;
                        }
                    }
                } catch (FileNotFoundException e2) {
                    com.opos.cmn.an.f.a.c(f7359a, "", e2);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            e = e3;
                            com.opos.cmn.an.f.a.c(f7359a, "", e);
                            c.writeLock().unlock();
                            return z;
                        }
                    }
                } catch (IOException e4) {
                    com.opos.cmn.an.f.a.c(f7359a, "", e4);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e5) {
                            e = e5;
                            com.opos.cmn.an.f.a.c(f7359a, "", e);
                            c.writeLock().unlock();
                            return z;
                        }
                    }
                }
                c.writeLock().unlock();
            } catch (Throwable th) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e6) {
                        com.opos.cmn.an.f.a.c(f7359a, "", e6);
                    }
                }
                c.writeLock().unlock();
                throw th;
            }
        }
        return z;
    }

    private static byte[] a(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (-1 == read) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c(f7359a, "", e);
            return null;
        }
    }
}
