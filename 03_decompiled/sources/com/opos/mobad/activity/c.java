package com.opos.mobad.activity;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.huawei.openalliance.ad.constant.br;
import com.opos.mobad.d.a;
import com.opos.mobad.f.e;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.model.data.MaterialFileData;
import com.opos.mobad.ui.a.d;
import com.opos.mobad.ui.a.h;
import com.opos.mobad.ui.a.k;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class c extends h {

    /* renamed from: a, reason: collision with root package name */
    protected AdItemData f7924a;
    protected a b;

    public interface a {
        void a(Bitmap bitmap, String str);
    }

    public c(Context context, d dVar, FrameLayout frameLayout) {
        super(context, dVar, frameLayout, true);
        this.b = new a() { // from class: com.opos.mobad.activity.c.1
            @Override // com.opos.mobad.activity.c.a
            public void a(final Bitmap bitmap, final String str) {
                if (((com.opos.mobad.ui.a.a) c.this).m == null || bitmap == null || bitmap.isRecycled()) {
                    return;
                }
                ((com.opos.mobad.ui.a.a) c.this).H.post(new Runnable() { // from class: com.opos.mobad.activity.c.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.opos.mobad.ui.a.a) c.this).m == null || bitmap.isRecycled() || TextUtils.isEmpty(str) || !str.equals(((com.opos.mobad.ui.a.a) c.this).m.getTag())) {
                            return;
                        }
                        ((com.opos.mobad.ui.a.a) c.this).m.setImageBitmap(bitmap);
                    }
                });
            }
        };
    }

    public void b() {
        this.v = null;
    }

    @Override // com.opos.mobad.ui.a.a
    public void a() {
        l();
    }

    @Override // com.opos.mobad.ui.a.e
    public void b(View view, int[] iArr) {
        if (k.a() != null) {
            aa();
            k a2 = k.a();
            Context context = this.c;
            String str = this.B;
            AdItemData adItemData = this.f7924a;
            a2.a(context, str, adItemData != null ? adItemData.V() : com.opos.mobad.j.b.c.b(), this.o, this, this.F);
        }
    }

    @Override // com.opos.mobad.ui.a.e
    public void a(View view, int[] iArr) {
        com.opos.cmn.an.f.a.b("MediaCreative", "onErrorRetryClick " + k.a().c(this.B));
        if (com.opos.cmn.an.h.c.a.d(this.c)) {
            aa();
            if (k.a().c(this.B) == -1) {
                k a2 = k.a();
                Context context = this.c;
                String str = this.B;
                AdItemData adItemData = this.f7924a;
                a2.c(context, str, adItemData != null ? adItemData.V() : com.opos.mobad.j.b.c.b(), this.o, this, this.F);
                return;
            }
            k a3 = k.a();
            Context context2 = this.c;
            String str2 = this.B;
            AdItemData adItemData2 = this.f7924a;
            a3.a(context2, str2, adItemData2 != null ? adItemData2.V() : com.opos.mobad.j.b.c.b(), this.o, this, this.F);
        }
    }

    @Override // com.opos.mobad.ui.a.a
    public void a(View view, int[] iArr, int i) {
        if (i != 1 && i != 2) {
            if (i == 3 && k.a().c(this.B) == 2) {
                U();
                k.a().b(this.B);
                return;
            }
            return;
        }
        if (k.a().c(this.B) == -1 || k.a().c(this.B) == 0 || k.a().c(this.B) == 5) {
            N();
            k a2 = k.a();
            Context context = this.c;
            String str = this.B;
            AdItemData adItemData = this.f7924a;
            a2.a(context, str, adItemData != null ? adItemData.V() : com.opos.mobad.j.b.c.b(), this.o, this, this.F);
        } else {
            k.a().a(this.B, this.o);
        }
        V();
    }

    public void a(AdItemData adItemData, String str) {
        if (adItemData != null) {
            this.f7924a = adItemData;
            this.B = str;
            if (this.E != null) {
                b(!adItemData.I());
            }
            com.opos.cmn.an.f.a.b("MediaCreative", "mAdItemData:" + this.f7924a);
            MaterialData materialData = adItemData.i().get(0);
            if (materialData != null) {
                List<MaterialFileData> e = materialData.e();
                if (e != null && e.size() > 0 && e.get(0) != null) {
                    String a2 = e.get(0).a();
                    if (!TextUtils.isEmpty(a2) && (!a2.equals(this.m.getTag()) || this.n == null)) {
                        a(a2);
                    }
                }
                a(this.o, 4);
                if (!com.opos.cmn.an.h.c.a.d(this.c)) {
                    ah();
                    if (this.v != null) {
                        HashMap hashMap = new HashMap();
                        hashMap.put(br.f.m, String.valueOf(10403));
                        hashMap.put(FileDownloadModel.ERR_MSG, "no net,can't play video.");
                        this.v.a(hashMap);
                        return;
                    }
                    return;
                }
                if (!com.opos.cmn.an.h.c.a.e(this.c) && !materialData.U()) {
                    Z();
                    return;
                }
                Y();
                k a3 = k.a();
                Context context = this.c;
                AdItemData adItemData2 = this.f7924a;
                a3.b(context, str, adItemData2 != null ? adItemData2.V() : com.opos.mobad.j.b.c.b(), this.o, this, this.F);
            }
        }
    }

    @Override // com.opos.mobad.ui.a.h
    public void a(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.m.setTag(str);
        e.a().a(str, (String) null, com.opos.cmn.an.h.f.a.b(this.c), (com.opos.cmn.an.h.f.a.b(this.c) * 9) / 16, new a.InterfaceC0929a() { // from class: com.opos.mobad.activity.c.2
            @Override // com.opos.mobad.d.a.InterfaceC0929a
            public void a(int i, Bitmap bitmap) {
                ((com.opos.mobad.ui.a.a) c.this).n = bitmap;
                if (((com.opos.mobad.ui.a.a) c.this).n != null) {
                    c cVar = c.this;
                    cVar.b.a(((com.opos.mobad.ui.a.a) cVar).n, str);
                }
            }
        });
    }

    public void a(boolean z) {
        if (z) {
            try {
                if (com.opos.cmn.an.h.b.a.b(this.c) == 0) {
                    c(false);
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MediaCreative", "", (Throwable) e);
                return;
            }
        }
        c(true);
    }
}
