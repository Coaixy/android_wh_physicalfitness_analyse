package com.hihonor.secure.android.common.ssl.hostname;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.security.auth.x500.X500Principal;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private final String T;
    private int U;
    private int V;
    private char[] W;
    private int end;
    private final int length;
    private int pos;

    public a(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.T = name;
        this.length = name.length();
    }

    private int a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 >= this.length) {
            throw new IllegalStateException("Malformed DN: " + this.T);
        }
        char[] cArr = this.W;
        char c = cArr[i];
        if (c >= '0' && c <= '9') {
            i2 = c - '0';
        } else if (c >= 'a' && c <= 'f') {
            i2 = c - 'W';
        } else {
            if (c < 'A' || c > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.T);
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
                throw new IllegalStateException("Malformed DN: " + this.T);
            }
            i3 = c2 - '7';
        }
        return (i2 << 4) + i3;
    }

    private String e() {
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        int i6;
        char c2;
        char c3;
        while (true) {
            i = this.pos;
            i2 = this.length;
            if (i >= i2 || this.W[i] != ' ') {
                break;
            }
            this.pos = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.U = i;
        this.pos = i + 1;
        while (true) {
            i3 = this.pos;
            i4 = this.length;
            if (i3 >= i4 || (c3 = this.W[i3]) == '=' || c3 == ' ') {
                break;
            }
            this.pos = i3 + 1;
        }
        if (i3 >= i4) {
            throw new IllegalStateException("Unexpected end of DN: " + this.T);
        }
        this.end = i3;
        if (this.W[i3] == ' ') {
            while (true) {
                i5 = this.pos;
                i6 = this.length;
                if (i5 >= i6 || (c2 = this.W[i5]) == '=' || c2 != ' ') {
                    break;
                }
                this.pos = i5 + 1;
            }
            if (this.W[i5] != '=' || i5 == i6) {
                throw new IllegalStateException("Unexpected end of DN: " + this.T);
            }
        }
        this.pos++;
        while (true) {
            int i7 = this.pos;
            if (i7 >= this.length || this.W[i7] != ' ') {
                break;
            }
            this.pos = i7 + 1;
        }
        int i8 = this.end;
        int i9 = this.U;
        if (i8 - i9 > 4) {
            char[] cArr = this.W;
            if (cArr[i9 + 3] == '.' && (((c = cArr[i9]) == 'O' || c == 'o') && ((cArr[i9 + 1] == 'I' || cArr[i9 + 1] == 'i') && (cArr[i9 + 2] == 'D' || cArr[i9 + 2] == 'd')))) {
                this.U = i9 + 4;
            }
        }
        char[] cArr2 = this.W;
        int i10 = this.U;
        return new String(cArr2, i10, i8 - i10);
    }

    private String f() {
        int i = this.pos + 1;
        this.pos = i;
        this.U = i;
        this.end = i;
        while (true) {
            int i2 = this.pos;
            if (i2 == this.length) {
                throw new IllegalStateException("Unexpected end of DN: " + this.T);
            }
            char[] cArr = this.W;
            char c = cArr[i2];
            if (c == '\"') {
                this.pos = i2 + 1;
                while (true) {
                    int i3 = this.pos;
                    if (i3 >= this.length || this.W[i3] != ' ') {
                        break;
                    }
                    this.pos = i3 + 1;
                }
                char[] cArr2 = this.W;
                int i4 = this.U;
                return new String(cArr2, i4, this.end - i4);
            }
            if (c == '\\') {
                cArr[this.end] = i();
            } else {
                cArr[this.end] = c;
            }
            this.pos++;
            this.end++;
        }
    }

    private String g() {
        int i;
        char[] cArr;
        char c;
        int i2 = this.pos;
        if (i2 + 4 >= this.length) {
            throw new IllegalStateException("Unexpected end of DN: " + this.T);
        }
        this.U = i2;
        this.pos = i2 + 1;
        while (true) {
            i = this.pos;
            if (i == this.length || (c = (cArr = this.W)[i]) == '+' || c == ',' || c == ';') {
                break;
            }
            if (c == ' ') {
                this.end = i;
                this.pos = i + 1;
                while (true) {
                    int i3 = this.pos;
                    if (i3 >= this.length || this.W[i3] != ' ') {
                        break;
                    }
                    this.pos = i3 + 1;
                }
            } else {
                if (c >= 'A' && c <= 'F') {
                    cArr[i] = (char) (c + ' ');
                }
                this.pos = i + 1;
            }
        }
        this.end = i;
        int i4 = this.end;
        int i5 = this.U;
        int i6 = i4 - i5;
        if (i6 < 5 || (i6 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.T);
        }
        int i7 = i6 / 2;
        byte[] bArr = new byte[i7];
        int i8 = i5 + 1;
        for (byte b = 0; b < i7; b = (byte) (b + 1)) {
            bArr[b] = (byte) a(i8);
            i8 += 2;
        }
        return new String(this.W, this.U, i6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x009b, code lost:
    
        return new java.lang.String(r1, r2, r8.V - r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String h() {
        /*
            r8 = this;
            int r0 = r8.pos
            r8.U = r0
            r8.end = r0
        L6:
            int r0 = r8.pos
            int r1 = r8.length
            if (r0 < r1) goto L19
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.W
            int r2 = r8.U
            int r3 = r8.end
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L19:
            char[] r1 = r8.W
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
            int r3 = r8.end
            int r4 = r3 + 1
            r8.end = r4
            r1[r3] = r2
            int r0 = r0 + 1
            r8.pos = r0
            goto L6
        L3e:
            int r0 = r8.end
            int r2 = r0 + 1
            r8.end = r2
            char r2 = r8.i()
            r1[r0] = r2
            int r0 = r8.pos
            int r0 = r0 + 1
            r8.pos = r0
            goto L6
        L51:
            java.lang.String r0 = new java.lang.String
            int r2 = r8.U
            int r3 = r8.end
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L5c:
            int r2 = r8.end
            r8.V = r2
            int r0 = r0 + 1
            r8.pos = r0
            int r0 = r2 + 1
            r8.end = r0
            r1[r2] = r6
        L6a:
            int r0 = r8.pos
            int r1 = r8.length
            if (r0 >= r1) goto L83
            char[] r2 = r8.W
            char r7 = r2[r0]
            if (r7 != r6) goto L83
            int r1 = r8.end
            int r7 = r1 + 1
            r8.end = r7
            r2[r1] = r6
            int r0 = r0 + 1
            r8.pos = r0
            goto L6a
        L83:
            if (r0 == r1) goto L8f
            char[] r1 = r8.W
            char r0 = r1[r0]
            if (r0 == r3) goto L8f
            if (r0 == r4) goto L8f
            if (r0 != r5) goto L6
        L8f:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.W
            int r2 = r8.U
            int r3 = r8.V
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.secure.android.common.ssl.hostname.a.h():java.lang.String");
    }

    private char i() {
        int i = this.pos + 1;
        this.pos = i;
        if (i == this.length) {
            throw new IllegalStateException("Unexpected end of DN: " + this.T);
        }
        char c = this.W[i];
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
                        return j();
                }
        }
    }

    private char j() {
        int i;
        byte b;
        int a2 = a(this.pos);
        this.pos++;
        if (a2 < 128) {
            return (char) a2;
        }
        if (a2 < 192 || a2 > 247) {
            return '?';
        }
        if (a2 <= 223) {
            i = a2 & 31;
            b = 1;
        } else if (a2 <= 239) {
            i = a2 & 15;
            b = 2;
        } else {
            i = a2 & 7;
            b = 3;
        }
        for (byte b2 = 0; b2 < b; b2 = (byte) (b2 + 1)) {
            int i2 = this.pos;
            int i3 = i2 + 1;
            this.pos = i3;
            if (i3 == this.length || this.W[i3] != '\\') {
                return '?';
            }
            int i4 = i2 + 2;
            this.pos = i4;
            int a3 = a(i4);
            this.pos++;
            if ((a3 & 192) != 128) {
                return '?';
            }
            i = (i << 6) + (a3 & 63);
        }
        return (char) i;
    }

    public String findMostSpecific(String str) {
        this.pos = 0;
        this.U = 0;
        this.end = 0;
        this.V = 0;
        this.W = this.T.toCharArray();
        String e = e();
        if (e == null) {
            return null;
        }
        do {
            int i = this.pos;
            if (i == this.length) {
                return null;
            }
            char c = this.W[i];
            String h = c != '\"' ? c != '#' ? (c == '+' || c == ',' || c == ';') ? "" : h() : g() : f();
            if (str.equalsIgnoreCase(e)) {
                return h;
            }
            int i2 = this.pos;
            if (i2 >= this.length) {
                return null;
            }
            char c2 = this.W[i2];
            if (c2 != ',' && c2 != ';' && c2 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.T);
            }
            this.pos = i2 + 1;
            e = e();
        } while (e != null);
        throw new IllegalStateException("Malformed DN: " + this.T);
    }

    public List<String> a(String str) {
        String f;
        this.pos = 0;
        this.U = 0;
        this.end = 0;
        this.V = 0;
        this.W = this.T.toCharArray();
        List<String> emptyList = Collections.emptyList();
        String e = e();
        if (e == null) {
            return emptyList;
        }
        do {
            int i = this.pos;
            if (i < this.length) {
                char c = this.W[i];
                if (c == '\"') {
                    f = f();
                } else if (c == '#') {
                    f = g();
                } else if (c != '+' && c != ',' && c != ';') {
                    f = h();
                } else {
                    f = "";
                }
                if (str.equalsIgnoreCase(e)) {
                    if (emptyList.isEmpty()) {
                        emptyList = new ArrayList<>();
                    }
                    emptyList.add(f);
                }
                int i2 = this.pos;
                if (i2 < this.length) {
                    char c2 = this.W[i2];
                    if (c2 != ',' && c2 != ';' && c2 != '+') {
                        throw new IllegalStateException("Malformed DN: " + this.T);
                    }
                    this.pos = i2 + 1;
                    e = e();
                }
            }
            return emptyList;
        } while (e != null);
        throw new IllegalStateException("Malformed DN: " + this.T);
    }
}
