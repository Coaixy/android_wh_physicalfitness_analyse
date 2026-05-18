package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class g {

    public static final class a extends g {
        private final int qR;

        public final int sT() {
            return this.qR;
        }

        public final String toString() {
            return "FixedTimeSpeed(time=" + this.qR + ")";
        }
    }

    public static final class b extends g {
        public final String toString() {
            return "ImmediatelySpeed";
        }
    }

    public static final class c extends g {
        public static final c YA = new c();

        public final String toString() {
            return "NormalSpeed";
        }
    }

    public static final class d extends g {
        private final List<l> YB;
        private volatile List<k> YC;
        private volatile boolean YD;
        private final Context context;

        private List<k> o(@NonNull List<l> list) {
            ArrayList arrayList = new ArrayList();
            Iterator<l> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                i += it.next().ZD;
            }
            ArrayList arrayList2 = new ArrayList();
            for (l lVar : list) {
                float f = (lVar.ZD * 1.0f) / i;
                arrayList.add(Integer.valueOf((int) (((f * 1000.0f) * 1000.0f) / com.kwad.sdk.c.a.a.a(this.context, lVar.ZE))));
                k kVar = new k();
                kVar.ZC = f;
                arrayList2.add(kVar);
            }
            Iterator it2 = arrayList.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                i2 += ((Integer) it2.next()).intValue();
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                ((k) arrayList2.get(i3)).ZB = (((Integer) arrayList.get(i3)).intValue() * 1.0f) / i2;
            }
            com.kwad.sdk.core.d.c.i("LiveCommentScrollSpeedStrategy", "covertSegmentsToPercentDataListsegments " + list + "percentDataList" + arrayList2);
            return arrayList2;
        }

        public final int aY(int i) {
            try {
                Iterator<l> it = this.YB.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    i2 += it.next().ZD;
                }
                if (i2 <= 0) {
                    return 0;
                }
                int i3 = 0;
                for (l lVar : this.YB) {
                    i3 += (int) (((i * ((lVar.ZD * 1.0f) / i2)) * 1000.0f) / com.kwad.sdk.c.a.a.a(this.context, lVar.ZE));
                }
                return i3;
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.i("LiveCommentScrollSpeedStrategy", "SegmentsSpeed calculateScrollTime error" + e);
                return 0;
            }
        }

        @Nullable
        public final List<k> sU() {
            if (!this.YD) {
                synchronized (this) {
                    if (!this.YD) {
                        try {
                            this.YC = o(this.YB);
                        } catch (Exception e) {
                            com.kwad.sdk.core.d.c.i("LiveCommentScrollSpeedStrategy", "covertSegmentsToPercentDataList error" + e);
                            this.YC = null;
                        }
                        this.YD = true;
                    }
                }
            }
            return this.YC;
        }

        public final String toString() {
            return "SegmentsSpeed(segments=" + this.YB + ")";
        }
    }

    public static final class e extends g {
        public final String toString() {
            return "SlowSpeed";
        }
    }

    public static final class f extends g {
        private final int YE;

        public final int sV() {
            return this.YE;
        }

        public final String toString() {
            return "SpecificSpeed(speedPx=" + this.YE + ")";
        }
    }

    public static boolean n(@Nullable List<k> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (k kVar : list) {
            if (kVar.ZC <= 0.0f || kVar.ZB <= 0.0f) {
                return false;
            }
        }
        return true;
    }
}
