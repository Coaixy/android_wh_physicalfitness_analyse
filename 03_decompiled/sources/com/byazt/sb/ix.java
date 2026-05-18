package com.byazt.sb;

import com.byazt.hd.ax;
import com.byazt.sb.st;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;

@com.byazt.od.st(st = {0, 1, 1435, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements com.byazt.mr.k {
    public st ix;
    public long st;

    public ix(File file, long j, ExecutorService executorService) {
        this.st = j;
        try {
            this.ix = st.st(file, 20210302, 1, j, executorService);
        } catch (IOException e) {
            ax.ix("LruCountDiskCache", e.toString());
        }
    }

    @Override // com.byazt.mr.st
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public boolean ix(String str) {
        try {
            try {
                st.l st = this.ix.st(str);
                boolean z = st != null;
                com.byazt.mo.ix.st(st);
                return z;
            } catch (IOException e) {
                ax.ix("LruCountDiskCache", e.getMessage());
                com.byazt.mo.ix.st(null);
                return false;
            }
        } catch (Throwable th) {
            com.byazt.mo.ix.st(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.Closeable, java.io.InputStream] */
    @Override // com.byazt.mr.st
    /* renamed from: ix, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] st(String str) {
        Closeable closeable;
        Closeable closeable2;
        ByteArrayOutputStream byteArrayOutputStream;
        Closeable closeable3;
        Closeable closeable4;
        st stVar = this.ix;
        Closeable closeable5 = null;
        if (stVar != null) {
            try {
                if (str != 0) {
                    try {
                        st.l st = stVar.st((String) str);
                        if (st == null) {
                            com.byazt.mo.ix.st(null);
                            com.byazt.mo.ix.st(null);
                            return null;
                        }
                        str = st.st(0);
                        if (str != 0) {
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int read = str.read(bArr);
                                        if (read == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, read);
                                    }
                                } catch (IOException e) {
                                    e = e;
                                    closeable3 = str;
                                    ax.ix("LruCountDiskCache", e.toString());
                                    closeable4 = closeable3;
                                    com.byazt.mo.ix.st(closeable4);
                                    com.byazt.mo.ix.st(byteArrayOutputStream);
                                    return null;
                                } catch (OutOfMemoryError e2) {
                                    e = e2;
                                    closeable2 = str;
                                    ax.ix("LruCountDiskCache", e.toString());
                                    closeable4 = closeable2;
                                    com.byazt.mo.ix.st(closeable4);
                                    com.byazt.mo.ix.st(byteArrayOutputStream);
                                    return null;
                                }
                            } catch (IOException e3) {
                                e = e3;
                                byteArrayOutputStream = null;
                                closeable3 = str;
                                ax.ix("LruCountDiskCache", e.toString());
                                closeable4 = closeable3;
                                com.byazt.mo.ix.st(closeable4);
                                com.byazt.mo.ix.st(byteArrayOutputStream);
                                return null;
                            } catch (OutOfMemoryError e4) {
                                e = e4;
                                byteArrayOutputStream = null;
                                closeable2 = str;
                                ax.ix("LruCountDiskCache", e.toString());
                                closeable4 = closeable2;
                                com.byazt.mo.ix.st(closeable4);
                                com.byazt.mo.ix.st(byteArrayOutputStream);
                                return null;
                            } catch (Throwable th) {
                                th = th;
                                closeable = null;
                                closeable5 = str;
                                com.byazt.mo.ix.st(closeable5);
                                com.byazt.mo.ix.st(closeable);
                                throw th;
                            }
                        } else {
                            byteArrayOutputStream = null;
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        com.byazt.mo.ix.st(str);
                        com.byazt.mo.ix.st(byteArrayOutputStream);
                        return byteArray;
                    } catch (IOException e5) {
                        e = e5;
                        closeable3 = null;
                        byteArrayOutputStream = null;
                    } catch (OutOfMemoryError e6) {
                        e = e6;
                        closeable2 = null;
                        byteArrayOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = null;
                        com.byazt.mo.ix.st(closeable5);
                        com.byazt.mo.ix.st(closeable);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.byazt.mr.k
    public InputStream st(String str) {
        st stVar = this.ix;
        if (stVar == null) {
            return null;
        }
        try {
            st.l st = stVar.st(str);
            if (st != null) {
                return st.st(0);
            }
        } catch (IOException e) {
            ax.ix("LruCountDiskCache", e.getMessage());
        }
        return null;
    }

    @Override // com.byazt.mr.st
    public boolean st(String str, byte[] bArr) {
        Closeable closeable;
        st.C0266st ix;
        st stVar = this.ix;
        if (stVar == null || bArr == null || str == null) {
            return false;
        }
        Closeable closeable2 = null;
        st.C0266st c0266st = null;
        try {
            try {
                ix = stVar.ix(str);
            } catch (IOException e) {
                e = e;
                closeable = null;
            }
            try {
                if (ix == null) {
                    ax.ix("LruCountDiskCache", "save " + str + " failed for edit null");
                    com.byazt.mo.ix.st(null);
                    return false;
                }
                OutputStream st = ix.st(0);
                if (st == st.l) {
                    ax.ix("LruCountDiskCache", "save " + str + " failed for null OutputStream");
                    com.byazt.mo.ix.st(st);
                    return false;
                }
                st.write(bArr);
                ix.st();
                this.ix.st();
                com.byazt.mo.ix.st(st);
                return true;
            } catch (IOException e2) {
                e = e2;
                closeable = null;
                c0266st = ix;
                try {
                    ax.ix("LruCountDiskCache", e.toString());
                    if (c0266st != null) {
                        try {
                            c0266st.ix();
                        } catch (IOException unused) {
                        }
                    }
                    com.byazt.mo.ix.st(closeable);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    closeable2 = closeable;
                    com.byazt.mo.ix.st(closeable2);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            com.byazt.mo.ix.st(closeable2);
            throw th;
        }
    }

    @Override // com.byazt.mr.st
    public void st(double d) {
        this.ix.st((long) (this.st * d));
    }
}
