package com.byazt.gq;

import com.byazt.gq.f;
import java.net.URL;

@com.byazt.od.st(st = {0, 1, 277, 25})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class dw {
    public final Object eb;
    public final String ix;
    public final gi k;
    public final f l;
    public volatile k mi;
    public qj re;
    public final q st;

    @com.byazt.od.st(st = {0, 1, 277, 958})
    public static class st {
        public Object eb;
        public String ix;
        public gi k;
        public f.st l;
        public qj re;
        public q st;

        public st() {
            this.ix = "GET";
            this.l = new f.st();
        }

        public st delete(gi giVar) {
            return st("DELETE", giVar);
        }

        public st ix(String str, String str2) {
            this.l.st(str, str2);
            return this;
        }

        public st st(q qVar) {
            if (qVar == null) {
                throw new NullPointerException("url == null");
            }
            this.st = qVar;
            return this;
        }

        public st delete() {
            return delete(com.byazt.jj.l.k);
        }

        public st ix(String str) {
            this.l.ix(str);
            return this;
        }

        public st st(String str) {
            if (str != null) {
                if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                    str = "http:" + str.substring(3);
                } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    str = "https:" + str.substring(4);
                }
                q eb = q.eb(str);
                if (eb != null) {
                    return st(eb);
                }
                throw new IllegalArgumentException("unexpected url: ".concat(String.valueOf(str)));
            }
            throw new NullPointerException("url == null");
        }

        public st(dw dwVar) {
            this.st = dwVar.st;
            this.ix = dwVar.ix;
            this.k = dwVar.k;
            this.eb = dwVar.eb;
            this.l = dwVar.l.ix();
            this.re = dwVar.re;
        }

        public st st(URL url) {
            if (url != null) {
                q st = q.st(url);
                if (st != null) {
                    return st(st);
                }
                throw new IllegalArgumentException("unexpected url: ".concat(String.valueOf(url)));
            }
            throw new NullPointerException("url == null");
        }

        public st st(String str, String str2) {
            this.l.l(str, str2);
            return this;
        }

        public st st(f fVar) {
            this.l = fVar.ix();
            return this;
        }

        public st st(k kVar) {
            String kVar2 = kVar.toString();
            return kVar2.isEmpty() ? ix("Cache-Control") : st("Cache-Control", kVar2);
        }

        public st st(String str, gi giVar) {
            if (str != null) {
                if (str.length() == 0) {
                    throw new IllegalArgumentException("method.length() == 0");
                }
                if (giVar != null && !com.byazt.dt.re.l(str)) {
                    throw new IllegalArgumentException("method " + str + " must not have a request body.");
                }
                if (giVar == null && com.byazt.dt.re.ix(str)) {
                    throw new IllegalArgumentException("method " + str + " must have a request body.");
                }
                this.ix = str;
                this.k = giVar;
                return this;
            }
            throw new NullPointerException("method == null");
        }

        public st st(Object obj) {
            this.eb = obj;
            return this;
        }

        public dw st() {
            if (this.st != null) {
                return new dw(this);
            }
            throw new IllegalStateException("url == null");
        }
    }

    public dw(st stVar) {
        this.st = stVar.st;
        this.ix = stVar.ix;
        this.l = stVar.l.st();
        this.k = stVar.k;
        Object obj = stVar.eb;
        this.eb = obj == null ? this : obj;
        qj qjVar = stVar.re;
        if (qjVar != null) {
            this.re = qjVar;
        } else {
            this.re = new qj();
        }
    }

    public boolean dm() {
        return this.st.k();
    }

    public Object eb() {
        return this.eb;
    }

    public String ix() {
        return this.ix;
    }

    public gi k() {
        return this.k;
    }

    public f l() {
        return this.l;
    }

    public k mi() {
        k kVar = this.mi;
        if (kVar != null) {
            return kVar;
        }
        k st2 = k.st(this.l);
        this.mi = st2;
        return st2;
    }

    public st re() {
        return new st(this);
    }

    public q st() {
        return this.st;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.ix);
        sb.append(", url=");
        sb.append(this.st);
        sb.append(", tag=");
        Object obj = this.eb;
        if (obj == this) {
            obj = null;
        }
        sb.append(obj);
        sb.append('}');
        return sb.toString();
    }

    public String st(String str) {
        return this.l.st(str);
    }
}
