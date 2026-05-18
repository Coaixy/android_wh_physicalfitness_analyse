package com.huawei.hms.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.ads.ji;
import com.huawei.openalliance.ad.beans.metadata.ImageInfo;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.inter.HiAd;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.inter.data.MaterialClickInfo;
import com.huawei.openalliance.ad.inter.data.VideoInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jn {
    private static final String Code = "TemplateActionProcessor";
    private static jn I;
    private static final byte[] V = new byte[0];
    private String B = null;
    private String C = null;
    private WeakReference<Context> S;
    private Context Z;

    private jn(Context context) {
        this.Z = context.getApplicationContext();
    }

    public static jn Code(Context context) {
        return V(context);
    }

    private static jn V(Context context) {
        jn jnVar;
        synchronized (V) {
            try {
                if (I == null) {
                    I = new jn(context);
                }
                if (context instanceof Activity) {
                    I.S = new WeakReference<>(context);
                }
                jnVar = I;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jnVar;
    }

    public void I(AdContentData adContentData, Bundle bundle) {
        int i = -1;
        try {
            i = bundle.getInt(br.f.m);
            if (!bundle.getBoolean(br.f.w, true)) {
                ks.Code(this.Z, adContentData, new HashMap(0)).Code();
            }
        } catch (Throwable th) {
            fh.V(Code, "get errCode err: %s", th.getClass().getSimpleName());
        }
        Code(adContentData, i);
    }

    private void Code(Context context, AdContentData adContentData, String str) {
        ji.a aVar = new ji.a();
        aVar.Code((Long) null).Code((Integer) null).V((Integer) 14).I(com.huawei.openalliance.ad.utils.b.Code(context)).Code(str).B(String.format("%s,%s", 0, 0));
        jk.Code(this.Z, adContentData, aVar.Code());
    }

    public void V(AdContentData adContentData) {
        if (HiAd.getInstance(this.Z).getExtensionActionListener() == null || adContentData == null) {
            if (adContentData != null || HiAd.getInstance(this.Z).getExtensionActionListener() == null) {
                return;
            }
            HiAd.getInstance(this.Z).getExtensionActionListener().V(null);
            return;
        }
        String str = this.B;
        if (str == null || !str.equals(adContentData.aa())) {
            fh.V(Code, "onDismiss");
            this.B = adContentData.aa();
            HiAd.getInstance(this.Z).getExtensionActionListener().V(adContentData.aa());
        }
    }

    public void Code(AdContentData adContentData) {
        fh.V(Code, "onPrepare");
        if (HiAd.getInstance(this.Z).getExtensionActionListener() == null || adContentData == null) {
            return;
        }
        HiAd.getInstance(this.Z).getExtensionActionListener().Code(adContentData.aa());
    }

    public void V(AdContentData adContentData, Bundle bundle) {
        try {
            fh.V(Code, "onClose");
            jk.Code(this.Z, adContentData, bundle.getInt(br.f.e), bundle.getInt(br.f.f), com.huawei.openalliance.ad.constant.aj.f5766a);
            V(adContentData);
        } catch (Throwable th) {
            fh.I(Code, "onClose err: %s", th.getClass().getSimpleName());
        }
    }

    public void Code(AdContentData adContentData, int i) {
        if (HiAd.getInstance(this.Z).getExtensionActionListener() == null || adContentData == null) {
            return;
        }
        String str = this.C;
        if (str == null || !str.equals(adContentData.aa())) {
            fh.V(Code, "onFail");
            this.C = adContentData.aa();
            HiAd.getInstance(this.Z).getExtensionActionListener().Code(adContentData.aa(), i);
        }
    }

    public boolean V(Context context, AdContentData adContentData, Bundle bundle, String str) {
        fh.V(Code, "onEasterEggClick");
        return Code(context, adContentData, bundle, str, com.huawei.openalliance.ad.constant.s.c);
    }

    public void Code(AdContentData adContentData, Bundle bundle) {
        Context context;
        try {
            fh.V(Code, "onEnd");
            Long valueOf = Long.valueOf(bundle.getLong("startTime"));
            Long valueOf2 = Long.valueOf(bundle.getLong(br.f.h));
            Integer valueOf3 = Integer.valueOf(bundle.getInt(br.f.i));
            Integer valueOf4 = Integer.valueOf(bundle.getInt(br.f.j));
            if (bundle.getBoolean(br.f.x, false)) {
                HashMap hashMap = new HashMap();
                hashMap.put(com.huawei.openalliance.ad.constant.bf.r, bundle.getString(com.huawei.openalliance.ad.constant.bf.r));
                hashMap.put(com.huawei.openalliance.ad.constant.bf.q, String.valueOf(bundle.getInt(com.huawei.openalliance.ad.constant.bf.q)));
                hashMap.put(com.huawei.openalliance.ad.constant.bf.p, String.valueOf(10));
                hashMap.put(com.huawei.openalliance.ad.constant.bf.aP, bundle.getString(com.huawei.openalliance.ad.constant.bf.aP));
                hashMap.put(com.huawei.openalliance.ad.constant.bf.m, bundle.getString(com.huawei.openalliance.ad.constant.bf.m));
                hashMap.put(com.huawei.openalliance.ad.constant.bf.s, bundle.getString(com.huawei.openalliance.ad.constant.bf.s));
                hashMap.put(com.huawei.openalliance.ad.constant.bf.aO, bundle.getString(com.huawei.openalliance.ad.constant.bf.aO));
                VideoInfo videoInfo = (VideoInfo) com.huawei.openalliance.ad.utils.ad.V(bundle.getString(com.huawei.openalliance.ad.constant.bf.aO), VideoInfo.class, new Class[0]);
                if (videoInfo != null) {
                    videoInfo.I(Boolean.TRUE.toString());
                    videoInfo.Code(bundle.getInt(com.huawei.openalliance.ad.constant.bf.q));
                    videoInfo.Code(bundle.getString(com.huawei.openalliance.ad.constant.bf.r));
                }
                ImageInfo imageInfo = (ImageInfo) com.huawei.openalliance.ad.utils.ad.V(bundle.getString(com.huawei.openalliance.ad.constant.bf.aP), ImageInfo.class, new Class[0]);
                if (imageInfo != null) {
                    com.huawei.openalliance.ad.inter.data.ImageInfo imageInfo2 = new com.huawei.openalliance.ad.inter.data.ImageInfo(imageInfo);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(imageInfo2);
                    hashMap.put(com.huawei.openalliance.ad.constant.bf.aP, com.huawei.openalliance.ad.utils.ad.Code(arrayList));
                }
                hashMap.put(com.huawei.openalliance.ad.constant.bf.aO, com.huawei.openalliance.ad.utils.ad.Code(videoInfo));
                hashMap.put(com.huawei.openalliance.ad.constant.bf.aQ, bundle.getString(com.huawei.openalliance.ad.constant.bf.aQ));
                Context context2 = this.Z;
                WeakReference<Context> weakReference = this.S;
                if (weakReference != null && (context = weakReference.get()) != null) {
                    context2 = context;
                }
                ks.Code(context2, adContentData, hashMap).Code();
            }
            jk.Code(this.Z, adContentData, com.huawei.openalliance.ad.constant.aj.L, valueOf, valueOf2, valueOf3, valueOf4);
            V(adContentData);
        } catch (Throwable th) {
            fh.I(Code, "onEnd err: %s", th.getClass().getSimpleName());
        }
    }

    public void Code(AdContentData adContentData, String str) {
        fh.V(Code, "onShow");
        ji.a aVar = new ji.a();
        aVar.I(str);
        aVar.B(com.huawei.openalliance.ad.constant.x.dD);
        jk.Code(this.Z, adContentData, aVar.Code(), com.huawei.openalliance.ad.constant.aj.b);
        if (HiAd.getInstance(this.Z).getExtensionActionListener() == null || adContentData == null) {
            return;
        }
        HiAd.getInstance(this.Z).getExtensionActionListener().I(adContentData.aa());
    }

    public boolean Code(Context context, AdContentData adContentData, Bundle bundle, String str) {
        fh.V(Code, "onClick");
        return Code(context, adContentData, bundle, str, com.huawei.openalliance.ad.constant.s.B);
    }

    private boolean Code(Context context, AdContentData adContentData, Bundle bundle, String str, String str2) {
        try {
            int i = bundle.getInt(br.f.e);
            int i2 = bundle.getInt(br.f.f);
            int i3 = bundle.getInt(br.f.k);
            MaterialClickInfo materialClickInfo = (MaterialClickInfo) com.huawei.openalliance.ad.utils.ad.V(bundle.getString("click_info"), MaterialClickInfo.class, new Class[0]);
            kr Code2 = ks.Code(context, adContentData, new HashMap(0));
            if (materialClickInfo != null) {
                materialClickInfo.V(str2);
            }
            if (Code2.Code()) {
                if (str2.equals(com.huawei.openalliance.ad.constant.s.B)) {
                    Code(context, adContentData, (materialClickInfo == null || !com.huawei.openalliance.ad.utils.bc.L(materialClickInfo.I())) ? null : materialClickInfo.I());
                }
                jk.Code(this.Z, adContentData, i, i2, Code2.Z(), i3, materialClickInfo, str, (int[]) null);
                if (HiAd.getInstance(this.Z).getExtensionActionListener() == null) {
                    return true;
                }
                HiAd.getInstance(this.Z).getExtensionActionListener().Z(adContentData.aa());
                return true;
            }
        } catch (Throwable th) {
            fh.I(Code, "deal with click err: %s", th.getClass().getSimpleName());
        }
        return false;
    }
}
