package com.jd.ad.sdk.jad_it;

import android.graphics.Bitmap;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jd.ad.sdk.jad_it.jad_an;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_er implements jad_an {

    @ColorInt
    public int[] jad_an;
    public final jad_an.InterfaceC0600jad_an jad_cp;
    public ByteBuffer jad_dq;
    public byte[] jad_er;
    public short[] jad_fs;
    public byte[] jad_hu;
    public byte[] jad_iv;
    public byte[] jad_jt;

    @ColorInt
    public int[] jad_jw;
    public int jad_kx;
    public Bitmap jad_mz;
    public boolean jad_na;
    public int jad_ob;
    public int jad_pc;
    public int jad_qd;
    public int jad_re;

    @Nullable
    public Boolean jad_sf;

    @ColorInt
    public final int[] jad_bo = new int[256];

    @NonNull
    public Bitmap.Config jad_tg = Bitmap.Config.ARGB_8888;
    public jad_cp jad_ly = new jad_cp();

    public jad_er(@NonNull jad_an.InterfaceC0600jad_an interfaceC0600jad_an) {
        this.jad_cp = interfaceC0600jad_an;
    }

    @Override // com.jd.ad.sdk.jad_it.jad_an
    public void clear() {
        com.jd.ad.sdk.jad_ny.jad_bo jad_boVar;
        com.jd.ad.sdk.jad_ny.jad_bo jad_boVar2;
        com.jd.ad.sdk.jad_ny.jad_bo jad_boVar3;
        this.jad_ly = null;
        byte[] bArr = this.jad_iv;
        if (bArr != null && (jad_boVar3 = ((com.jd.ad.sdk.jad_xi.jad_bo) this.jad_cp).jad_bo) != null) {
            jad_boVar3.jad_an((com.jd.ad.sdk.jad_ny.jad_bo) bArr);
        }
        int[] iArr = this.jad_jw;
        if (iArr != null && (jad_boVar2 = ((com.jd.ad.sdk.jad_xi.jad_bo) this.jad_cp).jad_bo) != null) {
            jad_boVar2.jad_an((com.jd.ad.sdk.jad_ny.jad_bo) iArr);
        }
        Bitmap bitmap = this.jad_mz;
        if (bitmap != null) {
            ((com.jd.ad.sdk.jad_xi.jad_bo) this.jad_cp).jad_an.jad_an(bitmap);
        }
        this.jad_mz = null;
        this.jad_dq = null;
        this.jad_sf = null;
        byte[] bArr2 = this.jad_er;
        if (bArr2 == null || (jad_boVar = ((com.jd.ad.sdk.jad_xi.jad_bo) this.jad_cp).jad_bo) == null) {
            return;
        }
        jad_boVar.jad_an((com.jd.ad.sdk.jad_ny.jad_bo) bArr2);
    }

    @Override // com.jd.ad.sdk.jad_it.jad_an
    public int jad_an() {
        return this.jad_kx;
    }

    @Override // com.jd.ad.sdk.jad_it.jad_an
    public int jad_bo() {
        return this.jad_ly.jad_cp;
    }

    @Override // com.jd.ad.sdk.jad_it.jad_an
    public int jad_cp() {
        return (this.jad_jw.length * 4) + this.jad_dq.limit() + this.jad_iv.length;
    }

    @Override // com.jd.ad.sdk.jad_it.jad_an
    public int jad_dq() {
        int i;
        jad_cp jad_cpVar = this.jad_ly;
        int i2 = jad_cpVar.jad_cp;
        if (i2 <= 0 || (i = this.jad_kx) < 0) {
            return 0;
        }
        if (i < 0 || i >= i2) {
            return -1;
        }
        return jad_cpVar.jad_er.get(i).jad_iv;
    }

    @Override // com.jd.ad.sdk.jad_it.jad_an
    @NonNull
    public ByteBuffer jad_er() {
        return this.jad_dq;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0101, code lost:
    
        if (r4.jad_jw == r6.jad_hu) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0003, B:6:0x000b, B:9:0x003f, B:14:0x0049, B:16:0x0052, B:17:0x005c, B:19:0x006d, B:20:0x0079, B:23:0x0082, B:25:0x0086, B:27:0x008e, B:28:0x00a4, B:32:0x00a8, B:34:0x00ac, B:36:0x00be, B:38:0x00c2, B:39:0x00c6, B:41:0x00ca, B:43:0x00ce, B:44:0x00d7, B:46:0x00de, B:48:0x00e2, B:50:0x00e6, B:52:0x00eb, B:55:0x00f1, B:57:0x00f5, B:59:0x00fd, B:61:0x0104, B:63:0x011a, B:65:0x011f, B:67:0x0124, B:71:0x012a, B:73:0x012e, B:74:0x013e, B:76:0x014e, B:78:0x015b, B:80:0x0163, B:81:0x0167, B:83:0x016d, B:84:0x0171, B:86:0x0177, B:87:0x017d, B:89:0x0194, B:91:0x019e, B:95:0x01bd, B:147:0x01e1, B:148:0x02c0, B:150:0x02c7, B:153:0x02ce, B:156:0x02df, B:158:0x02e9, B:161:0x02f4, B:163:0x02ff, B:165:0x0309, B:167:0x030d, B:169:0x0311, B:174:0x031a, B:176:0x0324, B:178:0x0328, B:181:0x033a, B:182:0x04ed, B:184:0x04f1, B:188:0x04f8, B:190:0x04fc, B:191:0x0502, B:192:0x0515, B:195:0x032e, B:202:0x0344, B:205:0x035b, B:207:0x036f, B:210:0x0377, B:217:0x0399, B:218:0x03a0, B:222:0x03a9, B:225:0x03b4, B:229:0x03c3, B:231:0x03d0, B:233:0x03da, B:236:0x03d7, B:244:0x04c5, B:245:0x03f0, B:247:0x03fe, B:248:0x040f, B:250:0x0414, B:253:0x041d, B:255:0x0428, B:257:0x0444, B:262:0x0451, B:263:0x0453, B:265:0x0458, B:268:0x045f, B:270:0x046a, B:272:0x047f, B:279:0x049c, B:281:0x04a6, B:284:0x04a3, B:288:0x0488, B:304:0x04d9, B:308:0x04e7, B:309:0x04e3, B:100:0x01f2, B:102:0x0210, B:134:0x023e, B:111:0x0251, B:114:0x025b, B:116:0x0264, B:117:0x026e, B:119:0x0274, B:123:0x0281, B:126:0x028e, B:311:0x01cb, B:315:0x0151, B:316:0x007e, B:318:0x052d, B:320:0x0536, B:323:0x0013, B:325:0x001b, B:326:0x003d), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04fc A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0003, B:6:0x000b, B:9:0x003f, B:14:0x0049, B:16:0x0052, B:17:0x005c, B:19:0x006d, B:20:0x0079, B:23:0x0082, B:25:0x0086, B:27:0x008e, B:28:0x00a4, B:32:0x00a8, B:34:0x00ac, B:36:0x00be, B:38:0x00c2, B:39:0x00c6, B:41:0x00ca, B:43:0x00ce, B:44:0x00d7, B:46:0x00de, B:48:0x00e2, B:50:0x00e6, B:52:0x00eb, B:55:0x00f1, B:57:0x00f5, B:59:0x00fd, B:61:0x0104, B:63:0x011a, B:65:0x011f, B:67:0x0124, B:71:0x012a, B:73:0x012e, B:74:0x013e, B:76:0x014e, B:78:0x015b, B:80:0x0163, B:81:0x0167, B:83:0x016d, B:84:0x0171, B:86:0x0177, B:87:0x017d, B:89:0x0194, B:91:0x019e, B:95:0x01bd, B:147:0x01e1, B:148:0x02c0, B:150:0x02c7, B:153:0x02ce, B:156:0x02df, B:158:0x02e9, B:161:0x02f4, B:163:0x02ff, B:165:0x0309, B:167:0x030d, B:169:0x0311, B:174:0x031a, B:176:0x0324, B:178:0x0328, B:181:0x033a, B:182:0x04ed, B:184:0x04f1, B:188:0x04f8, B:190:0x04fc, B:191:0x0502, B:192:0x0515, B:195:0x032e, B:202:0x0344, B:205:0x035b, B:207:0x036f, B:210:0x0377, B:217:0x0399, B:218:0x03a0, B:222:0x03a9, B:225:0x03b4, B:229:0x03c3, B:231:0x03d0, B:233:0x03da, B:236:0x03d7, B:244:0x04c5, B:245:0x03f0, B:247:0x03fe, B:248:0x040f, B:250:0x0414, B:253:0x041d, B:255:0x0428, B:257:0x0444, B:262:0x0451, B:263:0x0453, B:265:0x0458, B:268:0x045f, B:270:0x046a, B:272:0x047f, B:279:0x049c, B:281:0x04a6, B:284:0x04a3, B:288:0x0488, B:304:0x04d9, B:308:0x04e7, B:309:0x04e3, B:100:0x01f2, B:102:0x0210, B:134:0x023e, B:111:0x0251, B:114:0x025b, B:116:0x0264, B:117:0x026e, B:119:0x0274, B:123:0x0281, B:126:0x028e, B:311:0x01cb, B:315:0x0151, B:316:0x007e, B:318:0x052d, B:320:0x0536, B:323:0x0013, B:325:0x001b, B:326:0x003d), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0003, B:6:0x000b, B:9:0x003f, B:14:0x0049, B:16:0x0052, B:17:0x005c, B:19:0x006d, B:20:0x0079, B:23:0x0082, B:25:0x0086, B:27:0x008e, B:28:0x00a4, B:32:0x00a8, B:34:0x00ac, B:36:0x00be, B:38:0x00c2, B:39:0x00c6, B:41:0x00ca, B:43:0x00ce, B:44:0x00d7, B:46:0x00de, B:48:0x00e2, B:50:0x00e6, B:52:0x00eb, B:55:0x00f1, B:57:0x00f5, B:59:0x00fd, B:61:0x0104, B:63:0x011a, B:65:0x011f, B:67:0x0124, B:71:0x012a, B:73:0x012e, B:74:0x013e, B:76:0x014e, B:78:0x015b, B:80:0x0163, B:81:0x0167, B:83:0x016d, B:84:0x0171, B:86:0x0177, B:87:0x017d, B:89:0x0194, B:91:0x019e, B:95:0x01bd, B:147:0x01e1, B:148:0x02c0, B:150:0x02c7, B:153:0x02ce, B:156:0x02df, B:158:0x02e9, B:161:0x02f4, B:163:0x02ff, B:165:0x0309, B:167:0x030d, B:169:0x0311, B:174:0x031a, B:176:0x0324, B:178:0x0328, B:181:0x033a, B:182:0x04ed, B:184:0x04f1, B:188:0x04f8, B:190:0x04fc, B:191:0x0502, B:192:0x0515, B:195:0x032e, B:202:0x0344, B:205:0x035b, B:207:0x036f, B:210:0x0377, B:217:0x0399, B:218:0x03a0, B:222:0x03a9, B:225:0x03b4, B:229:0x03c3, B:231:0x03d0, B:233:0x03da, B:236:0x03d7, B:244:0x04c5, B:245:0x03f0, B:247:0x03fe, B:248:0x040f, B:250:0x0414, B:253:0x041d, B:255:0x0428, B:257:0x0444, B:262:0x0451, B:263:0x0453, B:265:0x0458, B:268:0x045f, B:270:0x046a, B:272:0x047f, B:279:0x049c, B:281:0x04a6, B:284:0x04a3, B:288:0x0488, B:304:0x04d9, B:308:0x04e7, B:309:0x04e3, B:100:0x01f2, B:102:0x0210, B:134:0x023e, B:111:0x0251, B:114:0x025b, B:116:0x0264, B:117:0x026e, B:119:0x0274, B:123:0x0281, B:126:0x028e, B:311:0x01cb, B:315:0x0151, B:316:0x007e, B:318:0x052d, B:320:0x0536, B:323:0x0013, B:325:0x001b, B:326:0x003d), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0003, B:6:0x000b, B:9:0x003f, B:14:0x0049, B:16:0x0052, B:17:0x005c, B:19:0x006d, B:20:0x0079, B:23:0x0082, B:25:0x0086, B:27:0x008e, B:28:0x00a4, B:32:0x00a8, B:34:0x00ac, B:36:0x00be, B:38:0x00c2, B:39:0x00c6, B:41:0x00ca, B:43:0x00ce, B:44:0x00d7, B:46:0x00de, B:48:0x00e2, B:50:0x00e6, B:52:0x00eb, B:55:0x00f1, B:57:0x00f5, B:59:0x00fd, B:61:0x0104, B:63:0x011a, B:65:0x011f, B:67:0x0124, B:71:0x012a, B:73:0x012e, B:74:0x013e, B:76:0x014e, B:78:0x015b, B:80:0x0163, B:81:0x0167, B:83:0x016d, B:84:0x0171, B:86:0x0177, B:87:0x017d, B:89:0x0194, B:91:0x019e, B:95:0x01bd, B:147:0x01e1, B:148:0x02c0, B:150:0x02c7, B:153:0x02ce, B:156:0x02df, B:158:0x02e9, B:161:0x02f4, B:163:0x02ff, B:165:0x0309, B:167:0x030d, B:169:0x0311, B:174:0x031a, B:176:0x0324, B:178:0x0328, B:181:0x033a, B:182:0x04ed, B:184:0x04f1, B:188:0x04f8, B:190:0x04fc, B:191:0x0502, B:192:0x0515, B:195:0x032e, B:202:0x0344, B:205:0x035b, B:207:0x036f, B:210:0x0377, B:217:0x0399, B:218:0x03a0, B:222:0x03a9, B:225:0x03b4, B:229:0x03c3, B:231:0x03d0, B:233:0x03da, B:236:0x03d7, B:244:0x04c5, B:245:0x03f0, B:247:0x03fe, B:248:0x040f, B:250:0x0414, B:253:0x041d, B:255:0x0428, B:257:0x0444, B:262:0x0451, B:263:0x0453, B:265:0x0458, B:268:0x045f, B:270:0x046a, B:272:0x047f, B:279:0x049c, B:281:0x04a6, B:284:0x04a3, B:288:0x0488, B:304:0x04d9, B:308:0x04e7, B:309:0x04e3, B:100:0x01f2, B:102:0x0210, B:134:0x023e, B:111:0x0251, B:114:0x025b, B:116:0x0264, B:117:0x026e, B:119:0x0274, B:123:0x0281, B:126:0x028e, B:311:0x01cb, B:315:0x0151, B:316:0x007e, B:318:0x052d, B:320:0x0536, B:323:0x0013, B:325:0x001b, B:326:0x003d), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x007e A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0003, B:6:0x000b, B:9:0x003f, B:14:0x0049, B:16:0x0052, B:17:0x005c, B:19:0x006d, B:20:0x0079, B:23:0x0082, B:25:0x0086, B:27:0x008e, B:28:0x00a4, B:32:0x00a8, B:34:0x00ac, B:36:0x00be, B:38:0x00c2, B:39:0x00c6, B:41:0x00ca, B:43:0x00ce, B:44:0x00d7, B:46:0x00de, B:48:0x00e2, B:50:0x00e6, B:52:0x00eb, B:55:0x00f1, B:57:0x00f5, B:59:0x00fd, B:61:0x0104, B:63:0x011a, B:65:0x011f, B:67:0x0124, B:71:0x012a, B:73:0x012e, B:74:0x013e, B:76:0x014e, B:78:0x015b, B:80:0x0163, B:81:0x0167, B:83:0x016d, B:84:0x0171, B:86:0x0177, B:87:0x017d, B:89:0x0194, B:91:0x019e, B:95:0x01bd, B:147:0x01e1, B:148:0x02c0, B:150:0x02c7, B:153:0x02ce, B:156:0x02df, B:158:0x02e9, B:161:0x02f4, B:163:0x02ff, B:165:0x0309, B:167:0x030d, B:169:0x0311, B:174:0x031a, B:176:0x0324, B:178:0x0328, B:181:0x033a, B:182:0x04ed, B:184:0x04f1, B:188:0x04f8, B:190:0x04fc, B:191:0x0502, B:192:0x0515, B:195:0x032e, B:202:0x0344, B:205:0x035b, B:207:0x036f, B:210:0x0377, B:217:0x0399, B:218:0x03a0, B:222:0x03a9, B:225:0x03b4, B:229:0x03c3, B:231:0x03d0, B:233:0x03da, B:236:0x03d7, B:244:0x04c5, B:245:0x03f0, B:247:0x03fe, B:248:0x040f, B:250:0x0414, B:253:0x041d, B:255:0x0428, B:257:0x0444, B:262:0x0451, B:263:0x0453, B:265:0x0458, B:268:0x045f, B:270:0x046a, B:272:0x047f, B:279:0x049c, B:281:0x04a6, B:284:0x04a3, B:288:0x0488, B:304:0x04d9, B:308:0x04e7, B:309:0x04e3, B:100:0x01f2, B:102:0x0210, B:134:0x023e, B:111:0x0251, B:114:0x025b, B:116:0x0264, B:117:0x026e, B:119:0x0274, B:123:0x0281, B:126:0x028e, B:311:0x01cb, B:315:0x0151, B:316:0x007e, B:318:0x052d, B:320:0x0536, B:323:0x0013, B:325:0x001b, B:326:0x003d), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0536 A[Catch: all -> 0x0010, TRY_LEAVE, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0003, B:6:0x000b, B:9:0x003f, B:14:0x0049, B:16:0x0052, B:17:0x005c, B:19:0x006d, B:20:0x0079, B:23:0x0082, B:25:0x0086, B:27:0x008e, B:28:0x00a4, B:32:0x00a8, B:34:0x00ac, B:36:0x00be, B:38:0x00c2, B:39:0x00c6, B:41:0x00ca, B:43:0x00ce, B:44:0x00d7, B:46:0x00de, B:48:0x00e2, B:50:0x00e6, B:52:0x00eb, B:55:0x00f1, B:57:0x00f5, B:59:0x00fd, B:61:0x0104, B:63:0x011a, B:65:0x011f, B:67:0x0124, B:71:0x012a, B:73:0x012e, B:74:0x013e, B:76:0x014e, B:78:0x015b, B:80:0x0163, B:81:0x0167, B:83:0x016d, B:84:0x0171, B:86:0x0177, B:87:0x017d, B:89:0x0194, B:91:0x019e, B:95:0x01bd, B:147:0x01e1, B:148:0x02c0, B:150:0x02c7, B:153:0x02ce, B:156:0x02df, B:158:0x02e9, B:161:0x02f4, B:163:0x02ff, B:165:0x0309, B:167:0x030d, B:169:0x0311, B:174:0x031a, B:176:0x0324, B:178:0x0328, B:181:0x033a, B:182:0x04ed, B:184:0x04f1, B:188:0x04f8, B:190:0x04fc, B:191:0x0502, B:192:0x0515, B:195:0x032e, B:202:0x0344, B:205:0x035b, B:207:0x036f, B:210:0x0377, B:217:0x0399, B:218:0x03a0, B:222:0x03a9, B:225:0x03b4, B:229:0x03c3, B:231:0x03d0, B:233:0x03da, B:236:0x03d7, B:244:0x04c5, B:245:0x03f0, B:247:0x03fe, B:248:0x040f, B:250:0x0414, B:253:0x041d, B:255:0x0428, B:257:0x0444, B:262:0x0451, B:263:0x0453, B:265:0x0458, B:268:0x045f, B:270:0x046a, B:272:0x047f, B:279:0x049c, B:281:0x04a6, B:284:0x04a3, B:288:0x0488, B:304:0x04d9, B:308:0x04e7, B:309:0x04e3, B:100:0x01f2, B:102:0x0210, B:134:0x023e, B:111:0x0251, B:114:0x025b, B:116:0x0264, B:117:0x026e, B:119:0x0274, B:123:0x0281, B:126:0x028e, B:311:0x01cb, B:315:0x0151, B:316:0x007e, B:318:0x052d, B:320:0x0536, B:323:0x0013, B:325:0x001b, B:326:0x003d), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8 A[Catch: all -> 0x0010, TRY_ENTER, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0003, B:6:0x000b, B:9:0x003f, B:14:0x0049, B:16:0x0052, B:17:0x005c, B:19:0x006d, B:20:0x0079, B:23:0x0082, B:25:0x0086, B:27:0x008e, B:28:0x00a4, B:32:0x00a8, B:34:0x00ac, B:36:0x00be, B:38:0x00c2, B:39:0x00c6, B:41:0x00ca, B:43:0x00ce, B:44:0x00d7, B:46:0x00de, B:48:0x00e2, B:50:0x00e6, B:52:0x00eb, B:55:0x00f1, B:57:0x00f5, B:59:0x00fd, B:61:0x0104, B:63:0x011a, B:65:0x011f, B:67:0x0124, B:71:0x012a, B:73:0x012e, B:74:0x013e, B:76:0x014e, B:78:0x015b, B:80:0x0163, B:81:0x0167, B:83:0x016d, B:84:0x0171, B:86:0x0177, B:87:0x017d, B:89:0x0194, B:91:0x019e, B:95:0x01bd, B:147:0x01e1, B:148:0x02c0, B:150:0x02c7, B:153:0x02ce, B:156:0x02df, B:158:0x02e9, B:161:0x02f4, B:163:0x02ff, B:165:0x0309, B:167:0x030d, B:169:0x0311, B:174:0x031a, B:176:0x0324, B:178:0x0328, B:181:0x033a, B:182:0x04ed, B:184:0x04f1, B:188:0x04f8, B:190:0x04fc, B:191:0x0502, B:192:0x0515, B:195:0x032e, B:202:0x0344, B:205:0x035b, B:207:0x036f, B:210:0x0377, B:217:0x0399, B:218:0x03a0, B:222:0x03a9, B:225:0x03b4, B:229:0x03c3, B:231:0x03d0, B:233:0x03da, B:236:0x03d7, B:244:0x04c5, B:245:0x03f0, B:247:0x03fe, B:248:0x040f, B:250:0x0414, B:253:0x041d, B:255:0x0428, B:257:0x0444, B:262:0x0451, B:263:0x0453, B:265:0x0458, B:268:0x045f, B:270:0x046a, B:272:0x047f, B:279:0x049c, B:281:0x04a6, B:284:0x04a3, B:288:0x0488, B:304:0x04d9, B:308:0x04e7, B:309:0x04e3, B:100:0x01f2, B:102:0x0210, B:134:0x023e, B:111:0x0251, B:114:0x025b, B:116:0x0264, B:117:0x026e, B:119:0x0274, B:123:0x0281, B:126:0x028e, B:311:0x01cb, B:315:0x0151, B:316:0x007e, B:318:0x052d, B:320:0x0536, B:323:0x0013, B:325:0x001b, B:326:0x003d), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011a A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0003, B:6:0x000b, B:9:0x003f, B:14:0x0049, B:16:0x0052, B:17:0x005c, B:19:0x006d, B:20:0x0079, B:23:0x0082, B:25:0x0086, B:27:0x008e, B:28:0x00a4, B:32:0x00a8, B:34:0x00ac, B:36:0x00be, B:38:0x00c2, B:39:0x00c6, B:41:0x00ca, B:43:0x00ce, B:44:0x00d7, B:46:0x00de, B:48:0x00e2, B:50:0x00e6, B:52:0x00eb, B:55:0x00f1, B:57:0x00f5, B:59:0x00fd, B:61:0x0104, B:63:0x011a, B:65:0x011f, B:67:0x0124, B:71:0x012a, B:73:0x012e, B:74:0x013e, B:76:0x014e, B:78:0x015b, B:80:0x0163, B:81:0x0167, B:83:0x016d, B:84:0x0171, B:86:0x0177, B:87:0x017d, B:89:0x0194, B:91:0x019e, B:95:0x01bd, B:147:0x01e1, B:148:0x02c0, B:150:0x02c7, B:153:0x02ce, B:156:0x02df, B:158:0x02e9, B:161:0x02f4, B:163:0x02ff, B:165:0x0309, B:167:0x030d, B:169:0x0311, B:174:0x031a, B:176:0x0324, B:178:0x0328, B:181:0x033a, B:182:0x04ed, B:184:0x04f1, B:188:0x04f8, B:190:0x04fc, B:191:0x0502, B:192:0x0515, B:195:0x032e, B:202:0x0344, B:205:0x035b, B:207:0x036f, B:210:0x0377, B:217:0x0399, B:218:0x03a0, B:222:0x03a9, B:225:0x03b4, B:229:0x03c3, B:231:0x03d0, B:233:0x03da, B:236:0x03d7, B:244:0x04c5, B:245:0x03f0, B:247:0x03fe, B:248:0x040f, B:250:0x0414, B:253:0x041d, B:255:0x0428, B:257:0x0444, B:262:0x0451, B:263:0x0453, B:265:0x0458, B:268:0x045f, B:270:0x046a, B:272:0x047f, B:279:0x049c, B:281:0x04a6, B:284:0x04a3, B:288:0x0488, B:304:0x04d9, B:308:0x04e7, B:309:0x04e3, B:100:0x01f2, B:102:0x0210, B:134:0x023e, B:111:0x0251, B:114:0x025b, B:116:0x0264, B:117:0x026e, B:119:0x0274, B:123:0x0281, B:126:0x028e, B:311:0x01cb, B:315:0x0151, B:316:0x007e, B:318:0x052d, B:320:0x0536, B:323:0x0013, B:325:0x001b, B:326:0x003d), top: B:3:0x0003 }] */
    @Override // com.jd.ad.sdk.jad_it.jad_an
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized android.graphics.Bitmap jad_fs() {
        /*
            Method dump skipped, instructions count: 1360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_it.jad_er.jad_fs():android.graphics.Bitmap");
    }

    public final Bitmap jad_hu() {
        Boolean bool = this.jad_sf;
        Bitmap.Config config = (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.jad_tg;
        Bitmap jad_bo = ((com.jd.ad.sdk.jad_xi.jad_bo) this.jad_cp).jad_an.jad_bo(this.jad_re, this.jad_qd, config);
        jad_bo.setHasAlpha(true);
        return jad_bo;
    }

    @Override // com.jd.ad.sdk.jad_it.jad_an
    public void jad_jt() {
        this.jad_kx = (this.jad_kx + 1) % this.jad_ly.jad_cp;
    }

    public void jad_an(@NonNull Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.jad_tg = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    public synchronized void jad_an(@NonNull jad_cp jad_cpVar, @NonNull ByteBuffer byteBuffer, int i) {
        try {
            if (i <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
            int highestOneBit = Integer.highestOneBit(i);
            this.jad_ob = 0;
            this.jad_ly = jad_cpVar;
            this.jad_kx = -1;
            ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.jad_dq = asReadOnlyBuffer;
            asReadOnlyBuffer.position(0);
            this.jad_dq.order(ByteOrder.LITTLE_ENDIAN);
            this.jad_na = false;
            Iterator<jad_bo> it = jad_cpVar.jad_er.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().jad_jt == 3) {
                    this.jad_na = true;
                    break;
                }
            }
            this.jad_pc = highestOneBit;
            int i2 = jad_cpVar.jad_fs;
            this.jad_re = i2 / highestOneBit;
            int i3 = jad_cpVar.jad_jt;
            this.jad_qd = i3 / highestOneBit;
            this.jad_iv = ((com.jd.ad.sdk.jad_xi.jad_bo) this.jad_cp).jad_an(i2 * i3);
            jad_an.InterfaceC0600jad_an interfaceC0600jad_an = this.jad_cp;
            int i4 = this.jad_re * this.jad_qd;
            com.jd.ad.sdk.jad_ny.jad_bo jad_boVar = ((com.jd.ad.sdk.jad_xi.jad_bo) interfaceC0600jad_an).jad_bo;
            this.jad_jw = jad_boVar == null ? new int[i4] : (int[]) jad_boVar.jad_an(i4, int[].class);
        } catch (Throwable th) {
            throw th;
        }
    }
}
