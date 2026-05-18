package com.byazt.iz;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.esl.l;
import com.byazt.hmy.dm;
import com.byazt.hmy.eb;
import com.byazt.hmy.k;
import com.byazt.hmy.mi;
import com.byazt.hmy.re;
import com.byazt.mjm.ek;
import com.byazt.tuv.m;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1384, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends l {
    public com.byazt.hmy.l ax;
    public com.byazt.ap.st dm;
    public com.byazt.hmy.ix e;
    public mi ek;
    public eb iy;
    public com.byazt.pz.st lg;
    public k m;
    public re sl;
    public dm t;
    public ek v;

    @Override // com.byazt.esl.l
    public com.byazt.bru.ix ax() {
        return this.l;
    }

    @Override // com.byazt.esl.l
    @Nullable
    public com.byazt.tuv.eb dm() {
        com.byazt.hmy.ix ixVar = this.e;
        if (ixVar != null) {
            return ixVar.ix();
        }
        return null;
    }

    @Override // com.byazt.esl.l
    public void e() {
        super.e();
    }

    @Override // com.byazt.esl.l
    public boolean eb() {
        return false;
    }

    @Override // com.byazt.esl.l
    public com.byazt.lfw.st ek() {
        return this.re;
    }

    @Override // com.byazt.esl.l
    public void f() {
        super.f();
    }

    @Override // com.byazt.esl.l
    public boolean g() {
        try {
            com.byazt.hmy.l lVar = this.ax;
            if (lVar != null) {
                return lVar.st();
            }
        } catch (Exception unused) {
        }
        return super.g();
    }

    @Override // com.byazt.esl.l
    public void ix() {
    }

    @Override // com.byazt.esl.l
    public void iy() {
        super.iy();
    }

    @Override // com.byazt.esl.l
    public int k() {
        eb ebVar = this.iy;
        if (ebVar != null) {
            return ebVar.st();
        }
        return -1;
    }

    @Override // com.byazt.esl.l
    public void l() {
    }

    @Override // com.byazt.esl.l
    @Nullable
    public View lg() {
        com.byazt.ap.st stVar = this.dm;
        if (stVar != null && (stVar instanceof com.byazt.mmu.st)) {
            return ((com.byazt.mmu.st) stVar).st();
        }
        re reVar = this.sl;
        if (reVar != null) {
            return reVar.st();
        }
        return null;
    }

    @Override // com.byazt.esl.l
    public View m() {
        com.byazt.hmy.ix ixVar = this.e;
        return ixVar != null ? ixVar.l() : super.m();
    }

    @Override // com.byazt.esl.l
    @Nullable
    public String mi() {
        com.byazt.hmy.ix ixVar = this.e;
        if (ixVar != null) {
            return ixVar.st();
        }
        return null;
    }

    @Override // com.byazt.esl.l
    public com.byazt.pz.st q() {
        return this.lg;
    }

    @Override // com.byazt.esl.l
    public final Integer re() {
        mi miVar = this.ek;
        if (miVar != null) {
            return miVar.st();
        }
        com.byazt.ap.st stVar = this.dm;
        return stVar != null ? stVar.l() : super.re();
    }

    @Override // com.byazt.esl.l
    public com.byazt.tuv.ix sl() {
        return this.st;
    }

    @Override // com.byazt.esl.l
    public void st() {
    }

    @Override // com.byazt.esl.l
    public com.byazt.tuv.dm t() {
        return this.ix;
    }

    @Override // com.byazt.esl.l
    public void v() {
    }

    @Override // com.byazt.esl.l
    public void ix(Map<String, Object> map) {
        if (this.dm != null) {
            w();
        }
        if (this.v != null) {
            w();
        }
    }

    @Override // com.byazt.esl.l
    public void st(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, m mVar, List<View> list4) {
    }

    @Override // com.byazt.esl.l
    public void st(Activity activity, Object obj, String str) {
        com.byazt.ap.st stVar = this.dm;
        if (stVar == null || !(stVar instanceof com.byazt.ap.ix)) {
            return;
        }
        ((com.byazt.ap.ix) stVar).st(activity);
    }

    @Override // com.byazt.esl.l
    public void st(ViewGroup viewGroup) {
        com.byazt.ap.st stVar = this.dm;
        if (stVar == null || !(stVar instanceof com.byazt.pf.st)) {
            return;
        }
        ((com.byazt.pf.st) stVar).st(viewGroup);
    }

    @Override // com.byazt.esl.l
    public void st(Activity activity, com.byazt.pz.st stVar) {
        this.lg = stVar;
    }

    @Override // com.byazt.esl.l
    public void st(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            Object obj = map.get("bidding_lose_reason_NUM");
            if (obj instanceof Integer) {
                ((Integer) obj).intValue();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.esl.l
    public com.byazt.uj.mi st(Activity activity) {
        k kVar = this.m;
        if (kVar != null) {
            return kVar.st(activity);
        }
        return super.st(activity);
    }
}
