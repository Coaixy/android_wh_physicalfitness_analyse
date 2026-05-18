package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class pk {

    /* renamed from: a, reason: collision with root package name */
    static boolean f3093a = false;
    static int b = 20;
    private static int c = 20;
    private static WeakReference<pe> d;
    private static int e;

    public static synchronized void a(boolean z, int i) {
        synchronized (pk.class) {
            f3093a = z;
            e = Math.max(0, i);
        }
    }

    public static synchronized void b(List<pj> list, Context context) {
        synchronized (pk.class) {
            try {
                List<pj> b2 = ow.b();
                if (b2 != null && b2.size() > 0) {
                    list.addAll(b2);
                }
            } catch (Throwable unused) {
            }
            a(list, context);
        }
    }

    public static class a extends qd {

        /* renamed from: a, reason: collision with root package name */
        static int f3094a = 1;
        static int b = 2;
        static int c = 3;
        private Context d;
        private pj e;
        private int g;
        private List<pj> h;

        public a(Context context, int i) {
            this.d = context;
            this.g = i;
        }

        @Override // com.amap.api.col.p0003nsl.qd
        public final void runTask() {
            pj pjVar;
            Throwable th;
            int i = this.g;
            if (i == 1) {
                try {
                    if (this.d != null && this.e != null) {
                        synchronized (pk.class) {
                            try {
                                Context context = this.d;
                                if (context != null && (pjVar = this.e) != null) {
                                    pk.a(context, pjVar.a());
                                    return;
                                }
                                return;
                            } finally {
                            }
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    nv.c(th2, "stm", CommonNetImpl.AS);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    try {
                        if (this.d == null) {
                            return;
                        }
                        pe a2 = pl.a(pk.d);
                        pl.a(this.d, a2, nt.h, 1000, 307200, "2");
                        if (a2.g == null) {
                            a2.g = new pm(new pq(this.d, new pn(new pr(new pt()))));
                        }
                        a2.h = 3600000;
                        if (TextUtils.isEmpty(a2.i)) {
                            a2.i = "cKey";
                        }
                        if (a2.f == null) {
                            Context context2 = this.d;
                            a2.f = new px(context2, a2.h, a2.i, new pu(a2.f3086a, new pv(context2, pk.f3093a, pk.c * 1024, pk.b * 1024, "staticUpdate", pk.e * 1024)));
                        }
                        pf.a(a2);
                        return;
                    } catch (Throwable th3) {
                        nv.c(th3, "stm", "usd");
                        return;
                    }
                }
                return;
            }
            try {
                synchronized (pk.class) {
                    if (this.h != null && this.d != null) {
                        byte[] bArr = new byte[0];
                        ByteArrayOutputStream byteArrayOutputStream = null;
                        try {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                for (pj pjVar2 : this.h) {
                                    if (pjVar2 != null) {
                                        byteArrayOutputStream2.write(pjVar2.a());
                                    }
                                }
                                bArr = byteArrayOutputStream2.toByteArray();
                                try {
                                    byteArrayOutputStream2.close();
                                } catch (Throwable th4) {
                                    th = th4;
                                    th.printStackTrace();
                                    pk.a(this.d, bArr);
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                try {
                                    nv.c(th, "stm", "aStB");
                                    if (byteArrayOutputStream != null) {
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (Throwable th6) {
                                            th = th6;
                                            th.printStackTrace();
                                            pk.a(this.d, bArr);
                                        }
                                    }
                                    pk.a(this.d, bArr);
                                } finally {
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                        pk.a(this.d, bArr);
                    }
                }
            } catch (Throwable th8) {
                nv.c(th8, "stm", "apb");
            }
        }

        public a(Context context, int i, List<pj> list) {
            this(context, i);
            this.h = list;
        }

        public a(Context context, int i, pj pjVar) {
            this(context, i);
            this.e = pjVar;
        }
    }

    public static synchronized void a(pj pjVar, Context context) {
        synchronized (pk.class) {
            qc.a().b(new a(context, a.f3094a, pjVar));
        }
    }

    public static synchronized void a(List<pj> list, Context context) {
        synchronized (pk.class) {
            if (list != null) {
                try {
                    if (list.size() != 0) {
                        qc.a().b(new a(context, a.b, list));
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void a(Context context) {
        qc.a().b(new a(context, a.c));
    }

    public static /* synthetic */ void a(Context context, byte[] bArr) throws IOException {
        pe a2 = pl.a(d);
        pl.a(context, a2, nt.h, 1000, 307200, "2");
        if (a2.e == null) {
            a2.e = new oj();
        }
        try {
            pf.a(Integer.toString(new Random().nextInt(100)) + Long.toString(System.nanoTime()), bArr, a2);
        } catch (Throwable th) {
            nv.c(th, "stm", "wts");
        }
    }
}
