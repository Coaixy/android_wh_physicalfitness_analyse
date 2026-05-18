package com.byazt.ia;

import android.util.Pair;
import android.util.SparseArray;
import com.byazt.n.l;
import com.byazt.vb.eb;
import com.byazt.vb.k;
import com.byazt.vb.re;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CSJAdError;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.mediation.bridge.MediationAdClassLoader;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1049, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st {

    @com.byazt.od.st(st = {0, 1, 1049, 230})
    /* renamed from: com.byazt.ia.st$st, reason: collision with other inner class name */
    public static class C0187st implements TTAdNative {
        public final st st;

        public C0187st(st stVar) {
            this.st = stVar;
        }

        private ValueSet st(AdSlot adSlot) {
            l st = l.st(com.byazt.hl.ix.st(adSlot));
            st.st(8302, MediationAdClassLoader.getInstance());
            return st.ix();
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadBannerExpressAd(AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
            try {
                this.st.lg(st(adSlot), new eb(nativeExpressAdListener));
            } catch (Exception e) {
                if (nativeExpressAdListener != null) {
                    Pair<Integer, String> st = this.st.st(e);
                    nativeExpressAdListener.onError(((Integer) st.first).intValue(), (String) st.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadDrawFeedAd(AdSlot adSlot, TTAdNative.DrawFeedAdListener drawFeedAdListener) {
            try {
                this.st.l(st(adSlot), new com.byazt.vb.st(drawFeedAdListener));
            } catch (Exception e) {
                if (drawFeedAdListener != null) {
                    Pair<Integer, String> st = this.st.st(e);
                    drawFeedAdListener.onError(((Integer) st.first).intValue(), (String) st.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadExpressDrawFeedAd(AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
            try {
                this.st.dm(st(adSlot), new eb(nativeExpressAdListener));
            } catch (Exception e) {
                if (nativeExpressAdListener != null) {
                    Pair<Integer, String> st = this.st.st(e);
                    nativeExpressAdListener.onError(((Integer) st.first).intValue(), (String) st.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadFeedAd(AdSlot adSlot, TTAdNative.FeedAdListener feedAdListener) {
            try {
                this.st.st(st(adSlot), new com.byazt.vb.ix(feedAdListener));
            } catch (Exception e) {
                if (feedAdListener != null) {
                    Pair<Integer, String> st = this.st.st(e);
                    feedAdListener.onError(((Integer) st.first).intValue(), (String) st.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadFullScreenVideoAd(AdSlot adSlot, TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
            try {
                this.st.re(st(adSlot), new com.byazt.vb.l(fullScreenVideoAdListener));
            } catch (Exception e) {
                if (fullScreenVideoAdListener != null) {
                    Pair<Integer, String> st = this.st.st(e);
                    fullScreenVideoAdListener.onError(((Integer) st.first).intValue(), (String) st.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadNativeAd(AdSlot adSlot, TTAdNative.NativeAdListener nativeAdListener) {
            try {
                this.st.k(st(adSlot), new k(nativeAdListener));
            } catch (Exception e) {
                if (nativeAdListener != null) {
                    Pair<Integer, String> st = this.st.st(e);
                    nativeAdListener.onError(((Integer) st.first).intValue(), (String) st.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadNativeExpressAd(AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
            try {
                this.st.mi(st(adSlot), new eb(nativeExpressAdListener));
            } catch (Exception e) {
                if (nativeExpressAdListener != null) {
                    Pair<Integer, String> st = this.st.st(e);
                    nativeExpressAdListener.onError(((Integer) st.first).intValue(), (String) st.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadRewardVideoAd(AdSlot adSlot, TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
            try {
                this.st.eb(st(adSlot), new re(rewardVideoAdListener));
            } catch (Exception e) {
                if (rewardVideoAdListener != null) {
                    Pair<Integer, String> st = this.st.st(e);
                    rewardVideoAdListener.onError(((Integer) st.first).intValue(), (String) st.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadSplashAd(AdSlot adSlot, TTAdNative.CSJSplashAdListener cSJSplashAdListener, int i) {
            try {
                this.st.st(st(adSlot), new ix(cSJSplashAdListener), i);
            } catch (Exception e) {
                if (cSJSplashAdListener != null) {
                    final Pair<Integer, String> st = this.st.st(e);
                    cSJSplashAdListener.onSplashLoadFail(new CSJAdError() { // from class: com.byazt.ia.st.st.1
                        @Override // com.bytedance.sdk.openadsdk.CSJAdError
                        public int getCode() {
                            return ((Integer) st.first).intValue();
                        }

                        @Override // com.bytedance.sdk.openadsdk.CSJAdError
                        public String getMsg() {
                            return (String) st.second;
                        }
                    });
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadStream(AdSlot adSlot, TTAdNative.FeedAdListener feedAdListener) {
            try {
                this.st.ix(st(adSlot), new com.byazt.vb.ix(feedAdListener));
            } catch (Exception e) {
                if (feedAdListener != null) {
                    Pair<Integer, String> st = this.st.st(e);
                    feedAdListener.onError(((Integer) st.first).intValue(), (String) st.second);
                }
            }
        }
    }

    public abstract void dm(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void eb(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void ix(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void k(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void l(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void lg(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void mi(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void re(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract Pair<Integer, String> st(Exception exc);

    public TTAdNative st() {
        return new C0187st(this);
    }

    public abstract void st(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    public abstract void st(ValueSet valueSet, Function<SparseArray<Object>, Object> function, int i);
}
