package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.json.JSONException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class az {

    /* renamed from: a, reason: collision with root package name */
    public static String f2477a = "";
    public static boolean b = false;
    public static String d = "";
    private static volatile az k;
    public bd f;
    bf g;
    private Context i;
    private a l;
    private bi m;
    private bo n;
    private boolean j = true;
    List<ay> c = new Vector();
    private qc o = null;
    private qc p = null;
    private qc q = null;
    b e = null;
    bc h = null;
    private boolean r = true;

    public interface a {
        void a();

        void a(ay ayVar);

        void b(ay ayVar);

        void c(ay ayVar);
    }

    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                message.getData();
                Object obj = message.obj;
                if (obj instanceof ay) {
                    ay ayVar = (ay) obj;
                    ayVar.getCity();
                    ayVar.getcompleteCode();
                    ayVar.getState();
                    if (az.this.l != null) {
                        az.this.l.a(ayVar);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private az(Context context) {
        this.i = context;
    }

    public static /* synthetic */ boolean f(az azVar) {
        azVar.j = false;
        return false;
    }

    private void g() {
        try {
            bj a2 = this.n.a("000001");
            if (a2 != null) {
                this.n.c("000001");
                a2.c("100000");
                this.n.a(a2);
            }
        } catch (Throwable th) {
            nv.c(th, "OfflineDownloadManager", "changeBadCase");
        }
    }

    private void h() {
        if ("".equals(dy.c(this.i))) {
            return;
        }
        File file = new File(dy.c(this.i) + "offlinemapv4.png");
        String a2 = !file.exists() ? bw.a(this.i, "offlinemapv4.png") : bw.c(file);
        if (a2 != null) {
            try {
                h(a2);
            } catch (JSONException e) {
                if (file.exists()) {
                    file.delete();
                }
                nv.c(e, "MapDownloadManager", "paseJson io");
                e.printStackTrace();
            }
        }
    }

    private void i() {
        Iterator<bj> it = this.n.a().iterator();
        while (it.hasNext()) {
            bj next = it.next();
            if (next != null && next.c() != null && next.e().length() > 0) {
                int i = next.l;
                if (i != 4 && i != 7 && i >= 0) {
                    next.l = 3;
                }
                ay i2 = i(next.c());
                if (i2 != null) {
                    String d2 = next.d();
                    if (d2 == null || !b(d, d2)) {
                        i2.a(next.l);
                        i2.setCompleteCode(next.g());
                    } else {
                        i2.a(7);
                    }
                    if (next.d().length() > 0) {
                        i2.setVersion(next.d());
                    }
                    List<String> b2 = this.n.b(next.e());
                    StringBuffer stringBuffer = new StringBuffer();
                    Iterator<String> it2 = b2.iterator();
                    while (it2.hasNext()) {
                        stringBuffer.append(it2.next());
                        stringBuffer.append(";");
                    }
                    i2.a(stringBuffer.toString());
                    bd bdVar = this.f;
                    if (bdVar != null) {
                        bdVar.a(i2);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() throws AMapException {
        if (!dy.d(this.i)) {
            throw new AMapException(AMapException.ERROR_CONNECTION);
        }
    }

    private static void k() {
        k = null;
        b = true;
    }

    private void l() {
        synchronized (this) {
            this.l = null;
        }
    }

    public final void b() {
        i();
        a aVar = this.l;
        if (aVar != null) {
            try {
                aVar.a();
            } catch (Throwable th) {
                nv.c(th, "OfflineDownloadManager", "verifyCallBack");
            }
        }
    }

    public final void c() throws AMapException {
        if (this.f == null) {
            return;
        }
        bg bgVar = new bg(this.i, "");
        bgVar.a(this.i);
        List<OfflineMapProvince> c = bgVar.c();
        if (this.c != null) {
            this.f.a(c);
        }
        List<ay> list = this.c;
        if (list != null) {
            synchronized (list) {
                try {
                    Iterator<OfflineMapProvince> it = this.f.a().iterator();
                    while (it.hasNext()) {
                        Iterator<OfflineMapCity> it2 = it.next().getCityList().iterator();
                        while (it2.hasNext()) {
                            OfflineMapCity next = it2.next();
                            for (ay ayVar : this.c) {
                                if (next.getPinyin().equals(ayVar.getPinyin())) {
                                    String version = ayVar.getVersion();
                                    if (ayVar.getState() == 4 && d.length() > 0 && b(d, version)) {
                                        ayVar.j();
                                        ayVar.setUrl(next.getUrl());
                                        ayVar.s();
                                    } else {
                                        ayVar.setCity(next.getCity());
                                        ayVar.setUrl(next.getUrl());
                                        ayVar.s();
                                        ayVar.setAdcode(next.getAdcode());
                                        ayVar.setVersion(next.getVersion());
                                        ayVar.setSize(next.getSize());
                                        ayVar.setCode(next.getCode());
                                        ayVar.setJianpin(next.getJianpin());
                                        ayVar.setPinyin(next.getPinyin());
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void d() {
        synchronized (this.c) {
            try {
                for (ay ayVar : this.c) {
                    if (!ayVar.c().equals(ayVar.c) && !ayVar.c().equals(ayVar.b)) {
                    }
                    d(ayVar);
                    ayVar.g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        synchronized (this.c) {
            try {
                Iterator<ay> it = this.c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ay next = it.next();
                    if (next.c().equals(next.c)) {
                        next.g();
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        qc qcVar = this.o;
        if (qcVar != null) {
            qcVar.e();
        }
        qc qcVar2 = this.q;
        if (qcVar2 != null) {
            qcVar2.e();
            this.q = null;
        }
        bc bcVar = this.h;
        if (bcVar != null) {
            if (bcVar.isAlive()) {
                this.h.interrupt();
            }
            this.h = null;
        }
        b bVar = this.e;
        if (bVar != null) {
            bVar.removeCallbacksAndMessages(null);
            this.e = null;
        }
        bi biVar = this.m;
        if (biVar != null) {
            biVar.b();
            this.m = null;
        }
        bd bdVar = this.f;
        if (bdVar != null) {
            bdVar.g();
        }
        k();
        this.j = true;
        l();
    }

    private ay j(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        synchronized (this.c) {
            try {
                for (ay ayVar : this.c) {
                    if (str.equals(ayVar.getCode())) {
                        return ayVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void k(String str) {
        f2477a = str;
    }

    public static az a(Context context) {
        if (k == null) {
            synchronized (az.class) {
                try {
                    if (k == null && !b) {
                        k = new az(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(String str, String str2) {
        for (int i = 0; i < str2.length(); i++) {
            try {
                if (str.charAt(i) > str2.charAt(i)) {
                    return true;
                }
                if (str.charAt(i) < str2.charAt(i)) {
                    return false;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public final void e(String str) throws AMapException {
        ay i = i(str);
        if (str != null && str.length() > 0 && i != null) {
            f(i);
            return;
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }

    public final String g(String str) {
        ay i;
        if (str == null || (i = i(str)) == null) {
            return "";
        }
        return i.getAdcode();
    }

    public final boolean b(String str) {
        return i(str) != null;
    }

    public final void d(String str) {
        ay i = i(str);
        if (i != null) {
            i.f();
        }
    }

    public final void b(ay ayVar) {
        try {
            bi biVar = this.m;
            if (biVar != null) {
                biVar.a(ayVar, this.i);
            }
        } catch (me e) {
            e.printStackTrace();
        }
    }

    private void h(String str) throws JSONException {
        bd bdVar;
        List<OfflineMapProvince> a2 = bw.a(str, this.i.getApplicationContext());
        if (a2 == null || a2.size() == 0 || (bdVar = this.f) == null) {
            return;
        }
        bdVar.a(a2);
    }

    public final void a() {
        this.n = bo.a(this.i.getApplicationContext());
        g();
        this.e = new b(this.i.getMainLooper());
        this.f = new bd(this.i);
        this.m = bi.a();
        k(dy.c(this.i));
        try {
            h();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        synchronized (this.c) {
            try {
                Iterator<OfflineMapProvince> it = this.f.a().iterator();
                while (it.hasNext()) {
                    Iterator<OfflineMapCity> it2 = it.next().getCityList().iterator();
                    while (it2.hasNext()) {
                        OfflineMapCity next = it2.next();
                        if (next != null) {
                            this.c.add(new ay(this.i, next));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        bc bcVar = new bc(this.i);
        this.h = bcVar;
        bcVar.start();
    }

    public final void d(ay ayVar) {
        bi biVar = this.m;
        if (biVar != null) {
            biVar.a(ayVar);
        }
    }

    public final void e(ay ayVar) {
        bi biVar = this.m;
        if (biVar != null) {
            biVar.b(ayVar);
        }
    }

    public final void f(String str) throws AMapException {
        ay j = j(str);
        if (j != null) {
            f(j);
            return;
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ay i(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        synchronized (this.c) {
            try {
                for (ay ayVar : this.c) {
                    if (!str.equals(ayVar.getCity()) && !str.equals(ayVar.getPinyin())) {
                    }
                    return ayVar;
                }
                return null;
            } finally {
            }
        }
    }

    private void f(final ay ayVar) throws AMapException {
        j();
        if (ayVar != null) {
            if (this.q == null) {
                this.q = dx.a("AMapOfflineDownload");
            }
            try {
                this.q.b(new qd() { // from class: com.amap.api.col.3nsl.az.3
                    @Override // com.amap.api.col.p0003nsl.qd
                    public final void runTask() {
                        try {
                            if (az.this.j) {
                                az.this.j();
                                ba c = new bb(az.this.i, az.d).c();
                                if (c != null) {
                                    az.f(az.this);
                                    if (c.a()) {
                                        az.this.c();
                                    }
                                }
                            }
                            ayVar.setVersion(az.d);
                            ayVar.f();
                        } catch (AMapException e) {
                            e.printStackTrace();
                        } catch (Throwable th) {
                            nv.c(th, "OfflineDownloadManager", "startDownloadRunnable");
                        }
                    }
                });
                return;
            } catch (Throwable th) {
                nv.c(th, "startDownload", "downloadExcecRunnable");
                return;
            }
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }

    public final void a(final String str) {
        try {
            if (str == null) {
                a aVar = this.l;
                if (aVar != null) {
                    aVar.b(null);
                    return;
                }
                return;
            }
            if (this.o == null) {
                this.o = dx.a("AMapOfflineCheckUpdate");
            }
            this.o.b(new qd() { // from class: com.amap.api.col.3nsl.az.1
                @Override // com.amap.api.col.p0003nsl.qd
                public final void runTask() {
                    ay i = az.this.i(str);
                    if (i != null) {
                        try {
                            if (!i.c().equals(i.c) && !i.c().equals(i.e)) {
                                String pinyin = i.getPinyin();
                                if (pinyin.length() > 0) {
                                    String d2 = az.this.n.d(pinyin);
                                    if (d2 == null) {
                                        d2 = i.getVersion();
                                    }
                                    if (az.d.length() > 0 && d2 != null && az.b(az.d, d2)) {
                                        i.j();
                                    }
                                }
                            }
                            if (az.this.l != null) {
                                synchronized (az.this) {
                                    try {
                                        az.this.l.b(i);
                                    } finally {
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (Exception unused) {
                            if (az.this.l != null) {
                                synchronized (az.this) {
                                    try {
                                        az.this.l.b(i);
                                    } finally {
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        } catch (Throwable th) {
                            if (az.this.l != null) {
                                synchronized (az.this) {
                                    try {
                                        az.this.l.b(i);
                                    } finally {
                                        throw th;
                                    }
                                }
                            }
                            throw th;
                        }
                    }
                    az.this.j();
                    ba c = new bb(az.this.i, az.d).c();
                    if (az.this.l != null) {
                        if (c == null) {
                            if (az.this.l != null) {
                                synchronized (az.this) {
                                    try {
                                        az.this.l.b(i);
                                    } finally {
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        if (c.a()) {
                            az.this.c();
                        }
                    }
                    if (az.this.l != null) {
                        synchronized (az.this) {
                            try {
                                az.this.l.b(i);
                            } finally {
                            }
                        }
                    }
                }
            });
        } catch (Throwable th) {
            nv.c(th, "OfflineDownloadManager", "checkUpdate");
        }
    }

    public final void c(String str) {
        ay i = i(str);
        if (i == null) {
            a aVar = this.l;
            if (aVar != null) {
                try {
                    aVar.c(i);
                    return;
                } catch (Throwable th) {
                    nv.c(th, "OfflineDownloadManager", "remove");
                    return;
                }
            }
            return;
        }
        d(i);
        a(i, true);
    }

    public final void a(ay ayVar) {
        a(ayVar, false);
    }

    public final void c(ay ayVar) {
        bd bdVar = this.f;
        if (bdVar != null) {
            bdVar.a(ayVar);
        }
        b bVar = this.e;
        if (bVar != null) {
            Message obtainMessage = bVar.obtainMessage();
            obtainMessage.obj = ayVar;
            this.e.sendMessage(obtainMessage);
        }
    }

    private void a(final ay ayVar, final boolean z) {
        if (this.g == null) {
            this.g = new bf(this.i);
        }
        if (this.p == null) {
            this.p = dx.a("AMapOfflineRemove");
        }
        try {
            this.p.b(new qd() { // from class: com.amap.api.col.3nsl.az.2
                @Override // com.amap.api.col.p0003nsl.qd
                public final void runTask() {
                    try {
                        if (ayVar.c().equals(ayVar.f2474a)) {
                            if (az.this.l != null) {
                                az.this.l.c(ayVar);
                                return;
                            }
                            return;
                        }
                        if (ayVar.getState() != 7 && ayVar.getState() != -1) {
                            az.this.g.a(ayVar);
                            if (az.this.l != null) {
                                az.this.l.c(ayVar);
                                return;
                            }
                            return;
                        }
                        az.this.g.a(ayVar);
                        if (!z || az.this.l == null) {
                            return;
                        }
                        az.this.l.c(ayVar);
                    } catch (Throwable th) {
                        nv.c(th, "requestDelete", "removeExcecRunnable");
                    }
                }
            });
        } catch (Throwable th) {
            nv.c(th, "requestDelete", "removeExcecRunnable");
        }
    }

    public final void a(a aVar) {
        this.l = aVar;
    }
}
