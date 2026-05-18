package com.byazt.tq;

import javax.security.auth.x500.X500Principal;

@com.byazt.od.st(st = {0, 1, 1422, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ix {
    public int eb;
    public final int ix;
    public int k;
    public int l;
    public char[] mi;
    public int re;
    public final String st;

    public ix(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.st = name;
        this.ix = name.length();
    }

    private char eb() {
        int i = this.l + 1;
        this.l = i;
        if (i == this.ix) {
            throw new IllegalStateException("Unexpected end of DN: " + this.st);
        }
        char c = this.mi[i];
        if (c == ' ' || c == '%' || c == '\\' || c == '_' || c == '\"' || c == '#') {
            return c;
        }
        switch (c) {
            case '*':
            case '+':
            case ',':
                return c;
            default:
                switch (c) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        return c;
                    default:
                        return re();
                }
        }
    }

    private String ix() {
        int i = this.l + 1;
        this.l = i;
        this.k = i;
        this.eb = i;
        while (true) {
            int i2 = this.l;
            if (i2 == this.ix) {
                throw new IllegalStateException("Unexpected end of DN: " + this.st);
            }
            char[] cArr = this.mi;
            char c = cArr[i2];
            if (c == '\"') {
                this.l = i2 + 1;
                while (true) {
                    int i3 = this.l;
                    if (i3 >= this.ix || this.mi[i3] != ' ') {
                        break;
                    }
                    this.l = i3 + 1;
                }
                char[] cArr2 = this.mi;
                int i4 = this.k;
                return new String(cArr2, i4, this.eb - i4);
            }
            if (c == '\\') {
                cArr[this.eb] = eb();
            } else {
                cArr[this.eb] = c;
            }
            this.l++;
            this.eb++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x009b, code lost:
    
        return new java.lang.String(r1, r2, r8.re - r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String k() {
        /*
            r8 = this;
            int r0 = r8.l
            r8.k = r0
            r8.eb = r0
        L6:
            int r0 = r8.l
            int r1 = r8.ix
            if (r0 < r1) goto L19
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.mi
            int r2 = r8.k
            int r3 = r8.eb
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L19:
            char[] r1 = r8.mi
            char r2 = r1[r0]
            r3 = 44
            r4 = 43
            r5 = 59
            r6 = 32
            if (r2 == r6) goto L5c
            if (r2 == r5) goto L51
            r5 = 92
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L51
            if (r2 == r3) goto L51
            int r3 = r8.eb
            int r4 = r3 + 1
            r8.eb = r4
            r1[r3] = r2
            int r0 = r0 + 1
            r8.l = r0
            goto L6
        L3e:
            int r0 = r8.eb
            int r2 = r0 + 1
            r8.eb = r2
            char r2 = r8.eb()
            r1[r0] = r2
            int r0 = r8.l
            int r0 = r0 + 1
            r8.l = r0
            goto L6
        L51:
            java.lang.String r0 = new java.lang.String
            int r2 = r8.k
            int r3 = r8.eb
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L5c:
            int r2 = r8.eb
            r8.re = r2
            int r0 = r0 + 1
            r8.l = r0
            int r0 = r2 + 1
            r8.eb = r0
            r1[r2] = r6
        L6a:
            int r0 = r8.l
            int r1 = r8.ix
            if (r0 >= r1) goto L83
            char[] r2 = r8.mi
            char r7 = r2[r0]
            if (r7 != r6) goto L83
            int r1 = r8.eb
            int r7 = r1 + 1
            r8.eb = r7
            r2[r1] = r6
            int r0 = r0 + 1
            r8.l = r0
            goto L6a
        L83:
            if (r0 == r1) goto L8f
            char[] r1 = r8.mi
            char r0 = r1[r0]
            if (r0 == r3) goto L8f
            if (r0 == r4) goto L8f
            if (r0 != r5) goto L6
        L8f:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.mi
            int r2 = r8.k
            int r3 = r8.re
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.tq.ix.k():java.lang.String");
    }

    private String l() {
        int i;
        char[] cArr;
        char c;
        int i2 = this.l;
        if (i2 + 4 >= this.ix) {
            throw new IllegalStateException("Unexpected end of DN: " + this.st);
        }
        this.k = i2;
        this.l = i2 + 1;
        while (true) {
            i = this.l;
            if (i == this.ix || (c = (cArr = this.mi)[i]) == '+' || c == ',' || c == ';') {
                break;
            }
            if (c == ' ') {
                this.eb = i;
                this.l = i + 1;
                while (true) {
                    int i3 = this.l;
                    if (i3 >= this.ix || this.mi[i3] != ' ') {
                        break;
                    }
                    this.l = i3 + 1;
                }
            } else {
                if (c >= 'A' && c <= 'F') {
                    cArr[i] = (char) (c + ' ');
                }
                this.l = i + 1;
            }
        }
        this.eb = i;
        int i4 = this.eb;
        int i5 = this.k;
        int i6 = i4 - i5;
        if (i6 < 5 || (i6 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.st);
        }
        int i7 = i6 / 2;
        byte[] bArr = new byte[i7];
        int i8 = i5 + 1;
        for (int i9 = 0; i9 < i7; i9++) {
            bArr[i9] = (byte) st(i8);
            i8 += 2;
        }
        return new String(this.mi, this.k, i6);
    }

    private char re() {
        int i;
        int i2;
        int st = st(this.l);
        this.l++;
        if (st < 128) {
            return (char) st;
        }
        if (st < 192 || st > 247) {
            return '?';
        }
        if (st <= 223) {
            i = st & 31;
            i2 = 1;
        } else if (st <= 239) {
            i = st & 15;
            i2 = 2;
        } else {
            i = st & 7;
            i2 = 3;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.l;
            int i5 = i4 + 1;
            this.l = i5;
            if (i5 == this.ix || this.mi[i5] != '\\') {
                return '?';
            }
            int i6 = i4 + 2;
            this.l = i6;
            int st2 = st(i6);
            this.l++;
            if ((st2 & 192) != 128) {
                return '?';
            }
            i = (i << 6) + (st2 & 63);
        }
        return (char) i;
    }

    private String st() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        char c;
        int i6;
        int i7;
        char c2;
        char c3;
        while (true) {
            i = this.l;
            i2 = this.ix;
            if (i >= i2 || this.mi[i] != ' ') {
                break;
            }
            this.l = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.k = i;
        this.l = i + 1;
        while (true) {
            i3 = this.l;
            i4 = this.ix;
            if (i3 >= i4 || (c3 = this.mi[i3]) == '=' || c3 == ' ') {
                break;
            }
            this.l = i3 + 1;
        }
        if (i3 >= i4) {
            throw new IllegalStateException("Unexpected end of DN: " + this.st);
        }
        this.eb = i3;
        if (this.mi[i3] == ' ') {
            while (true) {
                i6 = this.l;
                i7 = this.ix;
                if (i6 >= i7 || (c2 = this.mi[i6]) == '=' || c2 != ' ') {
                    break;
                }
                this.l = i6 + 1;
            }
            if (this.mi[i6] != '=' || i6 == i7) {
                throw new IllegalStateException("Unexpected end of DN: " + this.st);
            }
        }
        do {
            i5 = this.l + 1;
            this.l = i5;
            if (i5 >= this.ix) {
                break;
            }
        } while (this.mi[i5] == ' ');
        int i8 = this.eb;
        int i9 = this.k;
        if (i8 - i9 > 4) {
            char[] cArr = this.mi;
            if (cArr[i9 + 3] == '.' && (((c = cArr[i9]) == 'O' || c == 'o') && ((cArr[i9 + 1] == 'I' || cArr[i9 + 1] == 'i') && (cArr[i9 + 2] == 'D' || cArr[i9 + 2] == 'd')))) {
                this.k = i9 + 4;
            }
        }
        char[] cArr2 = this.mi;
        int i10 = this.k;
        return new String(cArr2, i10, i8 - i10);
    }

    private int st(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.ix) {
            char[] cArr = this.mi;
            char c = cArr[i];
            if (c >= '0' && c <= '9') {
                i2 = c - '0';
            } else if (c >= 'a' && c <= 'f') {
                i2 = c - 'W';
            } else {
                if (c < 'A' || c > 'F') {
                    throw new IllegalStateException("Malformed DN: " + this.st);
                }
                i2 = c - '7';
            }
            char c2 = cArr[i4];
            if (c2 >= '0' && c2 <= '9') {
                i3 = c2 - '0';
            } else if (c2 >= 'a' && c2 <= 'f') {
                i3 = c2 - 'W';
            } else {
                if (c2 < 'A' || c2 > 'F') {
                    throw new IllegalStateException("Malformed DN: " + this.st);
                }
                i3 = c2 - '7';
            }
            return (i2 << 4) + i3;
        }
        throw new IllegalStateException("Malformed DN: " + this.st);
    }

    public String st(String str) {
        String ix;
        this.l = 0;
        this.k = 0;
        this.eb = 0;
        this.re = 0;
        this.mi = this.st.toCharArray();
        String st = st();
        if (st == null) {
            return null;
        }
        do {
            int i = this.l;
            if (i == this.ix) {
                return null;
            }
            char c = this.mi[i];
            if (c == '\"') {
                ix = ix();
            } else if (c == '#') {
                ix = l();
            } else if (c != '+' && c != ',' && c != ';') {
                ix = k();
            } else {
                ix = "";
            }
            if (str.equalsIgnoreCase(st)) {
                return ix;
            }
            int i2 = this.l;
            if (i2 >= this.ix) {
                return null;
            }
            char c2 = this.mi[i2];
            if (c2 != ',' && c2 != ';' && c2 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.st);
            }
            this.l = i2 + 1;
            st = st();
        } while (st != null);
        throw new IllegalStateException("Malformed DN: " + this.st);
    }
}
