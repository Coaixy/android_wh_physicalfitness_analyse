package com.byazt.gq;

import com.alibaba.idst.nui.FileUtil;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@com.byazt.od.st(st = {0, 1, 277, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class sl {
    public final String dm;
    public final String eb;
    public final String lg;
    public final boolean m;
    public final long mi;
    public final String re;
    public final boolean sl;
    public final boolean t;
    public final boolean v;
    public static final Pattern st = Pattern.compile("(\\d{2,4})[^\\d]*");
    public static final Pattern ix = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern l = Pattern.compile("(\\d{1,2})[^\\d]*");
    public static final Pattern k = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    private sl(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.eb = str;
        this.re = str2;
        this.mi = j;
        this.dm = str3;
        this.lg = str4;
        this.m = z;
        this.v = z2;
        this.t = z3;
        this.sl = z4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof sl)) {
            return false;
        }
        sl slVar = (sl) obj;
        return slVar.eb.equals(this.eb) && slVar.re.equals(this.re) && slVar.dm.equals(this.dm) && slVar.lg.equals(this.lg) && slVar.mi == this.mi && slVar.m == this.m && slVar.v == this.v && slVar.sl == this.sl && slVar.t == this.t;
    }

    public int hashCode() {
        int hashCode = (((((((this.eb.hashCode() + 527) * 31) + this.re.hashCode()) * 31) + this.dm.hashCode()) * 31) + this.lg.hashCode()) * 31;
        long j = this.mi;
        return ((((((((hashCode + ((int) (j ^ (j >>> 32)))) * 31) + (!this.m ? 1 : 0)) * 31) + (!this.v ? 1 : 0)) * 31) + (!this.sl ? 1 : 0)) * 31) + (!this.t ? 1 : 0);
    }

    public String ix() {
        return this.re;
    }

    public String st() {
        return this.eb;
    }

    public String toString() {
        return st(false);
    }

    private static String ix(String str) {
        if (str.endsWith(FileUtil.FILE_EXTENSION_SEPARATOR)) {
            throw new IllegalArgumentException();
        }
        if (str.startsWith(FileUtil.FILE_EXTENSION_SEPARATOR)) {
            str = str.substring(1);
        }
        String st2 = com.byazt.jj.l.st(str);
        if (st2 != null) {
            return st2;
        }
        throw new IllegalArgumentException();
    }

    private static boolean st(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !com.byazt.jj.l.l(str);
    }

    public static sl st(q qVar, String str) {
        return st(System.currentTimeMillis(), qVar, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.byazt.gq.sl st(long r23, com.byazt.gq.q r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gq.sl.st(long, com.byazt.gq.q, java.lang.String):com.byazt.gq.sl");
    }

    private static long st(String str, int i, int i2) {
        int st2 = st(str, i, i2, false);
        Matcher matcher = k.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        while (st2 < i2) {
            int st3 = st(str, st2 + 1, i2, true);
            matcher.region(st2, st3);
            if (i4 == -1 && matcher.usePattern(k).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
                i7 = Integer.parseInt(matcher.group(2));
                i8 = Integer.parseInt(matcher.group(3));
            } else if (i5 == -1 && matcher.usePattern(l).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
            } else {
                if (i6 == -1) {
                    Pattern pattern = ix;
                    if (matcher.usePattern(pattern).matches()) {
                        i6 = pattern.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                    }
                }
                if (i3 == -1 && matcher.usePattern(st).matches()) {
                    i3 = Integer.parseInt(matcher.group(1));
                }
            }
            st2 = st(str, st3 + 1, i2, false);
        }
        if (i3 >= 70 && i3 <= 99) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 <= 69) {
            i3 += 2000;
        }
        if (i3 < 1601) {
            throw new IllegalArgumentException();
        }
        if (i6 == -1) {
            throw new IllegalArgumentException();
        }
        if (i5 <= 0 || i5 > 31) {
            throw new IllegalArgumentException();
        }
        if (i4 < 0 || i4 > 23) {
            throw new IllegalArgumentException();
        }
        if (i7 < 0 || i7 > 59) {
            throw new IllegalArgumentException();
        }
        if (i8 >= 0 && i8 <= 59) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(com.byazt.jj.l.mi);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i3);
            gregorianCalendar.set(2, i6 - 1);
            gregorianCalendar.set(5, i5);
            gregorianCalendar.set(11, i4);
            gregorianCalendar.set(12, i7);
            gregorianCalendar.set(13, i8);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }
        throw new IllegalArgumentException();
    }

    private static int st(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || (charAt >= '0' && charAt <= '9') || ((charAt >= 'a' && charAt <= 'z') || ((charAt >= 'A' && charAt <= 'Z') || charAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    private static long st(String str) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong <= 0) {
                return Long.MIN_VALUE;
            }
            return parseLong;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                return str.startsWith("-") ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e;
        }
    }

    public static List<sl> st(q qVar, f fVar) {
        List<String> ix2 = fVar.ix(HttpHeaders.SET_COOKIE);
        int size = ix2.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            sl st2 = st(qVar, ix2.get(i));
            if (st2 != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(st2);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public String st(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.eb);
        sb.append('=');
        sb.append(this.re);
        if (this.sl) {
            if (this.mi == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(com.byazt.dt.k.st(new Date(this.mi)));
            }
        }
        if (!this.t) {
            sb.append("; domain=");
            if (z) {
                sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
            }
            sb.append(this.dm);
        }
        sb.append("; path=");
        sb.append(this.lg);
        if (this.m) {
            sb.append("; secure");
        }
        if (this.v) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
