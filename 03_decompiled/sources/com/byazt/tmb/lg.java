package com.byazt.tmb;

import android.util.SparseArray;
import com.byazt.rv.k;
import com.huawei.openalliance.ad.constant.ai;
import com.huawei.openalliance.ad.constant.bf;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public final float ax;
    public String c;
    public final float dm;
    public int dw;
    public final float e;
    public final float eb;
    public final int ek;
    public final String f;
    public final String g;
    public byte gi;
    public SparseArray<k.st> i;
    public final int[] ix;
    public final int iy;
    public final String jf;
    public final int[] k;
    public final int[] l;
    public final long lg;
    public final long m;
    public final float mi;
    public int p;
    public final String q;
    public byte qj;
    public final float re;
    public final int sl;
    public final int[] st;
    public final int t;
    public final int v;
    public int x;
    public final boolean z;

    @com.byazt.od.st(st = {0, 1, 167, ai.s})
    public static class st {
        public String c;
        public int f;
        public String g;
        public String i;
        public int ix;
        public SparseArray<k.st> iy;
        public String jf;
        public float l;
        public int[] m;
        public String q;
        public int[] sl;
        public float st;
        public int[] t;
        public int[] v;
        public long k = -1;
        public long eb = -1;
        public float re = -1.0f;
        public float mi = -1.0f;
        public float dm = -1.0f;
        public float lg = -1.0f;
        public int ax = -1;
        public int ek = -1;
        public int e = -1024;
        public int p = -1;
        public int x = -1;
        public int dw = -1;
        public boolean gi = false;
        public byte qj = 0;
        public byte z = -1;

        public st dm(int i) {
            this.dw = i;
            return this;
        }

        public st eb(float f) {
            this.dm = f;
            return this;
        }

        public st ix(byte b) {
            this.qj = b;
            return this;
        }

        public st k(float f) {
            this.mi = f;
            return this;
        }

        public st l(float f) {
            this.re = f;
            return this;
        }

        public st mi(int i) {
            this.x = i;
            return this;
        }

        public st re(float f) {
            this.lg = f;
            return this;
        }

        public st st(byte b) {
            this.z = b;
            return this;
        }

        public st eb(int i) {
            this.e = i;
            return this;
        }

        public st ix(float f) {
            this.l = f;
            return this;
        }

        public st k(int[] iArr) {
            this.t = iArr;
            return this;
        }

        public st l(int[] iArr) {
            this.sl = iArr;
            return this;
        }

        public st re(int i) {
            this.p = i;
            return this;
        }

        public st st(float f) {
            this.st = f;
            return this;
        }

        public st eb(String str) {
            this.c = str;
            return this;
        }

        public st ix(int i) {
            this.f = i;
            return this;
        }

        public st k(int i) {
            this.ek = i;
            return this;
        }

        public st l(int i) {
            this.ax = i;
            return this;
        }

        public st st(int i) {
            this.ix = i;
            return this;
        }

        public st ix(long j) {
            this.eb = j;
            return this;
        }

        public st k(String str) {
            this.i = str;
            return this;
        }

        public st l(String str) {
            this.jf = str;
            return this;
        }

        public st st(SparseArray<k.st> sparseArray) {
            this.iy = sparseArray;
            return this;
        }

        public st ix(int[] iArr) {
            this.v = iArr;
            return this;
        }

        public st st(long j) {
            this.k = j;
            return this;
        }

        public st ix(String str) {
            this.g = str;
            return this;
        }

        public st st(int[] iArr) {
            this.m = iArr;
            return this;
        }

        public st st(String str) {
            this.q = str;
            return this;
        }

        public st st(boolean z) {
            this.gi = z;
            return this;
        }

        public lg st() {
            return new lg(this);
        }
    }

    public JSONObject st(zw zwVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            int[] iArr = this.st;
            if (iArr != null && iArr.length == 2) {
                jSONObject.putOpt("ad_x", Integer.valueOf(iArr[0])).putOpt("ad_y", Integer.valueOf(this.st[1]));
            }
            int[] iArr2 = this.ix;
            if (iArr2 != null && iArr2.length == 2) {
                jSONObject.putOpt("width", Integer.valueOf(iArr2[0])).putOpt("height", Integer.valueOf(this.ix[1]));
            }
            int[] iArr3 = this.l;
            if (iArr3 != null && iArr3.length == 2) {
                jSONObject.putOpt("button_x", Integer.valueOf(iArr3[0])).putOpt("button_y", Integer.valueOf(this.l[1]));
            }
            int[] iArr4 = this.k;
            if (iArr4 != null && iArr4.length == 2) {
                jSONObject.putOpt("button_width", Integer.valueOf(iArr4[0])).putOpt("button_height", Integer.valueOf(this.k[1]));
            }
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (this.i != null) {
                for (int i = 0; i < this.i.size(); i++) {
                    k.st valueAt = this.i.valueAt(i);
                    if (valueAt != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.putOpt("force", Double.valueOf(valueAt.l)).putOpt("mr", Double.valueOf(valueAt.ix)).putOpt("phase", Integer.valueOf(valueAt.st)).putOpt("ts", Long.valueOf(valueAt.k));
                        jSONArray.put(jSONObject3);
                    }
                }
            }
            jSONObject2.putOpt("ftc", Integer.valueOf(this.iy)).putOpt("info", jSONArray);
            jSONObject.putOpt("down_x", Float.toString(this.eb)).putOpt("down_y", Float.toString(this.re)).putOpt("up_x", Float.toString(this.mi)).putOpt("up_y", Float.toString(this.dm)).putOpt("down_time", Long.valueOf(this.lg)).putOpt("up_time", Long.valueOf(this.m)).putOpt("toolType", Integer.valueOf(this.v)).putOpt("deviceId", Integer.valueOf(this.sl)).putOpt("source", Integer.valueOf(this.t)).putOpt(bf.ar, Float.valueOf(this.ax)).putOpt("densityDpi", Integer.valueOf(this.ek)).putOpt("scaleDensity", Float.valueOf(this.e)).putOpt(SocializeProtocolConstants.PROTOCOL_KEY_FRIST_TIME, jSONObject2).putOpt("click_area_type", this.f).putOpt("areaType", this.q).putOpt("rectInfo", this.jf).putOpt("click_area_id", this.g);
            int i2 = this.p;
            if (i2 != -1) {
                jSONObject.putOpt("if_shake", Integer.valueOf(i2));
            }
            int i3 = this.x;
            if (i3 != -1) {
                jSONObject.putOpt("if_twist", Integer.valueOf(i3));
            }
            int i4 = this.dw;
            if (i4 != -1) {
                jSONObject.putOpt("dpa_position", Integer.valueOf(i4)).putOpt("dpa_pid", this.c);
            }
            if (this.z) {
                jSONObject.put("referer", "directDownload");
            }
            jSONObject.putOpt("convert_type", Byte.valueOf(this.gi));
            byte b = this.qj;
            if (b != -1) {
                jSONObject.putOpt("biz_type", Byte.valueOf(b));
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private lg(st stVar) {
        this.x = -1;
        this.dw = -1;
        this.qj = (byte) -1;
        this.st = stVar.v;
        this.ix = stVar.sl;
        this.k = stVar.t;
        this.l = stVar.m;
        this.eb = stVar.lg;
        this.re = stVar.dm;
        this.mi = stVar.mi;
        this.dm = stVar.re;
        this.lg = stVar.eb;
        this.m = stVar.k;
        this.v = stVar.ax;
        this.sl = stVar.ek;
        this.t = stVar.e;
        this.ax = stVar.st;
        this.f = stVar.q;
        this.q = stVar.g;
        this.jf = stVar.i;
        this.g = stVar.jf;
        this.ek = stVar.ix;
        this.e = stVar.l;
        this.iy = stVar.f;
        this.i = stVar.iy;
        this.p = stVar.p;
        this.x = stVar.x;
        this.c = stVar.c;
        this.dw = stVar.dw;
        this.z = stVar.gi;
        this.gi = stVar.qj;
        this.qj = stVar.z;
    }
}
