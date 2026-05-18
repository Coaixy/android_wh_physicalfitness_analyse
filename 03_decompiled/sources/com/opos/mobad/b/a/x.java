package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class x extends com.heytap.nearx.a.a.b<x, a> {
    public static final com.heytap.nearx.a.a.e<x> c = new b();
    public static final Integer d = 3000;
    public static final Integer e = Integer.valueOf(com.xiaomi.onetrack.g.b.b);
    public static final Integer f = 30;
    public static final Integer g = 2000;
    public static final Boolean h = Boolean.TRUE;
    public static final Integer i = 30;
    public static final Integer j = 1000;
    public static final Integer k = 0;
    public static final Integer l = 0;
    public static final Integer m = 0;
    public static final Integer n = 0;
    public static final Integer o = 0;
    public static final Integer p = 0;
    private static final long serialVersionUID = 0;
    public final Integer A;
    public final Integer B;
    public final Integer C;
    public final Integer q;
    public final Integer r;
    public final Integer s;
    public final Integer t;
    public final Boolean u;
    public final Integer v;
    public final Integer w;
    public final Integer x;
    public final Integer y;
    public final Integer z;

    public static final class a extends b.a<x, a> {
        public Integer c;
        public Integer d;
        public Integer e;
        public Integer f;
        public Boolean g;
        public Integer h;
        public Integer i;
        public Integer j;
        public Integer k;
        public Integer l;
        public Integer m;
        public Integer n;
        public Integer o;

        public a a(Boolean bool) {
            this.g = bool;
            return this;
        }

        public a b(Integer num) {
            this.d = num;
            return this;
        }

        public a c(Integer num) {
            this.e = num;
            return this;
        }

        public a d(Integer num) {
            this.f = num;
            return this;
        }

        public a e(Integer num) {
            this.h = num;
            return this;
        }

        public a f(Integer num) {
            this.i = num;
            return this;
        }

        public a g(Integer num) {
            this.j = num;
            return this;
        }

        public a h(Integer num) {
            this.k = num;
            return this;
        }

        public a i(Integer num) {
            this.l = num;
            return this;
        }

        public a j(Integer num) {
            this.m = num;
            return this;
        }

        public a k(Integer num) {
            this.n = num;
            return this;
        }

        public a l(Integer num) {
            this.o = num;
            return this;
        }

        public a a(Integer num) {
            this.c = num;
            return this;
        }

        public x b() {
            return new x(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, super.a());
        }
    }

    public x(Integer num, Integer num2, Integer num3, Integer num4, Boolean bool, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, ByteString byteString) {
        super(c, byteString);
        this.q = num;
        this.r = num2;
        this.s = num3;
        this.t = num4;
        this.u = bool;
        this.v = num5;
        this.w = num6;
        this.x = num7;
        this.y = num8;
        this.z = num9;
        this.A = num10;
        this.B = num11;
        this.C = num12;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.q != null) {
            sb.append(", shakeSensorTime=");
            sb.append(this.q);
        }
        if (this.r != null) {
            sb.append(", shakeSensorDiff=");
            sb.append(this.r);
        }
        if (this.s != null) {
            sb.append(", tiltAngle=");
            sb.append(this.s);
        }
        if (this.t != null) {
            sb.append(", tiltTime=");
            sb.append(this.t);
        }
        if (this.u != null) {
            sb.append(", isBidirectionalTilt=");
            sb.append(this.u);
        }
        if (this.v != null) {
            sb.append(", forwardAngle=");
            sb.append(this.v);
        }
        if (this.w != null) {
            sb.append(", forwardTime=");
            sb.append(this.w);
        }
        if (this.x != null) {
            sb.append(", upSlideDistance=");
            sb.append(this.x);
        }
        if (this.y != null) {
            sb.append(", fullScreenSlideDistance=");
            sb.append(this.y);
        }
        if (this.z != null) {
            sb.append(", shakeAndUpSlideSensorTime=");
            sb.append(this.z);
        }
        if (this.A != null) {
            sb.append(", shakeAndUpSlideSensorDiff=");
            sb.append(this.A);
        }
        if (this.B != null) {
            sb.append(", shakeAndUpSlideDistance=");
            sb.append(this.B);
        }
        if (this.C != null) {
            sb.append(", slideLayerDistance=");
            sb.append(this.C);
        }
        StringBuilder replace = sb.replace(0, 2, "InteractionSensor{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<x> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, x.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(x xVar) {
            Integer num = xVar.q;
            int a2 = num != null ? com.heytap.nearx.a.a.e.d.a(1, (int) num) : 0;
            Integer num2 = xVar.r;
            int a3 = a2 + (num2 != null ? com.heytap.nearx.a.a.e.d.a(2, (int) num2) : 0);
            Integer num3 = xVar.s;
            int a4 = a3 + (num3 != null ? com.heytap.nearx.a.a.e.d.a(3, (int) num3) : 0);
            Integer num4 = xVar.t;
            int a5 = a4 + (num4 != null ? com.heytap.nearx.a.a.e.d.a(4, (int) num4) : 0);
            Boolean bool = xVar.u;
            int a6 = a5 + (bool != null ? com.heytap.nearx.a.a.e.c.a(5, (int) bool) : 0);
            Integer num5 = xVar.v;
            int a7 = a6 + (num5 != null ? com.heytap.nearx.a.a.e.d.a(6, (int) num5) : 0);
            Integer num6 = xVar.w;
            int a8 = a7 + (num6 != null ? com.heytap.nearx.a.a.e.d.a(7, (int) num6) : 0);
            Integer num7 = xVar.x;
            int a9 = a8 + (num7 != null ? com.heytap.nearx.a.a.e.d.a(8, (int) num7) : 0);
            Integer num8 = xVar.y;
            int a10 = a9 + (num8 != null ? com.heytap.nearx.a.a.e.d.a(9, (int) num8) : 0);
            Integer num9 = xVar.z;
            int a11 = a10 + (num9 != null ? com.heytap.nearx.a.a.e.d.a(10, (int) num9) : 0);
            Integer num10 = xVar.A;
            int a12 = a11 + (num10 != null ? com.heytap.nearx.a.a.e.d.a(11, (int) num10) : 0);
            Integer num11 = xVar.B;
            int a13 = a12 + (num11 != null ? com.heytap.nearx.a.a.e.d.a(12, (int) num11) : 0);
            Integer num12 = xVar.C;
            return a13 + (num12 != null ? com.heytap.nearx.a.a.e.d.a(13, (int) num12) : 0) + xVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public x a(com.heytap.nearx.a.a.f fVar) throws IOException {
            a aVar = new a();
            long a2 = fVar.a();
            while (true) {
                int b = fVar.b();
                if (b == -1) {
                    fVar.a(a2);
                    return aVar.b();
                }
                switch (b) {
                    case 1:
                        aVar.a(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 2:
                        aVar.b(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 3:
                        aVar.c(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 4:
                        aVar.d(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 5:
                        aVar.a(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 6:
                        aVar.e(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 7:
                        aVar.f(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 8:
                        aVar.g(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 9:
                        aVar.h(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 10:
                        aVar.i(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 11:
                        aVar.j(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 12:
                        aVar.k(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 13:
                        aVar.l(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    default:
                        com.heytap.nearx.a.a.a c = fVar.c();
                        aVar.a(b, c, c.a().a(fVar));
                        break;
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, x xVar) throws IOException {
            Integer num = xVar.q;
            if (num != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 1, num);
            }
            Integer num2 = xVar.r;
            if (num2 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 2, num2);
            }
            Integer num3 = xVar.s;
            if (num3 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 3, num3);
            }
            Integer num4 = xVar.t;
            if (num4 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 4, num4);
            }
            Boolean bool = xVar.u;
            if (bool != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 5, bool);
            }
            Integer num5 = xVar.v;
            if (num5 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 6, num5);
            }
            Integer num6 = xVar.w;
            if (num6 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 7, num6);
            }
            Integer num7 = xVar.x;
            if (num7 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 8, num7);
            }
            Integer num8 = xVar.y;
            if (num8 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 9, num8);
            }
            Integer num9 = xVar.z;
            if (num9 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 10, num9);
            }
            Integer num10 = xVar.A;
            if (num10 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 11, num10);
            }
            Integer num11 = xVar.B;
            if (num11 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 12, num11);
            }
            Integer num12 = xVar.C;
            if (num12 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 13, num12);
            }
            gVar.a(xVar.a());
        }
    }
}
