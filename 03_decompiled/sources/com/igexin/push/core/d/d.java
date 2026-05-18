package com.igexin.push.core.d;

import android.text.TextUtils;
import com.getui.gtc.base.util.io.IOUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.igexin.push.core.ServiceManager;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6132a = "grp.prop";
    public static final String b = "itmp";
    public static final String c = "itop";
    public static final String d = "c";
    public static final String e = "i";
    public static final String f = "p";
    public static final String g = "s";
    private static final String h = "RpConfig";
    private static final d i = new d();
    private final String j;
    private long k;
    private final Map<String, String> l = new ConcurrentHashMap();

    private d() {
        String str = ServiceManager.b.getFilesDir().getAbsolutePath() + "/grp.prop";
        this.j = str;
        try {
            File file = new File(str);
            if (file.exists()) {
                return;
            }
            file.createNewFile();
        } catch (IOException e2) {
            com.igexin.c.a.c.a.a(e2);
        }
    }

    private int a(String str, int... iArr) {
        try {
            return Integer.parseInt(a(str));
        } catch (NumberFormatException e2) {
            com.igexin.c.a.c.a.a(e2);
            if (iArr == null || iArr.length != 1) {
                return -1;
            }
            return iArr[0];
        }
    }

    private void c(final String str) {
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.d.d.2
            @Override // com.igexin.push.b.d
            public final void a_() throws Exception {
                d.this.a(new com.igexin.push.core.g.a<RandomAccessFile>() { // from class: com.igexin.push.core.d.d.2.2
                    /* renamed from: a, reason: avoid collision after fix types in other method */
                    private void a2(RandomAccessFile randomAccessFile) {
                        if (d.this.b()) {
                            d.this.a(randomAccessFile);
                        }
                        d.this.l.remove(str);
                        try {
                            randomAccessFile.setLength(0L);
                            for (Map.Entry entry : d.this.l.entrySet()) {
                                randomAccessFile.writeBytes(((String) entry.getKey()) + ContainerUtils.KEY_VALUE_DELIMITER + ((String) entry.getValue()));
                                randomAccessFile.writeBytes("\n");
                            }
                        } catch (IOException e2) {
                            com.igexin.c.a.c.a.a(e2);
                        }
                    }

                    @Override // com.igexin.push.core.g.a
                    public final /* synthetic */ void a(RandomAccessFile randomAccessFile) {
                        RandomAccessFile randomAccessFile2 = randomAccessFile;
                        if (d.this.b()) {
                            d.this.a(randomAccessFile2);
                        }
                        d.this.l.remove(str);
                        try {
                            randomAccessFile2.setLength(0L);
                            for (Map.Entry entry : d.this.l.entrySet()) {
                                randomAccessFile2.writeBytes(((String) entry.getKey()) + ContainerUtils.KEY_VALUE_DELIMITER + ((String) entry.getValue()));
                                randomAccessFile2.writeBytes("\n");
                            }
                        } catch (IOException e2) {
                            com.igexin.c.a.c.a.a(e2);
                        }
                    }
                }.a(new com.igexin.push.core.g.a<RandomAccessFile>() { // from class: com.igexin.push.core.d.d.2.1
                    private void a() {
                        d.this.b();
                    }

                    @Override // com.igexin.push.core.g.a
                    public final /* bridge */ /* synthetic */ void a(RandomAccessFile randomAccessFile) {
                        d.this.b();
                    }
                }));
            }
        }, false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b() {
        long lastModified = new File(this.j).lastModified();
        boolean z = this.k != lastModified;
        this.k = lastModified;
        return z;
    }

    public final long a(String str, long... jArr) {
        try {
            return Long.parseLong(a(str));
        } catch (NumberFormatException e2) {
            com.igexin.c.a.c.a.a(e2);
            if (jArr.length == 1) {
                return jArr[0];
            }
            return 0L;
        }
    }

    public static d a() {
        return i;
    }

    public final boolean b(String str) {
        return Boolean.parseBoolean(a(str));
    }

    public final String a(String str) {
        if (b()) {
            a(new com.igexin.push.core.g.a<RandomAccessFile>() { // from class: com.igexin.push.core.d.d.3
                /* renamed from: a, reason: avoid collision after fix types in other method */
                private void a2(RandomAccessFile randomAccessFile) {
                    d.this.a(randomAccessFile);
                }

                @Override // com.igexin.push.core.g.a
                public final /* bridge */ /* synthetic */ void a(RandomAccessFile randomAccessFile) {
                    d.this.a(randomAccessFile);
                }
            });
        }
        return this.l.get(str);
    }

    private ArrayList<String> a(String str, ArrayList<String> arrayList) {
        String a2 = a(str);
        try {
            if (TextUtils.isEmpty(a2)) {
                return arrayList;
            }
            ArrayList<String> arrayList2 = new ArrayList<>();
            JSONArray jSONArray = new JSONArray(a2);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String optString = jSONArray.optString(i2);
                if (!TextUtils.isEmpty(optString)) {
                    arrayList2.add(optString);
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.igexin.push.core.g.a<RandomAccessFile> aVar) {
        RandomAccessFile randomAccessFile;
        FileLock fileLock = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(new File(this.j), "rw");
                try {
                    fileLock = randomAccessFile.getChannel().lock();
                    if (fileLock.isValid()) {
                        aVar.a((com.igexin.push.core.g.a<RandomAccessFile>) randomAccessFile);
                    }
                    if (fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    IOUtils.safeClose(randomAccessFile);
                } catch (Exception e2) {
                    e = e2;
                    com.igexin.c.a.c.a.a(e);
                    com.igexin.c.a.c.a.a("RpConfig| getProcessLock err：" + e.toString(), new Object[0]);
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException unused2) {
                        }
                    }
                    IOUtils.safeClose(randomAccessFile);
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0 && fileLock.isValid()) {
                    try {
                        fileLock.release();
                    } catch (IOException unused3) {
                    }
                }
                IOUtils.safeClose(null);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            randomAccessFile = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                fileLock.release();
            }
            IOUtils.safeClose(null);
            throw th;
        }
    }

    public final void a(final String str, final Object obj) {
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.d.d.1
            @Override // com.igexin.push.b.d
            public final void a_() throws Exception {
                d.this.a(new com.igexin.push.core.g.a<RandomAccessFile>() { // from class: com.igexin.push.core.d.d.1.2
                    /* renamed from: a, reason: avoid collision after fix types in other method */
                    private void a2(RandomAccessFile randomAccessFile) {
                        String jSONArray;
                        if (d.this.b()) {
                            d.this.a(randomAccessFile);
                        }
                        Object obj2 = obj;
                        if (obj2 instanceof List) {
                            try {
                                jSONArray = new JSONArray((Collection) obj).toString();
                            } catch (Throwable th) {
                                com.igexin.c.a.c.a.a(th);
                                return;
                            }
                        } else {
                            jSONArray = String.valueOf(obj2);
                        }
                        d.this.l.put(str, jSONArray);
                        try {
                            randomAccessFile.setLength(0L);
                            for (Map.Entry entry : d.this.l.entrySet()) {
                                randomAccessFile.writeBytes(((String) entry.getKey()) + ContainerUtils.KEY_VALUE_DELIMITER + ((String) entry.getValue()));
                                randomAccessFile.writeBytes("\n");
                            }
                        } catch (IOException e2) {
                            com.igexin.c.a.c.a.a(e2);
                        }
                    }

                    @Override // com.igexin.push.core.g.a
                    public final /* synthetic */ void a(RandomAccessFile randomAccessFile) {
                        String jSONArray;
                        RandomAccessFile randomAccessFile2 = randomAccessFile;
                        if (d.this.b()) {
                            d.this.a(randomAccessFile2);
                        }
                        Object obj2 = obj;
                        if (obj2 instanceof List) {
                            try {
                                jSONArray = new JSONArray((Collection) obj).toString();
                            } catch (Throwable th) {
                                com.igexin.c.a.c.a.a(th);
                                return;
                            }
                        } else {
                            jSONArray = String.valueOf(obj2);
                        }
                        d.this.l.put(str, jSONArray);
                        try {
                            randomAccessFile2.setLength(0L);
                            for (Map.Entry entry : d.this.l.entrySet()) {
                                randomAccessFile2.writeBytes(((String) entry.getKey()) + ContainerUtils.KEY_VALUE_DELIMITER + ((String) entry.getValue()));
                                randomAccessFile2.writeBytes("\n");
                            }
                        } catch (IOException e2) {
                            com.igexin.c.a.c.a.a(e2);
                        }
                    }
                }.a(new com.igexin.push.core.g.a<RandomAccessFile>() { // from class: com.igexin.push.core.d.d.1.1
                    private void a() {
                        d.this.b();
                    }

                    @Override // com.igexin.push.core.g.a
                    public final /* bridge */ /* synthetic */ void a(RandomAccessFile randomAccessFile) {
                        d.this.b();
                    }
                }));
            }
        }, false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(RandomAccessFile randomAccessFile) {
        int i2;
        try {
            this.l.clear();
            while (true) {
                String readLine = randomAccessFile.readLine();
                if (readLine == null) {
                    return true;
                }
                int indexOf = readLine.indexOf(ContainerUtils.KEY_VALUE_DELIMITER);
                if (indexOf >= 0 && (i2 = indexOf + 1) != readLine.length()) {
                    this.l.put(readLine.substring(0, indexOf), readLine.substring(i2));
                }
            }
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            return false;
        }
    }
}
