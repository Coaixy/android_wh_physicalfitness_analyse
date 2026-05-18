package com.byazt.hl;

import android.util.SparseArray;
import com.byazt.tck.ek;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdLoadType;
import com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 1362, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {

    @com.byazt.od.st(st = {0, 1, 1362, 29})
    public static class st {
        public Function<SparseArray<Object>, Object> st;

        public st(Function<SparseArray<Object>, Object> function) {
            this.st = function;
        }

        public IMediationAdSlot st() {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 8260031);
            Object apply = this.st.apply(sparseArray);
            if (apply instanceof IMediationAdSlot) {
                return (IMediationAdSlot) apply;
            }
            return null;
        }
    }

    public static final SparseArray<Object> st(final AdSlot adSlot) {
        if (adSlot == null) {
            return new SparseArray<>();
        }
        com.byazt.n.l st2 = com.byazt.n.l.st();
        st2.st(260001, adSlot.getAdId());
        st2.st(260002, adSlot.getCreativeId());
        st2.st(260003, adSlot.getExt());
        st2.st(260004, adSlot.getCodeId());
        st2.st(260005, adSlot.isAutoPlay());
        st2.st(260006, adSlot.getImgAcceptedWidth());
        st2.st(260007, adSlot.getImgAcceptedHeight());
        st2.st(260008, adSlot.getExpressViewAcceptedWidth());
        st2.st(260009, adSlot.getExpressViewAcceptedHeight());
        st2.st(260010, adSlot.isSupportDeepLink());
        st2.st(260011, adSlot.isSupportRenderConrol());
        st2.st(2600012, adSlot.getAdCount());
        st2.st(260013, adSlot.getMediaExtra());
        st2.st(260014, adSlot.getUserID());
        st2.st(260015, adSlot.getOrientation());
        st2.st(260016, adSlot.getNativeAdType());
        st2.st(260017, adSlot.getExternalABVid());
        st2.st(260018, adSlot.getAdloadSeq());
        st2.st(260019, adSlot.getPrimeRit());
        st2.st(260020, adSlot.getAdType());
        st2.st(260021, adSlot.getBidAdm());
        st2.st(260022, adSlot.getUserData());
        st2.st(260023, st(adSlot.getAdLoadType()));
        st2.st(260024, new Supplier<String>() { // from class: com.byazt.hl.ix.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AdSlot.this.getRewardName();
            }
        });
        st2.st(260025, new Supplier<Integer>() { // from class: com.byazt.hl.ix.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AdSlot.this.getRewardAmount());
            }
        });
        st2.st(260026, new Supplier<Boolean>() { // from class: com.byazt.hl.ix.3
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(AdSlot.this.isSupportIconStyle());
            }
        });
        if (adSlot.getMediationAdSlot() != null) {
            st2.st(8260028, new com.byazt.zd.st(adSlot.getMediationAdSlot()));
        }
        return st2.ix().sparseArray();
    }

    public static AdSlot st(SparseArray<Object> sparseArray) {
        AdSlot.Builder builder = new AdSlot.Builder();
        ValueSet ix = com.byazt.n.l.st(sparseArray).ix();
        if (ix != null) {
            builder.setAdId(ix.stringValue(260001)).setCodeId(ix.stringValue(260002)).setExt(ix.stringValue(260003)).setCodeId(ix.stringValue(260004)).setIsAutoPlay(ix.booleanValue(260005)).setImageAcceptedSize(ix.intValue(260006), ix.intValue(260007)).setExpressViewAcceptedSize(ix.floatValue(260008), ix.floatValue(260009)).setSupportDeepLink(ix.booleanValue(260010)).setAdCount(ix.intValue(2600012)).setMediaExtra(ix.stringValue(260013)).setUserID(ix.stringValue(260014)).setExternalABVid((int[]) ix.objectValue(260017, int[].class)).setAdloadSeq(ix.intValue(260018)).setPrimeRit(ix.stringValue(260019)).setAdType(ix.intValue(260020)).withBid(ix.stringValue(260021)).setUserData(ix.stringValue(260022)).setAdLoadType(st(ix.intValue(260023))).setMediationAdSlot(new st(ek.st(ix.objectValue(8260028, Object.class))).st()).setOrientation(ix.intValue(260015)).setRewardName((String) ix.objectValue(260024, String.class)).setRewardAmount(ix.intValue(260025));
            if (ix.booleanValue(260011)) {
                builder.supportRenderControl();
            }
        }
        return builder.build();
    }

    private static Integer st(TTAdLoadType tTAdLoadType) {
        if (tTAdLoadType == null) {
            return null;
        }
        if (tTAdLoadType == TTAdLoadType.UNKNOWN) {
            return -1;
        }
        if (tTAdLoadType == TTAdLoadType.LOAD) {
            return 3;
        }
        return tTAdLoadType == TTAdLoadType.PRELOAD ? 1 : null;
    }

    private static TTAdLoadType st(int i) {
        if (i == 3) {
            return TTAdLoadType.LOAD;
        }
        if (i == 1) {
            return TTAdLoadType.PRELOAD;
        }
        return TTAdLoadType.UNKNOWN;
    }
}
