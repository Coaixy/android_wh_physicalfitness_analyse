package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.Base64;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class JSONScanner extends JSONLexerBase {
    private static boolean isAndroid = ASMUtils.isAndroid();
    protected static final char[] typeFieldName = ("\"" + JSON.DEFAULT_TYPE_KEY + "\":\"").toCharArray();
    public final int ISO8601_LEN_0;
    public final int ISO8601_LEN_1;
    public final int ISO8601_LEN_2;
    private final String text;

    public JSONScanner(String str) {
        this(str, JSON.DEFAULT_PARSER_FEATURE);
    }

    public static boolean charArrayCompare(String str, int i, char[] cArr) {
        int length = cArr.length;
        if (length + i > str.length()) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (cArr[i2] != str.charAt(i + i2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkDate(char c, char c2, char c3, char c4, char c5, char c6, int i, int i2) {
        if ((c == '1' || c == '2') && c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9') {
            if (c5 == '0') {
                if (c6 < '1' || c6 > '9') {
                    return false;
                }
            } else if (c5 != '1' || (c6 != '0' && c6 != '1' && c6 != '2')) {
                return false;
            }
            if (i == 48) {
                return i2 >= 49 && i2 <= 57;
            }
            if (i != 49 && i != 50) {
                return i == 51 && (i2 == 48 || i2 == 49);
            }
            if (i2 >= 48 && i2 <= 57) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x001d, code lost:
    
        if (r6 <= '4') goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean checkTime(char r5, char r6, char r7, char r8, char r9, char r10) {
        /*
            r4 = this;
            r0 = 57
            r1 = 0
            r2 = 48
            if (r5 != r2) goto Lc
            if (r6 < r2) goto Lb
            if (r6 <= r0) goto L20
        Lb:
            return r1
        Lc:
            r3 = 49
            if (r5 != r3) goto L15
            if (r6 < r2) goto L14
            if (r6 <= r0) goto L20
        L14:
            return r1
        L15:
            r3 = 50
            if (r5 != r3) goto L42
            if (r6 < r2) goto L42
            r5 = 52
            if (r6 <= r5) goto L20
            goto L42
        L20:
            r5 = 54
            r6 = 53
            if (r7 < r2) goto L2d
            if (r7 > r6) goto L2d
            if (r8 < r2) goto L2c
            if (r8 <= r0) goto L32
        L2c:
            return r1
        L2d:
            if (r7 != r5) goto L42
            if (r8 == r2) goto L32
            return r1
        L32:
            if (r9 < r2) goto L3b
            if (r9 > r6) goto L3b
            if (r10 < r2) goto L3a
            if (r10 <= r0) goto L40
        L3a:
            return r1
        L3b:
            if (r9 != r5) goto L42
            if (r10 == r2) goto L40
            return r1
        L40:
            r5 = 1
            return r5
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.checkTime(char, char, char, char, char, char):boolean");
    }

    private void setCalendar(char c, char c2, char c3, char c4, char c5, char c6, char c7, char c8) {
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault(), Locale.getDefault());
        this.calendar = calendar;
        int[] iArr = JSONLexerBase.digits;
        int i = (iArr[c] * 1000) + (iArr[c2] * 100) + (iArr[c3] * 10) + iArr[c4];
        int i2 = ((iArr[c5] * 10) + iArr[c6]) - 1;
        int i3 = (iArr[c7] * 10) + iArr[c8];
        calendar.set(1, i);
        this.calendar.set(2, i2);
        this.calendar.set(5, i3);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String addSymbol(int i, int i2, int i3, SymbolTable symbolTable) {
        return symbolTable.addSymbol(this.text, i, i2, i3);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void arrayCopy(int i, char[] cArr, int i2, int i3) {
        this.text.getChars(i, i3 + i, cArr, i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public byte[] bytesValue() {
        return Base64.decodeFast(this.text, this.np + 1, this.sp);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char charAt(int i) {
        if (i >= this.text.length()) {
            return (char) 26;
        }
        return this.text.charAt(i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void copyTo(int i, int i2, char[] cArr) {
        this.text.getChars(i, i2 + i, cArr, 0);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char doNext() {
        int i = this.bp + 1;
        this.bp = i;
        char charAt = charAt(i);
        this.ch = charAt;
        return charAt;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final int indexOf(char c, int i) {
        return this.text.indexOf(c, i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean isEOF() {
        if (this.bp != this.text.length()) {
            return this.ch == 26 && this.bp + 1 == this.text.length();
        }
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String numberString() {
        char charAt = charAt((this.np + this.sp) - 1);
        int i = this.sp;
        if (charAt == 'L' || charAt == 'S' || charAt == 'B' || charAt == 'F' || charAt == 'D') {
            i--;
        }
        return subString(this.np, i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean scanFieldBoolean(char[] cArr) {
        char charAt;
        boolean z;
        this.matchStat = 0;
        if (!charArrayCompare(this.text, this.bp, cArr)) {
            this.matchStat = -2;
            return false;
        }
        int length = this.bp + cArr.length;
        int i = length + 1;
        char charAt2 = charAt(length);
        if (charAt2 == 't') {
            int i2 = length + 2;
            if (charAt(i) != 'r') {
                this.matchStat = -1;
                return false;
            }
            int i3 = length + 3;
            if (charAt(i2) != 'u') {
                this.matchStat = -1;
                return false;
            }
            int i4 = length + 4;
            if (charAt(i3) != 'e') {
                this.matchStat = -1;
                return false;
            }
            this.bp = i4;
            charAt = charAt(i4);
            z = true;
        } else {
            if (charAt2 != 'f') {
                this.matchStat = -1;
                return false;
            }
            int i5 = length + 2;
            if (charAt(i) != 'a') {
                this.matchStat = -1;
                return false;
            }
            int i6 = length + 3;
            if (charAt(i5) != 'l') {
                this.matchStat = -1;
                return false;
            }
            int i7 = length + 4;
            if (charAt(i6) != 's') {
                this.matchStat = -1;
                return false;
            }
            int i8 = length + 5;
            if (charAt(i7) != 'e') {
                this.matchStat = -1;
                return false;
            }
            this.bp = i8;
            charAt = charAt(i8);
            z = false;
        }
        if (charAt == ',') {
            int i9 = this.bp + 1;
            this.bp = i9;
            this.ch = charAt(i9);
            this.matchStat = 3;
            this.token = 16;
        } else {
            if (charAt != '}') {
                this.matchStat = -1;
                return false;
            }
            int i10 = this.bp + 1;
            this.bp = i10;
            char charAt3 = charAt(i10);
            if (charAt3 == ',') {
                this.token = 16;
                int i11 = this.bp + 1;
                this.bp = i11;
                this.ch = charAt(i11);
            } else if (charAt3 == ']') {
                this.token = 15;
                int i12 = this.bp + 1;
                this.bp = i12;
                this.ch = charAt(i12);
            } else if (charAt3 == '}') {
                this.token = 13;
                int i13 = this.bp + 1;
                this.bp = i13;
                this.ch = charAt(i13);
            } else {
                if (charAt3 != 26) {
                    this.matchStat = -1;
                    return false;
                }
                this.token = 20;
            }
            this.matchStat = 4;
        }
        return z;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int scanFieldInt(char[] cArr) {
        char charAt;
        this.matchStat = 0;
        int i = this.bp;
        char c = this.ch;
        if (!charArrayCompare(this.text, i, cArr)) {
            this.matchStat = -2;
            return 0;
        }
        int length = this.bp + cArr.length;
        int i2 = length + 1;
        char charAt2 = charAt(length);
        if (charAt2 < '0' || charAt2 > '9') {
            this.matchStat = -1;
            return 0;
        }
        int i3 = JSONLexerBase.digits[charAt2];
        while (true) {
            int i4 = i2 + 1;
            charAt = charAt(i2);
            if (charAt < '0' || charAt > '9') {
                break;
            }
            i3 = (i3 * 10) + JSONLexerBase.digits[charAt];
            i2 = i4;
        }
        if (charAt == '.') {
            this.matchStat = -1;
            return 0;
        }
        this.bp = i2;
        if (i3 < 0) {
            this.matchStat = -1;
            return 0;
        }
        if (charAt == ',') {
            int i5 = i2 + 1;
            this.bp = i5;
            this.ch = charAt(i5);
            this.matchStat = 3;
            this.token = 16;
            return i3;
        }
        if (charAt == '}') {
            int i6 = i2 + 1;
            this.bp = i6;
            char charAt3 = charAt(i6);
            if (charAt3 == ',') {
                this.token = 16;
                int i7 = this.bp + 1;
                this.bp = i7;
                this.ch = charAt(i7);
            } else if (charAt3 == ']') {
                this.token = 15;
                int i8 = this.bp + 1;
                this.bp = i8;
                this.ch = charAt(i8);
            } else if (charAt3 == '}') {
                this.token = 13;
                int i9 = this.bp + 1;
                this.bp = i9;
                this.ch = charAt(i9);
            } else {
                if (charAt3 != 26) {
                    this.bp = i;
                    this.ch = c;
                    this.matchStat = -1;
                    return 0;
                }
                this.token = 20;
            }
            this.matchStat = 4;
        }
        return i3;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public long scanFieldLong(char[] cArr) {
        char charAt;
        this.matchStat = 0;
        int i = this.bp;
        char c = this.ch;
        if (!charArrayCompare(this.text, i, cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = this.bp + cArr.length;
        int i2 = length + 1;
        char charAt2 = charAt(length);
        if (charAt2 < '0' || charAt2 > '9') {
            this.bp = i;
            this.ch = c;
            this.matchStat = -1;
            return 0L;
        }
        long j = JSONLexerBase.digits[charAt2];
        while (true) {
            int i3 = i2 + 1;
            charAt = charAt(i2);
            if (charAt < '0' || charAt > '9') {
                break;
            }
            j = (j * 10) + JSONLexerBase.digits[charAt];
            i2 = i3;
        }
        if (charAt == '.') {
            this.matchStat = -1;
            return 0L;
        }
        this.bp = i2;
        if (j < 0) {
            this.bp = i;
            this.ch = c;
            this.matchStat = -1;
            return 0L;
        }
        if (charAt == ',') {
            int i4 = i2 + 1;
            this.bp = i4;
            this.ch = charAt(i4);
            this.matchStat = 3;
            this.token = 16;
            return j;
        }
        if (charAt != '}') {
            this.matchStat = -1;
            return 0L;
        }
        int i5 = i2 + 1;
        this.bp = i5;
        char charAt3 = charAt(i5);
        if (charAt3 == ',') {
            this.token = 16;
            int i6 = this.bp + 1;
            this.bp = i6;
            this.ch = charAt(i6);
        } else if (charAt3 == ']') {
            this.token = 15;
            int i7 = this.bp + 1;
            this.bp = i7;
            this.ch = charAt(i7);
        } else if (charAt3 == '}') {
            this.token = 13;
            int i8 = this.bp + 1;
            this.bp = i8;
            this.ch = charAt(i8);
        } else {
            if (charAt3 != 26) {
                this.bp = i;
                this.ch = c;
                this.matchStat = -1;
                return 0L;
            }
            this.token = 20;
        }
        this.matchStat = 4;
        return j;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String scanFieldString(char[] cArr) {
        this.matchStat = 0;
        int i = this.bp;
        char c = this.ch;
        if (!charArrayCompare(this.text, i, cArr)) {
            this.matchStat = -2;
            return stringDefaultValue();
        }
        int length = this.bp + cArr.length;
        int i2 = length + 1;
        if (charAt(length) != '\"') {
            this.matchStat = -1;
            return stringDefaultValue();
        }
        int indexOf = this.text.indexOf(34, i2);
        if (indexOf == -1) {
            throw new JSONException("unclosed str");
        }
        String subString = subString(i2, indexOf - i2);
        for (int i3 = 0; i3 < subString.length(); i3++) {
            if (subString.charAt(i3) == '\\') {
                this.matchStat = -1;
                return stringDefaultValue();
            }
        }
        int i4 = indexOf + 1;
        this.bp = i4;
        char charAt = charAt(i4);
        this.ch = charAt;
        if (charAt == ',') {
            int i5 = this.bp + 1;
            this.bp = i5;
            this.ch = charAt(i5);
            this.matchStat = 3;
            return subString;
        }
        if (charAt != '}') {
            this.matchStat = -1;
            return stringDefaultValue();
        }
        int i6 = this.bp + 1;
        this.bp = i6;
        char charAt2 = charAt(i6);
        if (charAt2 == ',') {
            this.token = 16;
            int i7 = this.bp + 1;
            this.bp = i7;
            this.ch = charAt(i7);
        } else if (charAt2 == ']') {
            this.token = 15;
            int i8 = this.bp + 1;
            this.bp = i8;
            this.ch = charAt(i8);
        } else if (charAt2 == '}') {
            this.token = 13;
            int i9 = this.bp + 1;
            this.bp = i9;
            this.ch = charAt(i9);
        } else {
            if (charAt2 != 26) {
                this.bp = i;
                this.ch = c;
                this.matchStat = -1;
                return stringDefaultValue();
            }
            this.token = 20;
        }
        this.matchStat = 4;
        return subString;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        r10.add(subString(r0, (r3 - r0) - 1));
        r0 = r9 + 2;
        r2 = charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006f, code lost:
    
        if (r2 != ',') goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        r0 = charAt(r0);
        r0 = r9 + 3;
        r9 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        if (r2 != ']') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
    
        r9 = r9 + 3;
        r0 = charAt(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0089, code lost:
    
        if (com.alibaba.fastjson.parser.JSONLexerBase.isWhitespace(r0) == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
    
        r0 = charAt(r9);
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0095, code lost:
    
        r8.bp = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0097, code lost:
    
        if (r0 != ',') goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0099, code lost:
    
        r8.ch = charAt(r9);
        r8.matchStat = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a1, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a4, code lost:
    
        if (r0 != '}') goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a6, code lost:
    
        r0 = charAt(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ae, code lost:
    
        if (com.alibaba.fastjson.parser.JSONLexerBase.isWhitespace(r0) == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b0, code lost:
    
        r0 = r9 + 1;
        r9 = charAt(r9);
        r8.bp = r0;
        r0 = r9;
        r9 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bc, code lost:
    
        if (r0 != ',') goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00be, code lost:
    
        r8.token = 16;
        r9 = r8.bp + 1;
        r8.bp = r9;
        r8.ch = charAt(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ff, code lost:
    
        r8.matchStat = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0102, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cf, code lost:
    
        if (r0 != ']') goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d1, code lost:
    
        r8.token = 15;
        r9 = r8.bp + 1;
        r8.bp = r9;
        r8.ch = charAt(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e2, code lost:
    
        if (r0 != '}') goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e4, code lost:
    
        r8.token = 13;
        r9 = r8.bp + 1;
        r8.bp = r9;
        r8.ch = charAt(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f7, code lost:
    
        if (r0 != 26) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f9, code lost:
    
        r8.token = 20;
        r8.ch = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0103, code lost:
    
        r8.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0105, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0106, code lost:
    
        r8.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0108, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0109, code lost:
    
        r8.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x010b, code lost:
    
        return null;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Collection<java.lang.String> scanFieldStringArray(char[] r9, java.lang.Class<?> r10) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanFieldStringArray(char[], java.lang.Class):java.util.Collection");
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String scanFieldSymbol(char[] cArr, SymbolTable symbolTable) {
        int i = 0;
        this.matchStat = 0;
        if (!charArrayCompare(this.text, this.bp, cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = this.bp + cArr.length;
        int i2 = length + 1;
        if (charAt(length) != '\"') {
            this.matchStat = -1;
            return null;
        }
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            char charAt = charAt(i3);
            if (charAt == '\"') {
                this.bp = i4;
                char charAt2 = charAt(i4);
                this.ch = charAt2;
                String addSymbol = symbolTable.addSymbol(this.text, i2, (i4 - i2) - 1, i);
                if (charAt2 == ',') {
                    int i5 = this.bp + 1;
                    this.bp = i5;
                    this.ch = charAt(i5);
                    this.matchStat = 3;
                    return addSymbol;
                }
                if (charAt2 != '}') {
                    this.matchStat = -1;
                    return null;
                }
                int i6 = this.bp + 1;
                this.bp = i6;
                char charAt3 = charAt(i6);
                if (charAt3 == ',') {
                    this.token = 16;
                    int i7 = this.bp + 1;
                    this.bp = i7;
                    this.ch = charAt(i7);
                } else if (charAt3 == ']') {
                    this.token = 15;
                    int i8 = this.bp + 1;
                    this.bp = i8;
                    this.ch = charAt(i8);
                } else if (charAt3 == '}') {
                    this.token = 13;
                    int i9 = this.bp + 1;
                    this.bp = i9;
                    this.ch = charAt(i9);
                } else {
                    if (charAt3 != 26) {
                        this.matchStat = -1;
                        return null;
                    }
                    this.token = 20;
                }
                this.matchStat = 4;
                return addSymbol;
            }
            i = (i * 31) + charAt;
            if (charAt == '\\') {
                this.matchStat = -1;
                return null;
            }
            i3 = i4;
        }
    }

    public boolean scanISO8601DateIfMatch() {
        return scanISO8601DateIfMatch(true);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final int scanType(String str) {
        int i;
        this.matchStat = 0;
        String str2 = this.text;
        int i2 = this.bp;
        char[] cArr = typeFieldName;
        if (!charArrayCompare(str2, i2, cArr)) {
            return -2;
        }
        int length = this.bp + cArr.length;
        int length2 = str.length();
        for (int i3 = 0; i3 < length2; i3++) {
            if (str.charAt(i3) != charAt(length + i3)) {
                return -1;
            }
        }
        int i4 = length + length2;
        if (charAt(i4) != '\"') {
            return -1;
        }
        int i5 = i4 + 1;
        char charAt = charAt(i5);
        this.ch = charAt;
        if (charAt == ',') {
            int i6 = i4 + 2;
            this.ch = charAt(i6);
            this.bp = i6;
            this.token = 16;
            return 3;
        }
        if (charAt == '}') {
            i5 = i4 + 2;
            char charAt2 = charAt(i5);
            this.ch = charAt2;
            if (charAt2 == ',') {
                this.token = 16;
                i = i4 + 3;
                this.ch = charAt(i);
            } else if (charAt2 == ']') {
                this.token = 15;
                i = i4 + 3;
                this.ch = charAt(i);
            } else if (charAt2 == '}') {
                this.token = 13;
                i = i4 + 3;
                this.ch = charAt(i);
            } else {
                if (charAt2 != 26) {
                    return -1;
                }
                this.token = 20;
                this.matchStat = 4;
            }
            i5 = i;
            this.matchStat = 4;
        }
        this.bp = i5;
        return this.matchStat;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String stringVal() {
        return !this.hasSpecial ? subString(this.np + 1, this.sp) : new String(this.sbuf, 0, this.sp);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String subString(int i, int i2) {
        if (!isAndroid) {
            return this.text.substring(i, i2 + i);
        }
        char[] cArr = new char[i2];
        for (int i3 = i; i3 < i + i2; i3++) {
            cArr[i3 - i] = this.text.charAt(i3);
        }
        return new String(cArr);
    }

    public JSONScanner(String str, int i) {
        this.ISO8601_LEN_0 = 10;
        this.ISO8601_LEN_1 = 19;
        this.ISO8601_LEN_2 = 23;
        this.features = i;
        this.text = str;
        this.bp = -1;
        next();
        if (this.ch == 65279) {
            next();
        }
    }

    public boolean scanISO8601DateIfMatch(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        char charAt;
        int i5;
        char charAt2;
        int i6;
        int i7;
        char charAt3;
        int length = this.text.length();
        int i8 = this.bp;
        int i9 = length - i8;
        if (!z && i9 > 13) {
            char charAt4 = charAt(i8);
            char charAt5 = charAt(this.bp + 1);
            char charAt6 = charAt(this.bp + 2);
            char charAt7 = charAt(this.bp + 3);
            char charAt8 = charAt(this.bp + 4);
            char charAt9 = charAt(this.bp + 5);
            char charAt10 = charAt((this.bp + i9) - 1);
            char charAt11 = charAt((this.bp + i9) - 2);
            if (charAt4 == '/' && charAt5 == 'D' && charAt6 == 'a' && charAt7 == 't' && charAt8 == 'e' && charAt9 == '(' && charAt10 == '/' && charAt11 == ')') {
                int i10 = -1;
                for (int i11 = 6; i11 < i9; i11++) {
                    char charAt12 = charAt(this.bp + i11);
                    if (charAt12 != '+') {
                        if (charAt12 < '0' || charAt12 > '9') {
                            break;
                        }
                    } else {
                        i10 = i11;
                    }
                }
                if (i10 == -1) {
                    return false;
                }
                int i12 = this.bp + 6;
                long parseLong = Long.parseLong(subString(i12, i10 - i12));
                Calendar calendar = Calendar.getInstance(TimeZone.getDefault(), Locale.getDefault());
                this.calendar = calendar;
                calendar.setTimeInMillis(parseLong);
                this.token = 5;
                return true;
            }
        }
        if (i9 == 8 || i9 == 14 || i9 == 17) {
            int i13 = 0;
            if (z) {
                return false;
            }
            char charAt13 = charAt(this.bp);
            char charAt14 = charAt(this.bp + 1);
            char charAt15 = charAt(this.bp + 2);
            char charAt16 = charAt(this.bp + 3);
            char charAt17 = charAt(this.bp + 4);
            char charAt18 = charAt(this.bp + 5);
            char charAt19 = charAt(this.bp + 6);
            char charAt20 = charAt(this.bp + 7);
            if (!checkDate(charAt13, charAt14, charAt15, charAt16, charAt17, charAt18, charAt19, charAt20)) {
                return false;
            }
            setCalendar(charAt13, charAt14, charAt15, charAt16, charAt17, charAt18, charAt19, charAt20);
            if (i9 != 8) {
                char charAt21 = charAt(this.bp + 8);
                char charAt22 = charAt(this.bp + 9);
                char charAt23 = charAt(this.bp + 10);
                char charAt24 = charAt(this.bp + 11);
                char charAt25 = charAt(this.bp + 12);
                char charAt26 = charAt(this.bp + 13);
                if (!checkTime(charAt21, charAt22, charAt23, charAt24, charAt25, charAt26)) {
                    return false;
                }
                if (i9 == 17) {
                    char charAt27 = charAt(this.bp + 14);
                    char charAt28 = charAt(this.bp + 15);
                    char charAt29 = charAt(this.bp + 16);
                    if (charAt27 < '0' || charAt27 > '9' || charAt28 < '0' || charAt28 > '9' || charAt29 < '0' || charAt29 > '9') {
                        return false;
                    }
                    int[] iArr = JSONLexerBase.digits;
                    i4 = (iArr[charAt27] * 100) + (iArr[charAt28] * 10) + iArr[charAt29];
                } else {
                    i4 = 0;
                }
                int[] iArr2 = JSONLexerBase.digits;
                int i14 = (iArr2[charAt21] * 10) + iArr2[charAt22];
                i2 = (iArr2[charAt23] * 10) + iArr2[charAt24];
                i = iArr2[charAt26] + (iArr2[charAt25] * 10);
                i13 = i4;
                i3 = i14;
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
            }
            this.calendar.set(11, i3);
            this.calendar.set(12, i2);
            this.calendar.set(13, i);
            this.calendar.set(14, i13);
            this.token = 5;
            return true;
        }
        if (i9 < this.ISO8601_LEN_0 || charAt(this.bp + 4) != '-' || charAt(this.bp + 7) != '-') {
            return false;
        }
        char charAt30 = charAt(this.bp);
        char charAt31 = charAt(this.bp + 1);
        char charAt32 = charAt(this.bp + 2);
        char charAt33 = charAt(this.bp + 3);
        char charAt34 = charAt(this.bp + 5);
        char charAt35 = charAt(this.bp + 6);
        char charAt36 = charAt(this.bp + 8);
        char charAt37 = charAt(this.bp + 9);
        if (!checkDate(charAt30, charAt31, charAt32, charAt33, charAt34, charAt35, charAt36, charAt37)) {
            return false;
        }
        setCalendar(charAt30, charAt31, charAt32, charAt33, charAt34, charAt35, charAt36, charAt37);
        char charAt38 = charAt(this.bp + 10);
        if (charAt38 != 'T' && (charAt38 != ' ' || z)) {
            if (charAt38 != '\"' && charAt38 != 26) {
                return false;
            }
            this.calendar.set(11, 0);
            this.calendar.set(12, 0);
            this.calendar.set(13, 0);
            this.calendar.set(14, 0);
            int i15 = this.bp + 10;
            this.bp = i15;
            this.ch = charAt(i15);
            this.token = 5;
            return true;
        }
        if (i9 < this.ISO8601_LEN_1 || charAt(this.bp + 13) != ':' || charAt(this.bp + 16) != ':') {
            return false;
        }
        char charAt39 = charAt(this.bp + 11);
        char charAt40 = charAt(this.bp + 12);
        char charAt41 = charAt(this.bp + 14);
        char charAt42 = charAt(this.bp + 15);
        char charAt43 = charAt(this.bp + 17);
        char charAt44 = charAt(this.bp + 18);
        if (!checkTime(charAt39, charAt40, charAt41, charAt42, charAt43, charAt44)) {
            return false;
        }
        int[] iArr3 = JSONLexerBase.digits;
        int i16 = (iArr3[charAt39] * 10) + iArr3[charAt40];
        int i17 = (iArr3[charAt41] * 10) + iArr3[charAt42];
        int i18 = (iArr3[charAt43] * 10) + iArr3[charAt44];
        this.calendar.set(11, i16);
        this.calendar.set(12, i17);
        this.calendar.set(13, i18);
        char charAt45 = charAt(this.bp + 19);
        if (charAt45 != '.') {
            this.calendar.set(14, 0);
            int i19 = this.bp + 19;
            this.bp = i19;
            this.ch = charAt(i19);
            this.token = 5;
            if (charAt45 == 'Z' && this.calendar.getTimeZone().getRawOffset() != 0) {
                String[] availableIDs = TimeZone.getAvailableIDs(0);
                if (availableIDs.length > 0) {
                    this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
                }
            }
            return true;
        }
        if (i9 >= this.ISO8601_LEN_2 && (charAt = charAt(this.bp + 20)) >= '0' && charAt <= '9') {
            int i20 = iArr3[charAt];
            char charAt46 = charAt(this.bp + 21);
            if (charAt46 < '0' || charAt46 > '9') {
                i5 = 1;
            } else {
                i20 = (i20 * 10) + iArr3[charAt46];
                i5 = 2;
            }
            if (i5 == 2 && (charAt3 = charAt(this.bp + 22)) >= '0' && charAt3 <= '9') {
                i20 = (i20 * 10) + iArr3[charAt3];
                i5 = 3;
            }
            this.calendar.set(14, i20);
            char charAt47 = charAt(this.bp + 20 + i5);
            if (charAt47 == '+' || charAt47 == '-') {
                char charAt48 = charAt(this.bp + 20 + i5 + 1);
                if (charAt48 >= '0' && charAt48 <= '1' && (charAt2 = charAt(this.bp + 20 + i5 + 2)) >= '0' && charAt2 <= '9') {
                    char charAt49 = charAt(this.bp + 20 + i5 + 3);
                    if (charAt49 == ':') {
                        if (charAt(this.bp + 20 + i5 + 4) != '0' || charAt(this.bp + 20 + i5 + 5) != '0') {
                            return false;
                        }
                        i6 = 6;
                    } else if (charAt49 != '0') {
                        i6 = 3;
                    } else {
                        if (charAt(this.bp + 20 + i5 + 4) != '0') {
                            return false;
                        }
                        i6 = 5;
                    }
                    int i21 = ((iArr3[charAt48] * 10) + iArr3[charAt2]) * 3600000;
                    if (charAt47 == '-') {
                        i21 = -i21;
                    }
                    if (this.calendar.getTimeZone().getRawOffset() != i21) {
                        String[] availableIDs2 = TimeZone.getAvailableIDs(i21);
                        if (availableIDs2.length > 0) {
                            this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs2[0]));
                        }
                    }
                    i7 = i6;
                }
            } else if (charAt47 == 'Z') {
                if (this.calendar.getTimeZone().getRawOffset() != 0) {
                    String[] availableIDs3 = TimeZone.getAvailableIDs(0);
                    if (availableIDs3.length > 0) {
                        this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs3[0]));
                    }
                }
                i7 = 1;
            } else {
                i7 = 0;
            }
            int i22 = i5 + 20 + i7;
            char charAt50 = charAt(this.bp + i22);
            if (charAt50 != 26 && charAt50 != '\"') {
                return false;
            }
            int i23 = this.bp + i22;
            this.bp = i23;
            this.ch = charAt(i23);
            this.token = 5;
            return true;
        }
        return false;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final boolean charArrayCompare(char[] cArr) {
        return charArrayCompare(this.text, this.bp, cArr);
    }

    public JSONScanner(char[] cArr, int i) {
        this(cArr, i, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONScanner(char[] cArr, int i, int i2) {
        this(new String(cArr, 0, i), i2);
    }
}
