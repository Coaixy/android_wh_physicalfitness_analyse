package com.hihonor.adsdk.base.f;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.R;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.f.a;
import com.hihonor.adsdk.common.f.b0;
import java.util.List;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class a implements f {
    private static final int hnadse = 5000;
    protected BaseAd hnadsa;
    protected int hnadsb;
    private final int hnadsc = hashCode();
    private HandlerC0459a hnadsd;

    public interface b {
        void hnadsa(boolean z, int i, int i2, String str);
    }

    public a(BaseAd baseAd) {
        this.hnadsa = baseAd;
    }

    private void hnadsb(int i) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "checkMediaResume isCheckMediaResume=" + hnadsd(), new Object[0]);
        if (!hnadsd()) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "checkResume# is check resume false. don't check dp start", new Object[0]);
            return;
        }
        if (!hnadsc()) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "checkResume# base Ad is null.", new Object[0]);
            return;
        }
        HandlerC0459a handlerC0459a = this.hnadsd;
        if (handlerC0459a == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "checkResume# mHandler Ad is null.", new Object[0]);
            return;
        }
        handlerC0459a.hnadsa(com.hihonor.adsdk.base.g.j.g.b.hnadsa(this.hnadsa));
        this.hnadsd.hnadsb(hnadsa());
        this.hnadsd.hnadsa(this.hnadsc);
        this.hnadsd.hnadsa(this.hnadsa.getTrackUrl().getAdvancedDp());
        this.hnadsd.hnadsa(this.hnadsa.getAdUnitId());
        boolean hasMessages = this.hnadsd.hasMessages(this.hnadsc);
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "send check deeplink has message. hasMessages: " + hasMessages, new Object[0]);
        if (hasMessages) {
            return;
        }
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "send check deeplink start message", new Object[0]);
        Message obtainMessage = this.hnadsd.obtainMessage(this.hnadsc);
        obtainMessage.arg1 = i;
        this.hnadsd.sendMessageDelayed(obtainMessage, 5000L);
    }

    @Override // com.hihonor.adsdk.base.f.f
    public void hnadsa(BaseAd baseAd) {
        this.hnadsa = baseAd;
    }

    public abstract void hnadsa(b bVar);

    public abstract int hnadsb();

    public boolean hnadsc() {
        return Objects.nonNull(this.hnadsa);
    }

    public abstract boolean hnadsd();

    public void hnadse() {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "abstract handler start default enter.", new Object[0]);
        Context context = HnAds.get().getContext();
        if (context == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "abstract, context is null, the toast cannot be displayed.", new Object[0]);
            return;
        }
        if (!hnadsc()) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "abstract handler start default fail, Cause by base ad is null.", new Object[0]);
            b0.hnadsb(context.getString(R.string.ads_page_unsupport));
        } else if (TextUtils.isEmpty(this.hnadsa.getLandingPageUrl())) {
            hnadsa(context);
        } else {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "abstract handler start default web page.", new Object[0]);
            i.hnadsa(this.hnadsa).hnadsa(false).hnadsa(1).hnadsd();
        }
    }

    @Override // com.hihonor.adsdk.base.f.f
    public void release() {
    }

    @Override // com.hihonor.adsdk.base.f.f
    public void start() {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "abstract handler start enter.", new Object[0]);
        if (hnadsd() && this.hnadsd == null) {
            this.hnadsd = new HandlerC0459a(Looper.getMainLooper());
        }
        hnadsa(new b() { // from class: ib1
            @Override // com.hihonor.adsdk.base.f.a.b
            public final void hnadsa(boolean z, int i, int i2, String str) {
                a.this.hnadsa(z, i, i2, str);
            }
        });
    }

    /* renamed from: com.hihonor.adsdk.base.f.a$a, reason: collision with other inner class name */
    public static class HandlerC0459a extends Handler {
        private long hnadsa;
        private long hnadsb;
        private String hnadsc;
        private String hnadsd;
        private com.hihonor.adsdk.base.g.j.d.h1.a hnadse;
        private int hnadsf;
        private List<String> hnadsg;

        public HandlerC0459a(@NonNull Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            long j;
            super.handleMessage(message);
            if (message.what != this.hnadsf) {
                com.hihonor.adsdk.common.b.b.hnadse(hnadsa(), "msg what is not CHECK_DEEP_LINK_WHAT.", new Object[0]);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            long ceil = this.hnadsa <= 0 ? 0L : (long) Math.ceil(((currentTimeMillis - r5) * 1.0f) / 1000.0f);
            long ceil2 = this.hnadsb <= 0 ? 0L : (long) Math.ceil(((currentTimeMillis - r12) * 1.0f) / 1000.0f);
            long j2 = ceil;
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "pauseTime:%s, resumeTime:%s, pauseMillis:%s, resumeMillis:%s, pauseDiff：%s", Long.valueOf(ceil), Long.valueOf(ceil2), Long.valueOf(this.hnadsa), Long.valueOf(this.hnadsb), Long.valueOf(currentTimeMillis - this.hnadsa));
            if (j2 >= 5) {
                com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "ad pause more than or equals 5s.", new Object[0]);
                hnadsa(0, 0L, message.arg1);
                j = 0;
            } else {
                if (ceil2 < 5) {
                    com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "ad resume less than 5s.", new Object[0]);
                    hnadsa(1, ceil2, message.arg1);
                }
                j = 0;
            }
            this.hnadsa = j;
            this.hnadsb = j;
        }

        public void hnadsa(long j) {
            this.hnadsa = j;
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "setMediaPauseTime: " + j, new Object[0]);
        }

        public void hnadsb(long j) {
            if (this.hnadsa != 0) {
                this.hnadsb = j;
                this.hnadsa = 0L;
            }
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "setMediaResumeTime: " + this.hnadsb, new Object[0]);
        }

        public String hnadsa() {
            return TextUtils.isEmpty(this.hnadsc) ? "DpHandler" : this.hnadsc;
        }

        public void hnadsa(String str) {
            this.hnadsd = str;
        }

        public void hnadsb(String str) {
            if (TextUtils.isEmpty(this.hnadsc)) {
                this.hnadsc = "DpHandler-" + str;
            }
        }

        public void hnadsa(com.hihonor.adsdk.base.g.j.d.h1.a aVar) {
            this.hnadse = aVar;
        }

        public void hnadsa(int i) {
            this.hnadsf = i;
        }

        public void hnadsa(List<String> list) {
            this.hnadsg = list;
        }

        private void hnadsa(int i, long j, int i2) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "reportDpStartSuccess scene=" + i, new Object[0]);
            String str = this.hnadsd;
            com.hihonor.adsdk.base.g.j.d.h1.a aVar = this.hnadse;
            new com.hihonor.adsdk.base.g.j.d.k(str, aVar, com.hihonor.adsdk.base.j.f.hnadsa(aVar.hnadsj().intValue()), i, j).hnadsa(i2).hnadse();
            new com.hihonor.adsdk.base.g.k.c.j(com.hihonor.adsdk.base.j.f.hnadsa(this.hnadse.hnadsj().intValue()), i, j, i2).hnadsc(this.hnadse.hnadsa(), this.hnadsd, this.hnadse.hnadsk(), this.hnadsg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsa(boolean z, int i, int i2, String str) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "abstract handler start internal result=" + z + ",code=" + i + ",startMethod=" + i2 + ",msg=" + str, new Object[0]);
        if (z) {
            hnadsb(i2);
        } else {
            hnadse();
        }
    }

    @Override // com.hihonor.adsdk.base.f.f
    public void hnadsa(int i) {
        this.hnadsb = i;
    }

    public void hnadsa(@NonNull Context context) {
        b0.hnadsb(context.getString(R.string.ads_page_unsupport));
    }

    public void hnadsa(boolean z, int i, int i2, String str, b bVar) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "callBackStartInternal isSuccess=" + z + ",code=" + i + ",startMethod=" + i2 + ",msg=" + str, new Object[0]);
        if (bVar != null) {
            bVar.hnadsa(z, i, i2, str);
        }
    }

    @Override // com.hihonor.adsdk.base.f.f
    public void hnadsa(long j) {
        if (this.hnadsd != null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), ">>>>>>>> record media Resume time:" + j, new Object[0]);
            this.hnadsd.hnadsb(j);
        }
    }

    @Override // com.hihonor.adsdk.base.f.f
    public void hnadsb(long j) {
        if (this.hnadsd != null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), ">>>>>>>> record media Pause time:" + j, new Object[0]);
            this.hnadsd.hnadsa(j);
        }
    }
}
