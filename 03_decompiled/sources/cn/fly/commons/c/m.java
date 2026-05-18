package cn.fly.commons.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.Signature;
import android.os.IBinder;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.c.h;
import cn.fly.tools.utils.DH;
import java.security.MessageDigest;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class m extends h {
    protected String c;
    private String d;

    public m(Context context) {
        super(context);
        this.c = cn.fly.commons.m.a("025e=fmfhfnCjhJgeJkfl8fnfm[lhg)fkfefnggijOlhgAgghn");
    }

    @Override // cn.fly.commons.c.h
    public Intent a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(cn.fly.commons.m.a("017e4fmfhfnRjhHge1kfl5fnfm2lhgOfkfe"), cn.fly.commons.m.a("033e)fmfhfnYjhEgeTkflUfnfmZlhgDfkfefnggfe(hgkIfkghgegnPh+flfffk!eh")));
        intent.setAction(cn.fly.commons.m.a("040fek5fkfm7g+fnEeLfmfhfnJjh.geQkfl=fnfm]lhg*fkfefnijinikgifjgghnfjgnikilimgggfik"));
        return intent;
    }

    @Override // cn.fly.commons.c.h
    public h.b a(IBinder iBinder) {
        h.b bVar = new h.b();
        bVar.f1214a = a(iBinder, cn.fly.commons.m.a("0041ijgmgghn"));
        return bVar;
    }

    private final String a(IBinder iBinder, String str) {
        if (TextUtils.isEmpty(this.d)) {
            try {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                DH.requester(FlySDK.getContext()).getMpfo(this.b, 64).request(new DH.DHResponder() { // from class: cn.fly.commons.c.m.1
                    @Override // cn.fly.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) {
                        if (dHResponse.getMpfo(new int[0]) != null) {
                            linkedBlockingQueue.offer(dHResponse.getMpfo(new int[0]));
                        } else {
                            linkedBlockingQueue.offer(Boolean.FALSE);
                        }
                    }
                });
                Object poll = linkedBlockingQueue.poll(300L, TimeUnit.MILLISECONDS);
                Signature[] b = !(poll instanceof Boolean) ? cn.fly.tools.c.b(poll, this.b) : null;
                if (b != null && b.length > 0) {
                    byte[] byteArray = b[0].toByteArray();
                    MessageDigest messageDigest = MessageDigest.getInstance(cn.fly.commons.m.a("004*gnhmhfjh"));
                    if (messageDigest != null) {
                        byte[] digest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b2 : digest) {
                            sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
                        }
                        this.d = sb.toString();
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return a(str, iBinder, this.c, 1, this.b, this.d, str);
    }
}
