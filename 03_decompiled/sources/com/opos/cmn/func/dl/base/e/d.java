package com.opos.cmn.func.dl.base.e;

import com.opos.cmn.func.dl.base.exception.DlException;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d implements a {

    /* renamed from: a, reason: collision with root package name */
    private File f7462a;
    private File b;
    private volatile int c = 0;

    public d(File file, File file2) {
        this.f7462a = file;
        this.b = file2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.opos.cmn.func.dl.base.e.a
    public final synchronized List<c> a() {
        ArrayList arrayList;
        FileInputStream fileInputStream;
        ArrayList arrayList2;
        arrayList = null;
        if (com.opos.cmn.an.e.b.a.a(this.f7462a) && com.opos.cmn.an.e.b.a.a(this.b)) {
            try {
                fileInputStream = new FileInputStream(this.f7462a);
                try {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(fileInputStream);
                        try {
                            try {
                                int readInt = dataInputStream.readInt();
                                arrayList2 = new ArrayList(readInt);
                                for (int i = 0; i < readInt; i++) {
                                    try {
                                        arrayList2.add(new c(i, dataInputStream.readLong(), dataInputStream.readLong(), dataInputStream.readLong()));
                                    } catch (Exception unused) {
                                        arrayList = dataInputStream;
                                        com.opos.cmn.an.f.a.c("ThreadStoreImpl", "read pos file error,delete pos file!");
                                        com.opos.cmn.an.e.b.a.e(this.b);
                                        com.opos.cmn.func.dl.base.i.a.a(arrayList, fileInputStream);
                                        arrayList = arrayList2;
                                        return arrayList;
                                    }
                                }
                                com.opos.cmn.func.dl.base.i.a.a(dataInputStream, fileInputStream);
                            } catch (Exception unused2) {
                                arrayList2 = null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            arrayList = dataInputStream;
                            com.opos.cmn.func.dl.base.i.a.a(arrayList, fileInputStream);
                            throw th;
                        }
                    } catch (Exception unused3) {
                        arrayList2 = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception unused4) {
                fileInputStream = null;
                arrayList2 = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.DataOutputStream] */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // com.opos.cmn.func.dl.base.e.a
    public final synchronized void a(List<c> list) {
        FileOutputStream fileOutputStream;
        ?? r6;
        int size;
        if (list != null) {
            if (list.size() > 0) {
                this.c++;
                if (this.c % 25 == 0) {
                    FileOutputStream fileOutputStream2 = null;
                    try {
                        size = list.size();
                        com.opos.cmn.func.dl.base.i.a.a(this.f7462a);
                        fileOutputStream = new FileOutputStream(this.f7462a);
                        try {
                            r6 = new DataOutputStream(fileOutputStream);
                        } catch (Exception e) {
                            e = e;
                            r6 = 0;
                        } catch (Throwable th) {
                            th = th;
                            com.opos.cmn.func.dl.base.i.a.a(fileOutputStream2, fileOutputStream);
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        r6 = 0;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                    }
                    try {
                        r6.writeInt(size);
                        for (int i = 0; i < size; i++) {
                            c cVar = list.get(i);
                            r6.writeLong(cVar.b);
                            r6.writeLong(cVar.d);
                            r6.writeLong(cVar.c);
                        }
                        com.opos.cmn.func.dl.base.i.a.a((Closeable[]) new Closeable[]{r6, fileOutputStream});
                    } catch (Exception e3) {
                        e = e3;
                        fileOutputStream2 = fileOutputStream;
                        r6 = r6;
                        try {
                            com.opos.cmn.an.f.a.c("ThreadStoreImpl", "saveThreadInfos ", e);
                            throw new DlException(1004, e);
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = fileOutputStream2;
                            fileOutputStream2 = r6;
                            com.opos.cmn.func.dl.base.i.a.a(fileOutputStream2, fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream2 = r6;
                        com.opos.cmn.func.dl.base.i.a.a(fileOutputStream2, fileOutputStream);
                        throw th;
                    }
                }
            }
        }
    }
}
