package com.autonavi.aps.amapapi.restruct;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.mk;
import com.amap.api.col.p0003nsl.rr;
import com.amap.api.col.p0003nsl.ru;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class g {
    private File b;
    private Handler d;
    private String e;
    private boolean f;

    /* renamed from: a, reason: collision with root package name */
    private LinkedList<f> f3476a = new LinkedList<>();
    private boolean c = false;
    private Runnable g = new Runnable() { // from class: com.autonavi.aps.amapapi.restruct.g.1
        @Override // java.lang.Runnable
        public final void run() {
            if (g.this.c) {
                return;
            }
            if (g.this.f) {
                g.this.b();
                g.d(g.this);
            }
            if (g.this.d != null) {
                g.this.d.postDelayed(g.this.g, 60000L);
            }
        }
    };

    public g(Context context, Handler handler) {
        this.e = null;
        this.d = handler;
        String path = context.getFilesDir().getPath();
        if (this.e == null) {
            this.e = com.autonavi.aps.amapapi.utils.j.l(context);
        }
        try {
            this.b = new File(path, "hisloc");
        } catch (Throwable th) {
            ru.a(th);
        }
        a();
        Handler handler2 = this.d;
        if (handler2 != null) {
            handler2.removeCallbacks(this.g);
            this.d.postDelayed(this.g, 60000L);
        }
    }

    public static /* synthetic */ boolean d(g gVar) {
        gVar.f = false;
        return false;
    }

    public final void a(boolean z) {
        if (!z) {
            this.g.run();
        }
        Handler handler = this.d;
        if (handler != null) {
            handler.removeCallbacks(this.g);
        }
        this.c = true;
    }

    public final void b(f fVar) {
        a(fVar, 12);
    }

    public final void c(f fVar) {
        if (this.f3476a.size() > 0) {
            int i = fVar.f3475a;
            if (i != 6 && i != 5) {
                if (this.f3476a.contains(fVar)) {
                    return;
                }
                if (this.f3476a.size() >= 10) {
                    this.f3476a.removeFirst();
                }
                this.f3476a.add(fVar);
                this.f = true;
                return;
            }
            f last = this.f3476a.getLast();
            if (last.c == fVar.c && last.b == fVar.b && last.e == fVar.e) {
                return;
            }
            if (this.f3476a.size() >= 10) {
                this.f3476a.removeFirst();
            }
            this.f3476a.add(fVar);
            this.f = true;
        }
    }

    private static boolean b(ArrayList<d> arrayList, ArrayList<rr> arrayList2) {
        return arrayList == null || arrayList.size() <= 0 || arrayList2 == null || arrayList2.size() <= 0 || (((long) arrayList.size()) < 4 && ((long) arrayList2.size()) < 20);
    }

    public final void a(f fVar) {
        a(fVar, 1);
    }

    private void a(f fVar, int i) {
        if (fVar == null) {
            return;
        }
        Iterator<f> it = this.f3476a.iterator();
        f fVar2 = null;
        int i2 = 0;
        f fVar3 = null;
        while (it.hasNext()) {
            f next = it.next();
            if (next.f3475a == i) {
                if (fVar3 == null) {
                    fVar3 = next;
                }
                i2++;
                fVar2 = next;
            }
        }
        if (fVar2 == null || fVar.d - fVar2.d >= SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US || com.autonavi.aps.amapapi.utils.j.a(new double[]{fVar.b, fVar.c, fVar2.b, fVar2.c}) >= 20.0f) {
            if (i2 >= 5) {
                this.f3476a.remove(fVar3);
            }
            if (this.f3476a.size() >= 10) {
                this.f3476a.removeFirst();
            }
            this.f3476a.add(fVar);
            this.f = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        StringBuilder sb = new StringBuilder();
        Iterator<f> it = this.f3476a.iterator();
        while (it.hasNext()) {
            try {
                sb.append(mk.b(com.autonavi.aps.amapapi.security.a.a(it.next().a().getBytes("UTF-8"), this.e)) + "\n");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        String sb2 = sb.toString();
        if (TextUtils.isEmpty(sb2)) {
            return;
        }
        com.autonavi.aps.amapapi.utils.j.a(this.b, sb2);
    }

    public final List<f> a(ArrayList<d> arrayList, ArrayList<rr> arrayList2) {
        if (!b(arrayList, arrayList2)) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList3 = new ArrayList();
        Iterator<f> it = this.f3476a.iterator();
        int i = 0;
        while (it.hasNext()) {
            f next = it.next();
            if (currentTimeMillis - next.d < 21600000000L) {
                arrayList3.add(next);
                i++;
            }
            if (i == 10) {
                break;
            }
        }
        return arrayList3;
    }

    private void a() {
        LinkedList<f> linkedList = this.f3476a;
        if (linkedList == null || linkedList.size() <= 0) {
            Iterator<String> it = com.autonavi.aps.amapapi.utils.j.a(this.b).iterator();
            while (it.hasNext()) {
                try {
                    String str = new String(com.autonavi.aps.amapapi.security.a.b(mk.b(it.next()), this.e), "UTF-8");
                    f fVar = new f();
                    fVar.a(new JSONObject(str));
                    this.f3476a.add(fVar);
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }
}
