package com.byazt.ft;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import com.baidu.mobads.sdk.api.PrerollVideoResponse;
import com.byazt.pl.v;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.ClickAreaSource;
import com.huawei.openalliance.ad.constant.dd;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 971, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi {
    public re eb;
    public String ix;
    public JSONObject k;
    public String l;
    public String mi;
    public eb re;
    public int st;

    public mi(eb ebVar) {
        this.re = ebVar;
        this.st = ebVar.st();
        this.ix = ebVar.ix();
        this.l = ebVar.l();
        this.k = ebVar.eb().n();
        this.mi = ebVar.k();
        if (com.byazt.xf.k.ix() == 1) {
            this.eb = ebVar.mi();
        } else {
            this.eb = ebVar.eb();
        }
        if (com.byazt.xf.k.st()) {
            this.eb = ebVar.eb();
        }
    }

    private boolean id() {
        return (com.byazt.xf.k.st() && (this.re.getType().contains("logo-union") || this.re.getType().contains("logounion") || this.re.getType().contains("logoad"))) || "logo-union".equals(this.re.getType()) || "logounion".equals(this.re.getType()) || "logoad".equals(this.re.getType());
    }

    private boolean w() {
        if (com.byazt.xf.k.st()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.ix) && this.ix.contains("adx:")) || v.ix();
    }

    public boolean a() {
        return this.eb.wd();
    }

    public int aa() {
        return this.eb.nb();
    }

    public int ab() {
        return this.eb.l();
    }

    public String an() {
        return this.eb.hu();
    }

    public int au() {
        return this.eb.mp();
    }

    public double ax() {
        return this.eb.q();
    }

    public int b() {
        return this.eb.w();
    }

    public String by() {
        return this.eb.yq();
    }

    public String c() {
        return this.eb.er();
    }

    public double d() {
        return this.eb.vr();
    }

    public int dm() {
        String jf = this.eb.jf();
        if (TtmlNode.LEFT.equals(jf)) {
            return 17;
        }
        if ("center".equals(jf)) {
            return 4;
        }
        return "right".equals(jf) ? 3 : 2;
    }

    public int ds() {
        return this.eb.y();
    }

    public long dw() {
        return this.eb.ow();
    }

    public int e() {
        return st(this.eb.dw());
    }

    public float eb() {
        return this.eb.f();
    }

    public float ek() {
        return this.eb.v();
    }

    public boolean ez() {
        return this.eb.hb();
    }

    public int f() {
        return this.eb.ws();
    }

    public boolean g() {
        return this.eb.mj();
    }

    public String gh() {
        return this.st == 29 ? this.l : "";
    }

    public int gi() {
        String j = this.eb.j();
        if ("skip-with-time-skip-btn".equals(this.re.getType()) || dd.F.equals(this.re.getType()) || TextUtils.equals("skip-with-countdowns-skip-btn", this.re.getType())) {
            return 6;
        }
        if (!"skip-with-time-countdown".equals(this.re.getType()) && !"skip-with-time".equals(this.re.getType())) {
            if (this.st == 10 && TextUtils.equals(this.eb.yq(), "click")) {
                return 5;
            }
            if (id() && w()) {
                return 0;
            }
            if (id()) {
                return 7;
            }
            if ("feedback-dislike".equals(this.re.getType())) {
                return 3;
            }
            if (!TextUtils.isEmpty(j) && !j.equals("none")) {
                if (j.equals("video") || (this.re.st() == 7 && TextUtils.equals(j, PrerollVideoResponse.NORMAL))) {
                    return (com.byazt.xf.k.st() && this.re.eb() != null && this.re.eb().zr()) ? 11 : 4;
                }
                if (j.equals(PrerollVideoResponse.NORMAL)) {
                    return 1;
                }
                return (j.equals(ClickAreaSource.CREATIVE) || "slide".equals(this.eb.yq())) ? 2 : 0;
            }
        }
        return 0;
    }

    public int gu() {
        return this.eb.mi();
    }

    public boolean i() {
        return this.eb.zw();
    }

    public int ix() {
        return (int) this.eb.iy();
    }

    public float iy() {
        return this.eb.sl();
    }

    public boolean j() {
        return this.eb.oy();
    }

    public String ja() {
        return this.eb.z();
    }

    public String jf() {
        return this.eb.x();
    }

    public List<String> jn() {
        return this.eb.ce();
    }

    public int jz() {
        return this.eb.eu();
    }

    public int k() {
        return (int) this.eb.e();
    }

    public int l() {
        return (int) this.eb.ek();
    }

    public int lg() {
        int dm = dm();
        if (dm == 4) {
            return 17;
        }
        return dm == 3 ? GravityCompat.END : GravityCompat.START;
    }

    public String m() {
        int i = this.st;
        return (i == 2 || i == 13) ? this.ix : "";
    }

    public int mi() {
        return st(this.eb.i());
    }

    public int mp() {
        return this.eb.eb();
    }

    public String n() {
        return this.eb.pr();
    }

    public String nh() {
        return this.eb.yx();
    }

    public double o() {
        return this.eb.ut();
    }

    public int oj() {
        return this.eb.u();
    }

    public boolean oy() {
        return this.eb.ca();
    }

    public int p() {
        return this.eb.gu();
    }

    public String px() {
        return this.eb.ab();
    }

    public int q() {
        return this.eb.lk();
    }

    public int qj() {
        return st(this.eb.p());
    }

    public int qm() {
        return this.eb.zh();
    }

    public String re() {
        return this.st == 0 ? !TextUtils.isEmpty(this.ix) ? this.ix : this.k.optString(com.byazt.qh.dm.k(com.byazt.xf.k.getContext())) : "";
    }

    public int rt() {
        return this.eb.eg();
    }

    public boolean s() {
        return this.eb.t();
    }

    public String sl() {
        return this.mi;
    }

    public boolean sp() {
        return this.eb.wy();
    }

    public int st() {
        return (int) this.eb.ax();
    }

    public double t() {
        if (this.st == 11) {
            try {
                return !com.byazt.xf.k.st() ? (int) r0 : Double.parseDouble(this.ix);
            } catch (NumberFormatException unused) {
            }
        }
        return -1.0d;
    }

    public String tf() {
        return this.eb.el();
    }

    public String tp() {
        return this.eb.by();
    }

    public int uh() {
        return this.eb.qm();
    }

    public String uj() {
        return this.eb.c();
    }

    public String ut() {
        return this.eb.m();
    }

    public String v() {
        int i = this.st;
        return (i == 1 || i == 29) ? this.ix : "";
    }

    public int vr() {
        return this.eb.lg();
    }

    public boolean vu() {
        return this.eb.wd();
    }

    public int vz() {
        return this.eb.yi();
    }

    public int wg() {
        return this.eb.rh();
    }

    public int wy() {
        return this.eb.ix();
    }

    public String x() {
        return this.eb.j();
    }

    public int y() {
        return this.eb.k();
    }

    public int yq() {
        return this.eb.vz();
    }

    public double z() {
        return this.eb.dm();
    }

    public boolean zw() {
        return this.eb.co();
    }

    public static float[] ix(String str) {
        String[] split = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",");
        return (split == null || split.length != 4) ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : new float[]{Float.parseFloat(split[0]), Float.parseFloat(split[1]), Float.parseFloat(split[2]), Float.parseFloat(split[3])};
    }

    public void st(float f) {
        this.eb.st(f);
    }

    public static int st(String str) {
        String[] split;
        if (TextUtils.isEmpty(str)) {
            return -16777216;
        }
        if (str.equals("transparent")) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        if (str.startsWith("rgba") && (split = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",")) != null) {
            try {
                if (split.length == 4) {
                    return (((int) ((Float.parseFloat(split[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(split[0])) << 16) | (((int) Float.parseFloat(split[1])) << 8) | ((int) Float.parseFloat(split[2]));
                }
            } catch (NumberFormatException unused) {
                return 0;
            }
        }
        return -16777216;
    }

    public boolean st(int i) {
        eb ebVar = this.re;
        if (ebVar == null) {
            return false;
        }
        if (i == 1) {
            this.eb = ebVar.mi();
        } else {
            this.eb = ebVar.eb();
        }
        return this.eb != null;
    }
}
