package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.fk;
import com.amap.api.navi.model.search.Tip;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class fm {

    /* renamed from: a, reason: collision with root package name */
    private Context f2620a;
    private fk.a b;
    private fl c;

    public fm(Context context, fl flVar) {
        this.f2620a = context.getApplicationContext();
        this.c = flVar;
    }

    public final void a(fk.a aVar) {
        this.b = aVar;
    }

    public final void a() {
        qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.fm.1
            @Override // com.amap.api.col.p0003nsl.qd
            public final void runTask() {
                try {
                    Message obtainMessage = gy.a().obtainMessage();
                    obtainMessage.what = 51;
                    obtainMessage.obj = fm.this.b;
                    try {
                        try {
                            Bundle bundle = new Bundle();
                            fm fmVar = fm.this;
                            bundle.putParcelableArrayList("result", fmVar.a(fmVar.c));
                            obtainMessage.setData(bundle);
                            obtainMessage.arg1 = 1000;
                        } catch (fi e) {
                            obtainMessage.arg1 = e.b();
                        }
                    } finally {
                        gy.a().sendMessage(obtainMessage);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<Tip> a(fl flVar) throws fi {
        if (flVar != null && !TextUtils.isEmpty(flVar.a())) {
            return new fu(this.f2620a, flVar).d();
        }
        throw new fi("无效的参数 - IllegalArgumentException");
    }
}
