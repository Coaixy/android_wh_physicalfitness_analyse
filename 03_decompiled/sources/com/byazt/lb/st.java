package com.byazt.lb;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.byazt.cft.sl;
import com.byazt.dh.k;
import com.byazt.uj.ek;
import com.byazt.yq.re;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 485, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ek {
    public com.byazt.ro.st ix;
    public sl st;

    public st(sl slVar) {
        this.st = slVar;
        re();
    }

    private void re() {
        sl slVar = this.st;
        if (slVar == null) {
            return;
        }
        slVar.st(new com.byazt.ihi.st() { // from class: com.byazt.lb.st.1
            @Override // com.byazt.ihi.st
            public void eb() {
                if (st.this.ix != null) {
                    st.this.ix.k();
                }
            }

            @Override // com.byazt.ihi.st
            public void i_() {
                if (st.this.ix != null) {
                    st.this.ix.st(null);
                }
            }

            @Override // com.byazt.ihi.st
            public void j_() {
                if (st.this.ix != null) {
                    st.this.ix.st();
                }
            }

            @Override // com.byazt.ihi.st
            public void k() {
                if (st.this.ix != null) {
                    st.this.ix.l();
                }
            }

            @Override // com.byazt.ihi.st
            public void l() {
                if (st.this.ix != null) {
                    st.this.ix.ix();
                }
            }

            @Override // com.byazt.ihi.st
            public void re() {
                if (st.this.ix != null) {
                    st.this.ix.eb();
                }
            }

            @Override // com.byazt.ihi.st
            public void st(com.byazt.rc.st stVar) {
            }

            @Override // com.byazt.ihi.st
            public void st(com.byazt.ucq.st stVar) {
                st stVar2 = st.this;
                stVar2.st(stVar, stVar2.ix, "CSJMRewardAd normal");
            }
        });
    }

    @Override // com.byazt.uj.ek
    public re eb() {
        return new com.byazt.dh.st(new ix(this.st));
    }

    @Override // com.byazt.uj.ek
    public void ix(com.byazt.ro.st stVar) {
    }

    @Override // com.byazt.uj.ek
    public long k() {
        return Long.MAX_VALUE;
    }

    @Override // com.byazt.uj.ek
    public int l() {
        return 0;
    }

    @Override // com.byazt.uj.ek
    public void st(com.byazt.ro.ix ixVar) {
    }

    @Override // com.byazt.uj.dm
    public void ix(Double d) {
    }

    @Override // com.byazt.uj.dm
    public void st(Double d) {
    }

    @Override // com.byazt.uj.ek
    public Map<String, Object> ix() {
        sl slVar = this.st;
        if (slVar != null) {
            return slVar.f();
        }
        return null;
    }

    @Override // com.byazt.uj.dm
    public void st(Double d, String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.ucq.st stVar, com.byazt.ro.st stVar2, String str) {
        Bundle bundle;
        String str2;
        k.st(stVar, str);
        if (stVar2 == null || stVar == null) {
            return;
        }
        boolean st = stVar.st();
        float ix = stVar.ix();
        String l = stVar.l();
        Map<String, Object> k = stVar.k();
        if (k == null) {
            k = new HashMap<>();
        }
        Object obj = k.get(MediationConstant.KEY_REWARD_TYPE);
        int i = 0;
        int intValue = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
        Object obj2 = k.get(MediationConstant.KEY_EXTRA_INFO);
        if (obj2 instanceof Bundle) {
            bundle = (Bundle) obj2;
        } else {
            bundle = new Bundle();
        }
        bundle.putString(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_NAME, l);
        bundle.putFloat(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_AMOUNT, ix);
        Object obj3 = k.get(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY);
        if (obj3 instanceof Boolean) {
            bundle.putBoolean(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY, ((Boolean) obj3).booleanValue());
        }
        Object obj4 = k.get("transId");
        if (obj4 instanceof String) {
            bundle.putString("transId", (String) obj4);
        }
        Object obj5 = k.get("reason");
        if (obj5 instanceof Integer) {
            bundle.putInt("reason", ((Integer) obj5).intValue());
        }
        Object obj6 = k.get("gromoreExtra");
        if (obj6 instanceof String) {
            bundle.putString("gromoreExtra", (String) obj6);
        }
        Object obj7 = k.get("errorCode");
        if (obj7 instanceof Integer) {
            Integer num = (Integer) obj7;
            i = num.intValue();
            bundle.putInt("errorCode", num.intValue());
        }
        Object obj8 = k.get(MediationConstant.KEY_ERROR_MSG);
        if (obj8 instanceof String) {
            String str3 = (String) obj8;
            bundle.putString(MediationConstant.KEY_ERROR_MSG, str3);
            str2 = str3;
        } else {
            str2 = "";
        }
        Object obj9 = k.get(MediationConstant.KEY_ADN_NAME);
        if (obj9 instanceof String) {
            bundle.putString(MediationConstant.KEY_ADN_NAME, (String) obj9);
        }
        Object obj10 = k.get("ecpm");
        if (obj10 instanceof String) {
            bundle.putString("ecpm", (String) obj10);
        }
        stVar2.st(st, intValue, bundle);
        if (com.byazt.gs.ix.st("6.4.0.0")) {
            stVar2.st(st, (int) ix, l != null ? l : "", i, str2);
        }
    }

    @Override // com.byazt.uj.ek
    public void st(com.byazt.ro.st stVar) {
        this.ix = stVar;
    }

    @Override // com.byazt.uj.ek
    public void st(final com.byazt.pll.l lVar) {
        sl slVar = this.st;
        if (slVar != null) {
            slVar.st(new com.byazt.bru.ix() { // from class: com.byazt.lb.st.2
                @Override // com.byazt.bru.ix
                public void ix() {
                }

                @Override // com.byazt.bru.ix
                public void st() {
                    com.byazt.pll.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.st();
                    }
                }

                @Override // com.byazt.bru.ix
                public void ix(long j, long j2, @Nullable String str, @Nullable String str2) {
                    com.byazt.pll.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.l(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.bru.ix
                public void st(long j, long j2, int i, int i2, @Nullable String str, @Nullable String str2) {
                    com.byazt.pll.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.st(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.bru.ix
                public void st(long j, long j2, @Nullable String str, @Nullable String str2) {
                    com.byazt.pll.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.ix(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.bru.ix
                public void st(long j, @Nullable String str, @Nullable String str2) {
                    com.byazt.pll.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.st(j, str, str2);
                    }
                }

                @Override // com.byazt.bru.ix
                public void st(@Nullable String str, @Nullable String str2) {
                    com.byazt.pll.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.st(str, str2);
                    }
                }
            });
        }
    }

    @Override // com.byazt.uj.ek
    public void st(Activity activity) {
        sl slVar = this.st;
        if (slVar != null) {
            slVar.st(activity);
        }
    }

    @Override // com.byazt.uj.ek
    public void st(Activity activity, Object obj, String str) {
        sl slVar = this.st;
        if (slVar != null) {
            slVar.st(activity, obj, str);
        }
    }

    @Override // com.byazt.uj.ek
    public int st() {
        sl slVar = this.st;
        if (slVar != null) {
            return slVar.iy();
        }
        return -1;
    }

    @Override // com.byazt.uj.dm
    public void st(com.byazt.pll.ix ixVar) {
        sl slVar = this.st;
        if (slVar != null) {
            slVar.st(ixVar);
        }
    }
}
