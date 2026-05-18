package com.ta.utdid2.b.a;

import com.ta.utdid2.b.a.b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {
    private static final Object b = new Object();

    /* renamed from: a, reason: collision with root package name */
    private File f9850a;

    /* renamed from: a, reason: collision with other field name */
    private final Object f23a = new Object();

    /* renamed from: a, reason: collision with other field name */
    private HashMap<File, a> f24a = new HashMap<>();

    public static final class a implements b {
        private static final Object c = new Object();

        /* renamed from: a, reason: collision with root package name */
        private Map f9851a;

        /* renamed from: a, reason: collision with other field name */
        private WeakHashMap<b.InterfaceC1029b, Object> f25a;
        private final File b;

        /* renamed from: c, reason: collision with other field name */
        private final int f26c;

        /* renamed from: c, reason: collision with other field name */
        private final File f27c;
        private boolean j = false;

        public a(File file, int i, Map map) {
            this.b = file;
            this.f27c = d.a(file);
            this.f26c = i;
            this.f9851a = map == null ? new HashMap() : map;
            this.f25a = new WeakHashMap<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean e() {
            if (this.b.exists()) {
                if (this.f27c.exists()) {
                    this.b.delete();
                } else if (!this.b.renameTo(this.f27c)) {
                    return false;
                }
            }
            try {
                FileOutputStream a2 = a(this.b);
                if (a2 == null) {
                    return false;
                }
                e.a(this.f9851a, a2);
                a2.close();
                this.f27c.delete();
                return true;
            } catch (Exception unused) {
                if (this.b.exists()) {
                    this.b.delete();
                }
                return false;
            }
        }

        @Override // com.ta.utdid2.b.a.b
        public boolean b() {
            return this.b != null && new File(this.b.getAbsolutePath()).exists();
        }

        public boolean d() {
            boolean z;
            synchronized (this) {
                z = this.j;
            }
            return z;
        }

        @Override // com.ta.utdid2.b.a.b
        public Map<String, ?> getAll() {
            HashMap hashMap;
            synchronized (this) {
                hashMap = new HashMap(this.f9851a);
            }
            return hashMap;
        }

        @Override // com.ta.utdid2.b.a.b
        public long getLong(String str, long j) {
            synchronized (this) {
                try {
                    Long l = (Long) this.f9851a.get(str);
                    if (l != null) {
                        j = l.longValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return j;
        }

        @Override // com.ta.utdid2.b.a.b
        public String getString(String str, String str2) {
            synchronized (this) {
                String str3 = (String) this.f9851a.get(str);
                if (str3 != null) {
                    str2 = str3;
                }
            }
            return str2;
        }

        /* renamed from: com.ta.utdid2.b.a.d$a$a, reason: collision with other inner class name */
        public final class C1030a implements b.a {
            private final Map<String, Object> b = new HashMap();
            private boolean k = false;

            public C1030a() {
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, String str2) {
                synchronized (this) {
                    this.b.put(str, str2);
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a b() {
                synchronized (this) {
                    this.k = true;
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<b.InterfaceC1029b> hashSet;
                boolean e;
                synchronized (d.b) {
                    try {
                        z = a.this.f25a.size() > 0;
                        if (z) {
                            arrayList = new ArrayList();
                            hashSet = new HashSet(a.this.f25a.keySet());
                        } else {
                            arrayList = null;
                            hashSet = null;
                        }
                        synchronized (this) {
                            try {
                                if (this.k) {
                                    a.this.f9851a.clear();
                                    this.k = false;
                                }
                                for (Map.Entry<String, Object> entry : this.b.entrySet()) {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    if (value == this) {
                                        a.this.f9851a.remove(key);
                                    } else {
                                        a.this.f9851a.put(key, value);
                                    }
                                    if (z) {
                                        arrayList.add(key);
                                    }
                                }
                                this.b.clear();
                            } finally {
                            }
                        }
                        e = a.this.e();
                        if (e) {
                            a.this.a(true);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (b.InterfaceC1029b interfaceC1029b : hashSet) {
                            if (interfaceC1029b != null) {
                                interfaceC1029b.a(a.this, str);
                            }
                        }
                    }
                }
                return e;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, int i) {
                synchronized (this) {
                    this.b.put(str, Integer.valueOf(i));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, long j) {
                synchronized (this) {
                    this.b.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, float f) {
                synchronized (this) {
                    this.b.put(str, Float.valueOf(f));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, boolean z) {
                synchronized (this) {
                    this.b.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str) {
                synchronized (this) {
                    this.b.put(str, this);
                }
                return this;
            }
        }

        public void a(boolean z) {
            synchronized (this) {
                this.j = z;
            }
        }

        public void a(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f9851a = map;
                }
            }
        }

        @Override // com.ta.utdid2.b.a.b
        public b.a a() {
            return new C1030a();
        }

        private FileOutputStream a(File file) {
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException unused) {
                if (!file.getParentFile().mkdir()) {
                    return null;
                }
                try {
                    return new FileOutputStream(file);
                } catch (FileNotFoundException unused2) {
                    return null;
                }
            }
        }
    }

    public d(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.f9850a = new File(str);
    }

    private File a(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    private File b(String str) {
        return a(a(), str + ".xml");
    }

    private File a() {
        File file;
        synchronized (this.f23a) {
            file = this.f9850a;
        }
        return file;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f A[Catch: all -> 0x0061, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0061, blocks: (B:65:0x005e, B:38:0x008f), top: B:18:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ta.utdid2.b.a.b a(java.lang.String r6, int r7) {
        /*
            r5 = this;
            java.io.File r6 = r5.b(r6)
            java.lang.Object r0 = com.ta.utdid2.b.a.d.b
            monitor-enter(r0)
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r1 = r5.f24a     // Catch: java.lang.Throwable -> L19
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> L19
            com.ta.utdid2.b.a.d$a r1 = (com.ta.utdid2.b.a.d.a) r1     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L1c
            boolean r2 = r1.d()     // Catch: java.lang.Throwable -> L19
            if (r2 != 0) goto L1c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return r1
        L19:
            r6 = move-exception
            goto Lb7
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            java.io.File r0 = a(r6)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L2d
            r6.delete()
            r0.renameTo(r6)
        L2d:
            boolean r0 = r6.exists()
            r2 = 0
            if (r0 == 0) goto L93
            boolean r0 = r6.canRead()
            if (r0 == 0) goto L93
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L58 org.xmlpull.v1.XmlPullParserException -> L5a
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L58 org.xmlpull.v1.XmlPullParserException -> L5a
            java.util.HashMap r2 = com.ta.utdid2.b.a.e.a(r0)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e org.xmlpull.v1.XmlPullParserException -> L52
            r0.close()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e org.xmlpull.v1.XmlPullParserException -> L52
            r0.close()     // Catch: java.lang.Throwable -> L93
            goto L93
        L4b:
            r6 = move-exception
            r2 = r0
            goto L81
        L4e:
            r4 = r2
            r2 = r0
            r0 = r4
            goto L5c
        L52:
            r4 = r2
            r2 = r0
            r0 = r4
            goto L63
        L56:
            r6 = move-exception
            goto L81
        L58:
            r0 = r2
            goto L5c
        L5a:
            r0 = r2
            goto L63
        L5c:
            if (r2 == 0) goto L61
            r2.close()     // Catch: java.lang.Throwable -> L61
        L61:
            r2 = r0
            goto L93
        L63:
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L87
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L87
            int r2 = r3.available()     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L78
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L78
            r3.read(r2)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L78
            r3.close()     // Catch: java.lang.Throwable -> L8d
            goto L8d
        L75:
            r6 = move-exception
            r2 = r3
            goto L7b
        L78:
            r2 = r3
            goto L87
        L7a:
            r6 = move-exception
        L7b:
            if (r2 == 0) goto L80
            r2.close()     // Catch: java.lang.Throwable -> L80
        L80:
            throw r6     // Catch: java.lang.Throwable -> L56
        L81:
            if (r2 == 0) goto L86
            r2.close()     // Catch: java.lang.Throwable -> L86
        L86:
            throw r6
        L87:
            if (r2 == 0) goto L8c
            r2.close()     // Catch: java.lang.Throwable -> L8c
        L8c:
            r3 = r2
        L8d:
            if (r3 == 0) goto L61
            r3.close()     // Catch: java.lang.Throwable -> L61
            goto L61
        L93:
            java.lang.Object r3 = com.ta.utdid2.b.a.d.b
            monitor-enter(r3)
            if (r1 == 0) goto L9e
            r1.a(r2)     // Catch: java.lang.Throwable -> L9c
            goto Lb3
        L9c:
            r6 = move-exception
            goto Lb5
        L9e:
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r0 = r5.f24a     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Throwable -> L9c
            r1 = r0
            com.ta.utdid2.b.a.d$a r1 = (com.ta.utdid2.b.a.d.a) r1     // Catch: java.lang.Throwable -> L9c
            if (r1 != 0) goto Lb3
            com.ta.utdid2.b.a.d$a r1 = new com.ta.utdid2.b.a.d$a     // Catch: java.lang.Throwable -> L9c
            r1.<init>(r6, r7, r2)     // Catch: java.lang.Throwable -> L9c
            java.util.HashMap<java.io.File, com.ta.utdid2.b.a.d$a> r7 = r5.f24a     // Catch: java.lang.Throwable -> L9c
            r7.put(r6, r1)     // Catch: java.lang.Throwable -> L9c
        Lb3:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L9c
            return r1
        Lb5:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L9c
            throw r6
        Lb7:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.d.a(java.lang.String, int):com.ta.utdid2.b.a.b");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File a(File file) {
        return new File(file.getPath() + ".bak");
    }
}
