package com.amap.api.col.p0003nsl;

import com.amap.api.maps.MapsInitializer;
import com.amap.api.maps.model.Tile;
import com.amap.api.maps.model.TileProvider;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.io.IOException;
import java.util.Locale;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class df implements TileProvider {
    private MapConfig c;

    /* renamed from: a, reason: collision with root package name */
    private final int f2534a = 256;
    private final int b = 256;
    private final boolean d = false;

    public class a extends dg {

        /* renamed from: a, reason: collision with root package name */
        Random f2535a = new Random();
        private int c;
        private int d;
        private int e;
        private String f;
        private String g;

        public a(int i, int i2, int i3, String str) {
            this.g = "";
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = str;
            this.g = c();
        }

        private String c() {
            if (dr.a(this.c, this.d, this.e) || this.e < 6) {
                return String.format(Locale.US, "http://wprd0%d.is.autonavi.com/appmaptile?", Integer.valueOf((this.f2535a.nextInt(100000) % 4) + 1));
            }
            if (MapsInitializer.isLoadWorldGridMap()) {
                return "http://restsdk.amap.com/v4/gridmap?";
            }
            return null;
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final String getURL() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=");
            stringBuffer.append(mf.f(ac.f2456a));
            stringBuffer.append("&channel=amapapi");
            if (dr.a(this.c, this.d, this.e) || this.e < 6) {
                stringBuffer.append("&z=");
                stringBuffer.append(this.e);
                stringBuffer.append("&x=");
                stringBuffer.append(this.c);
                stringBuffer.append("&y=");
                stringBuffer.append(this.d);
                stringBuffer.append("&lang=en&size=1&scale=1&style=7");
            } else if (MapsInitializer.isLoadWorldGridMap()) {
                stringBuffer.append("&x=");
                stringBuffer.append(this.c);
                stringBuffer.append("&y=");
                stringBuffer.append(this.d);
                stringBuffer.append("&z=");
                stringBuffer.append(this.e);
                stringBuffer.append("&ds=0");
                stringBuffer.append("&dpitype=webrd");
                stringBuffer.append("&lang=");
                stringBuffer.append(this.f);
                stringBuffer.append("&scale=2");
            }
            return this.g + appendTsScode(stringBuffer.toString());
        }
    }

    public df(MapConfig mapConfig) {
        this.c = mapConfig;
    }

    private byte[] a(int i, int i2, int i3, String str) throws IOException {
        try {
            return new a(i, i2, i3, str).makeHttpRequestWithInterrupted();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.amap.api.maps.model.TileProvider
    public final Tile getTile(int i, int i2, int i3) {
        try {
            if (!this.d) {
                if (this.c.getMapLanguage().equals("zh_cn")) {
                    if (!MapsInitializer.isLoadWorldGridMap()) {
                        return TileProvider.NO_TILE;
                    }
                    if (i3 < 6 || dr.a(i, i2, i3)) {
                        return TileProvider.NO_TILE;
                    }
                } else if (!MapsInitializer.isLoadWorldGridMap() && i3 >= 6 && !dr.a(i, i2, i3)) {
                    return TileProvider.NO_TILE;
                }
            }
            MapConfig mapConfig = this.c;
            byte[] a2 = a(i, i2, i3, mapConfig != null ? mapConfig.getMapLanguage() : "zh_cn");
            return a2 == null ? TileProvider.NO_TILE : Tile.obtain(this.f2534a, this.b, a2);
        } catch (IOException unused) {
            return TileProvider.NO_TILE;
        }
    }

    @Override // com.amap.api.maps.model.TileProvider
    public final int getTileHeight() {
        return this.b;
    }

    @Override // com.amap.api.maps.model.TileProvider
    public final int getTileWidth() {
        return this.f2534a;
    }
}
