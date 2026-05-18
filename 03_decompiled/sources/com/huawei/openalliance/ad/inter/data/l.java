package com.huawei.openalliance.ad.inter.data;

import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.ads.AdvertiserInfo;
import com.huawei.hms.ads.DefaultTemplate;
import com.huawei.hms.ads.VideoConfiguration;
import com.huawei.hms.ads.co;
import com.huawei.hms.ads.fh;
import com.huawei.hms.ads.jg;
import com.huawei.hms.ads.ji;
import com.huawei.hms.ads.jk;
import com.huawei.hms.ads.kr;
import com.huawei.hms.ads.ks;
import com.huawei.hms.ads.ky;
import com.huawei.hms.ads.nativead.NativeAdConfiguration;
import com.huawei.hms.ads.w;
import com.huawei.openalliance.ad.beans.metadata.ContentExt;
import com.huawei.openalliance.ad.beans.metadata.ImpEX;
import com.huawei.openalliance.ad.beans.metadata.MetaData;
import com.huawei.openalliance.ad.beans.metadata.PromoteInfo;
import com.huawei.openalliance.ad.constant.bf;
import com.huawei.openalliance.ad.constant.v;
import com.huawei.openalliance.ad.inter.HiAd;
import com.huawei.openalliance.ad.inter.data.MaterialClickInfo;
import com.huawei.openalliance.ad.utils.ag;
import com.huawei.openalliance.ad.utils.bc;
import com.huawei.openalliance.ad.utils.z;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class l extends c implements g {
    private boolean B;
    private String C;
    private ImageInfo D;
    private List<ImageInfo> L;
    private String S;

    /* renamed from: a, reason: collision with root package name */
    private VideoInfo f5791a;
    private List<String> b;
    private List<String> c;
    private boolean d;
    private boolean e;
    private boolean f;
    private int g;
    private String h;
    private NativeAdConfiguration i;

    @com.huawei.openalliance.ad.annotations.d
    private long j;
    private String k;
    private Integer l;
    private String m;
    private String n;
    private transient VideoConfiguration q;
    private MaterialClickInfo r;

    public l(AdContentData adContentData) {
        super(adContentData);
        this.B = false;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = 0;
        this.l = Integer.valueOf(adContentData.aF());
        this.m = adContentData.aE();
    }

    private void F(Context context, Bundle bundle) {
        fh.V("INativeAd", "api adShow called.");
        jk.V(context, q(), new ji.a().Z(bc.Code(bundle)).Code(Long.valueOf(Math.min(System.currentTimeMillis() - this.j, x()))).Code(Integer.valueOf(y())).V((Integer) 7).Code(ky.Code(bundle)).B(ky.V(bundle)).I(com.huawei.openalliance.ad.utils.b.Code(context)).Code());
    }

    private void S(Context context, Bundle bundle) {
        fh.V("INativeAd", "api report adShowStart event.");
        jk.Code(context, q(), bc.Code(bundle));
    }

    @Override // com.huawei.openalliance.ad.inter.data.g
    public List<ImageInfo> B() {
        MetaData j_;
        if (this.L == null && (j_ = j_()) != null) {
            this.L = c.Code(j_.d());
        }
        return this.L;
    }

    @Override // com.huawei.openalliance.ad.inter.data.g
    public VideoInfo C() {
        AdContentData adContentData = this.I;
        if (adContentData == null || adContentData.t() == null) {
            return null;
        }
        if (this.f5791a == null) {
            VideoInfo videoInfo = new VideoInfo(this.I.t());
            this.f5791a = videoInfo;
            videoInfo.Code(this.I.H());
        }
        return this.f5791a;
    }

    public String Code() {
        MetaData j_;
        if (this.C == null && (j_ = j_()) != null) {
            this.C = bc.V(j_.Z());
        }
        return this.C;
    }

    public void I(boolean z) {
        this.e = z;
    }

    @Override // com.huawei.openalliance.ad.inter.data.g
    public List<String> L() {
        AdContentData adContentData;
        List<String> o;
        if (this.b == null && (adContentData = this.I) != null && (o = adContentData.o()) != null && o.size() > 0) {
            this.b = o;
        }
        return this.b;
    }

    public MaterialClickInfo V(Bundle bundle) {
        JSONObject V = bc.V(bundle);
        int optInt = V.optInt(bf.al, -111111);
        Integer valueOf = Integer.valueOf(optInt);
        int optInt2 = V.optInt(bf.am, -111111);
        Integer valueOf2 = Integer.valueOf(optInt2);
        String optString = V.optString(bf.an, "");
        Float Code = bc.Code(V.optString(bf.ar, "-111111"), Float.valueOf(-111111.0f));
        int optInt3 = V.optInt("upX", -111111);
        Integer valueOf3 = Integer.valueOf(optInt3);
        int optInt4 = V.optInt("upY", -111111);
        Integer valueOf4 = Integer.valueOf(optInt4);
        int optInt5 = V.optInt(bf.ao, -111111);
        Integer valueOf5 = Integer.valueOf(optInt5);
        long optLong = V.optLong(bf.aR);
        Long valueOf6 = Long.valueOf(optLong);
        long optLong2 = V.optLong(bf.aS);
        Long valueOf7 = Long.valueOf(optLong2);
        String optString2 = V.optString(bf.aT, "");
        if (optInt == -111111) {
            valueOf = null;
        }
        if (optInt2 == -111111) {
            valueOf2 = null;
        }
        if (!bc.L(optString)) {
            optString = null;
        }
        if (Code.floatValue() == -111111.0f) {
            Code = null;
        }
        if (optInt3 == -111111) {
            valueOf3 = null;
        }
        if (optInt4 == -111111) {
            valueOf4 = null;
        }
        if (optInt5 == -111111) {
            valueOf5 = null;
        }
        if (optLong == 0) {
            valueOf6 = null;
        }
        Long l = optLong2 == 0 ? null : valueOf7;
        if (bc.Code(optString2)) {
            optString2 = null;
        }
        return new MaterialClickInfo.a().Code(valueOf).V(valueOf2).V(optString).Code(Code).I(valueOf5).Z(valueOf3).B(valueOf4).V(valueOf6).Code(l).Z(optString2).Code();
    }

    @Override // com.huawei.openalliance.ad.inter.data.g
    public ImageInfo Z() {
        MetaData j_;
        List<com.huawei.openalliance.ad.beans.metadata.ImageInfo> S;
        if (this.D == null && (j_ = j_()) != null && (S = j_.S()) != null && !S.isEmpty()) {
            this.D = new ImageInfo(S.get(0));
        }
        return this.D;
    }

    @Override // com.huawei.openalliance.ad.inter.data.g
    public List<String> a() {
        AdContentData adContentData;
        if (this.c == null && (adContentData = this.I) != null) {
            List<String> W = adContentData.W();
            if (!ag.Code(W) && W.size() > 0) {
                this.c = W;
            }
        }
        return this.c;
    }

    public String aA() {
        AdContentData adContentData = this.I;
        if (adContentData != null) {
            return adContentData.ao();
        }
        return null;
    }

    public String aB() {
        return this.k;
    }

    public String aC() {
        return this.n;
    }

    public DefaultTemplate aD() {
        AdContentData adContentData = this.I;
        if (adContentData != null) {
            return adContentData.aV();
        }
        return null;
    }

    @Override // com.huawei.openalliance.ad.inter.data.c, com.huawei.openalliance.ad.inter.data.d
    public PromoteInfo ag() {
        AdContentData adContentData = this.I;
        if (adContentData != null) {
            return adContentData.z();
        }
        return null;
    }

    public VideoInfo ai() {
        return this.f5791a;
    }

    public boolean aj() {
        return this.d;
    }

    public boolean ak() {
        return this.e;
    }

    public boolean al() {
        return this.f;
    }

    public String am() {
        MetaData j_ = j_();
        return j_ != null ? j_.a() : "";
    }

    public String an() {
        return h();
    }

    public Double ao() {
        return null;
    }

    public String ap() {
        return null;
    }

    public String aq() {
        return null;
    }

    public Bundle ar() {
        return new Bundle();
    }

    public void as() {
    }

    public NativeAdConfiguration at() {
        return this.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.String> au() {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.openalliance.ad.inter.data.l.au():java.util.Map");
    }

    public String av() {
        AdContentData adContentData = this.I;
        if (adContentData != null) {
            return adContentData.aE();
        }
        return null;
    }

    public Integer ay() {
        return this.l;
    }

    public int az() {
        AdContentData adContentData = this.I;
        if (adContentData != null) {
            this.g = adContentData.J();
        }
        return this.g;
    }

    @Override // com.huawei.openalliance.ad.inter.data.g
    public boolean b_() {
        AdContentData adContentData = this.I;
        return adContentData != null && adContentData.al() == 1;
    }

    public boolean d_() {
        if (this.I != null) {
            return !ag.Code(r0.aL());
        }
        return false;
    }

    public VideoConfiguration f_() {
        return this.q;
    }

    public MaterialClickInfo g_() {
        return this.r;
    }

    @Override // com.huawei.openalliance.ad.inter.data.g
    public String h_() {
        MetaData j_ = j_();
        return j_ == null ? "" : j_.q();
    }

    public Map<String, String> p() {
        AdContentData adContentData = this.I;
        if (adContentData == null) {
            return null;
        }
        List<ImpEX> ay = adContentData.ay();
        List<ContentExt> az = this.I.az();
        HashMap hashMap = new HashMap();
        if (!ag.Code(az)) {
            for (ContentExt contentExt : az) {
                hashMap.put(contentExt.Code(), bc.V(contentExt.V()));
            }
        }
        if (!ag.Code(ay)) {
            for (ImpEX impEX : ay) {
                hashMap.put(impEX.Code(), bc.V(impEX.V()));
            }
        }
        return hashMap;
    }

    @Override // com.huawei.openalliance.ad.inter.data.g
    public List<FeedbackInfo> t() {
        AdContentData adContentData = this.I;
        if (adContentData != null) {
            return adContentData.aC();
        }
        return null;
    }

    @Override // com.huawei.openalliance.ad.inter.data.c
    public String u() {
        return this.h;
    }

    public List<AdvertiserInfo> w() {
        if (this.I == null || !d_()) {
            return null;
        }
        return this.I.aL();
    }

    public void B(String str) {
        this.h = str;
        AdContentData adContentData = this.I;
        if (adContentData != null) {
            adContentData.I(str);
        }
    }

    public void C(String str) {
        this.k = str;
    }

    public void Code(Context context, MaterialClickInfo materialClickInfo) {
        co.Code(context, this.I, materialClickInfo);
    }

    public boolean I(Context context, Bundle bundle) {
        if (context == null || !H()) {
            fh.V("INativeAd", "record click event failed.");
            return false;
        }
        Code(context, v.D, bundle);
        return true;
    }

    public void S(String str) {
        this.n = str;
    }

    public String V() {
        MetaData S;
        if (this.S == null && (S = this.I.S()) != null) {
            this.S = bc.V(S.B());
        }
        return this.S;
    }

    public void Z(boolean z) {
        this.f = z;
    }

    private boolean C(Context context, Bundle bundle) {
        if (context == null || !H()) {
            return false;
        }
        return B(context, bundle);
    }

    private void Code(Context context, String str, Bundle bundle) {
        fh.V("INativeAd", "api report click event.");
        MaterialClickInfo V = V(bundle);
        if (V.L() == null && V.D() == null) {
            V.B((Integer) 1);
        }
        jk.Code(context, q(), bc.Code(bundle), 0, 0, str, 12, com.huawei.openalliance.ad.utils.b.Code(context), V);
    }

    public boolean B(Context context, Bundle bundle) {
        if (context == null) {
            return false;
        }
        Code(true);
        kr Code = ks.Code(context, q(), au());
        boolean Code2 = Code.Code();
        if (Code2) {
            Code(context, Code.Z(), bundle);
        }
        return Code2;
    }

    public void V(long j) {
        AdContentData adContentData = this.I;
        if (adContentData != null) {
            adContentData.Z(j);
        }
    }

    public boolean Z(Context context, Bundle bundle) {
        return C(context, bundle);
    }

    public void Code(Context context, List<String> list) {
        if (context == null || !H()) {
            return;
        }
        new w(context, this).Code(list);
    }

    public void V(Context context) {
        co.Code(context, this.I, (MaterialClickInfo) null);
    }

    public void Code(Bundle bundle) {
    }

    public void V(List<ImageInfo> list) {
        this.L = list;
    }

    public void Code(VideoConfiguration videoConfiguration) {
        this.q = videoConfiguration;
        AdContentData adContentData = this.I;
        if (adContentData != null) {
            adContentData.Code(videoConfiguration);
        }
        if (HiAd.Code() != null) {
            HiAd.Code().reportSetVideoConfigMedia(this.I, jg.c(K()), jg.d(K()), 3);
        }
    }

    public void V(boolean z) {
        this.d = z;
    }

    public void Code(NativeAdConfiguration nativeAdConfiguration) {
        this.i = nativeAdConfiguration;
    }

    public boolean V(Context context, Bundle bundle) {
        if (context == null || !H()) {
            return false;
        }
        F(context, bundle);
        return true;
    }

    public void Code(MaterialClickInfo materialClickInfo) {
        if (materialClickInfo != null) {
            this.r = materialClickInfo;
        }
    }

    public void Code(VideoInfo videoInfo) {
        this.f5791a = videoInfo;
    }

    public void Code(boolean z) {
        this.B = z;
    }

    public boolean Code(Context context, Bundle bundle) {
        if (context == null || !H()) {
            return false;
        }
        this.j = System.currentTimeMillis();
        B(String.valueOf(z.Code()));
        V(this.j);
        S(context, bundle);
        return true;
    }
}
