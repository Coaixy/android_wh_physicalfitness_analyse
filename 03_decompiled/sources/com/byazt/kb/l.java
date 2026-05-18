package com.byazt.kb;

import com.byazt.hd.ax;
import com.byazt.hd.lg;
import com.byazt.hv.dm;
import com.byazt.iv.dw;
import com.byazt.iv.sl;
import com.byazt.qz.eb;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;

@com.byazt.od.st(st = {0, 1, 267, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static void st() {
        com.byazt.ze.st ix;
        lg.st().postDelayed(new Runnable() { // from class: com.byazt.kb.l.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ax.st("lqmt", "isReuseService key: ILoaderCenter, value: " + dm.iy().lg("img_service"));
                    if (!dm.iy().lg("img_service")) {
                        com.byazt.va.ix.ix().clearMemoryCache(0.0d);
                    }
                    l.unregisterReceiver();
                    eb.st().ix();
                } catch (Throwable unused) {
                }
            }
        }, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
        ax.st("lqmt", "isReuseService key: IArmorService, value: " + dm.iy().lg("armor_service"));
        ax.st("lqmt", "isReuseService key: IDeviceInfo, value: " + dm.iy().lg("device_info"));
        if (dm.iy().lg("device_info") || (ix = dw.ix()) == null) {
            return;
        }
        ix.pglArmorCallApiCancelListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void unregisterReceiver() {
        sl.eb();
        sl.lg();
        sl.dm();
    }
}
