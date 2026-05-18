package com.byazt.mb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.brl.dm;
import com.byazt.li.RecyclerView;
import com.byazt.lr.st;
import com.byazt.mb.eb;
import com.byazt.pvb.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1252, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends com.byazt.lr.st<RecyclerView> {
    public ix dv;
    public eb.l eg;
    public Map<Integer, lg.st> hu;
    public List<l> nb;
    public eb od;
    public k qk;
    public RecyclerView.lg wd;

    public interface ix {
        void st();

        void st(int i, int i2);

        void st(int i, View view, l lVar);

        void st(RecyclerView recyclerView, int i);
    }

    @com.byazt.od.st(st = {0, 1, 1252, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static class st extends RecyclerView.dm implements eb.st {
        public int st;

        public st(int i) {
            this.st = i;
        }

        @Override // com.byazt.mb.eb.st
        public void J_() {
        }

        @Override // com.byazt.mb.eb.st
        public void K_() {
        }

        @Override // com.byazt.mb.eb.st
        public View l() {
            return null;
        }

        @Override // com.byazt.li.RecyclerView.dm
        public void st(Rect rect, View view, RecyclerView recyclerView, RecyclerView.g gVar) {
            super.st(rect, view, recyclerView, gVar);
            int i = this.st;
            rect.left = i;
            rect.right = i;
            rect.bottom = i;
            if (recyclerView.re(view) == 0) {
                rect.top = this.st;
            }
        }
    }

    public re(Context context) {
        super(context);
        this.hu = new HashMap();
    }

    @Override // com.byazt.lr.st
    public st.C0208st dm() {
        return null;
    }

    @Override // com.byazt.lr.l
    public void st(ViewGroup.LayoutParams layoutParams) {
    }

    @Override // com.byazt.lr.st, com.byazt.lr.l
    public void ix() {
        super.ix();
        eb ebVar = new eb(this.ix);
        this.od = ebVar;
        ebVar.st(this.w);
        this.od.st(this.el);
        this.od.st(this.ca);
        this.od.st(this.qk);
        this.od.st(this.eg);
        this.od.st(this.hu);
        this.od.st(this.nb);
        ((RecyclerView) this.eb).setLayoutManager(this.wd);
        ((RecyclerView) this.eb).setAdapter(this.od);
        ((RecyclerView) this.eb).st((RecyclerView.dm) new st((int) dm.st(this.ix, 10.0f)));
        ((RecyclerView) this.eb).st((RecyclerView.ax) new com.byazt.mb.ix(new com.byazt.mb.st()) { // from class: com.byazt.mb.re.1
            @Override // com.byazt.mb.ix
            public void ix(RecyclerView recyclerView, int i) {
                if (re.this.dv != null) {
                    re.this.dv.st(recyclerView, i);
                }
            }

            @Override // com.byazt.mb.ix
            public void st(int i, int i2) {
                if (re.this.dv != null) {
                    re.this.dv.st(i, i2);
                }
            }

            @Override // com.byazt.mb.ix
            public void st(int i, View view) {
                if (re.this.dv == null || i < 0 || re.this.nb == null || i >= re.this.nb.size()) {
                    return;
                }
                re.this.dv.st(i, view, (l) re.this.nb.get(i));
            }

            @Override // com.byazt.mb.ix
            public void st() {
                if (re.this.dv != null) {
                    re.this.dv.st();
                }
            }
        });
    }

    public void st(k kVar) {
        this.qk = kVar;
    }

    @Override // com.byazt.lr.l
    public View st() {
        return new RecyclerView(this.ix);
    }

    public void st(ix ixVar) {
        this.dv = ixVar;
    }

    @Override // com.byazt.lr.l
    public void st(JSONObject jSONObject) {
        super.st(jSONObject);
    }

    public void st(List<l> list) {
        this.nb = list;
    }

    public void st(int i, Object obj) {
        eb ebVar = this.od;
        if (ebVar != null) {
            ebVar.st(obj);
            this.od.st(i, obj);
        }
    }

    public void st(eb.k kVar) {
        this.od.st(kVar);
    }

    @Override // com.byazt.lr.st
    public void st(com.byazt.lr.l lVar) {
        if (lVar == null) {
            return;
        }
        ((com.byazt.lr.st) this).st.add(lVar);
        if (lVar.wy() != null) {
            this.hu.put(Integer.valueOf(lVar.wy().hashCode()), lVar.qj());
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void ix(List<l> list) {
        if (this.od == null || list == null || list.isEmpty()) {
            return;
        }
        if (this.nb == null) {
            this.nb = new ArrayList();
        }
        int size = this.nb.size();
        this.nb.addAll(list);
        this.od.st(list);
        this.od.st(size, this.nb.size());
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        str.hashCode();
        if (str.equals("layoutType") && !TextUtils.equals("grid", str2)) {
            this.wd = new com.byazt.li.eb(this.ix);
        }
    }

    @Override // com.byazt.lr.st
    public void st(com.byazt.lr.l lVar, ViewGroup.LayoutParams layoutParams) {
        ((com.byazt.lr.st) this).st.add(lVar);
        this.hu.put(Integer.valueOf(lVar.wy().hashCode()), lVar.qj());
    }
}
