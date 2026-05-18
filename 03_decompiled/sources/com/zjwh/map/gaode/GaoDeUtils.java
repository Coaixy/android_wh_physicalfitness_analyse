package com.zjwh.map.gaode;

import android.content.Context;
import android.widget.ImageView;
import com.amap.api.maps.AMapUtils;
import com.amap.api.maps.CoordinateConverter;
import com.amap.api.maps.model.LatLng;
import com.zjwh.sw.map.entity.SWLatLng;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeUtils {
    private static ImageView mBitmap;

    public static String formatDateTime(long j) {
        return j <= 0 ? "" : new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).format(Long.valueOf(j));
    }

    public static double getDistance(double d, double d2, double d3, double d4) {
        if (d3 <= 0.0d || d4 <= 0.0d) {
            return 0.0d;
        }
        return AMapUtils.calculateLineDistance(new LatLng(d3, d4), new LatLng(d, d2));
    }

    public static double getNearestDistance(double d, double d2, double d3) {
        double d4 = d2 * d2;
        double d5 = d3 * d3;
        double d6 = d * d;
        if (d4 >= d5 + d6) {
            return d3;
        }
        if (d5 >= d4 + d6) {
            return d2;
        }
        double d7 = ((d + d2) + d3) / 2.0d;
        return (Math.sqrt((((d7 - d) * d7) * (d7 - d2)) * (d7 - d3)) * 2.0d) / d;
    }

    public static ImageView getmBitmap() {
        return mBitmap;
    }

    public static SWLatLng initLatLng(double d, double d2, double d3, double d4, Context context) {
        return initLatLng(new SWLatLng(d, d2, d3, d4), context);
    }

    public static boolean needUpdateOfflinePackage() {
        return false;
    }

    public static boolean ptInPolygon(LatLng latLng, List<LatLng> list) {
        int size = list.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            LatLng latLng2 = list.get(i);
            i++;
            LatLng latLng3 = list.get(i % list.size());
            double d = latLng2.longitude;
            double d2 = latLng3.longitude;
            if (d != d2 && latLng.longitude >= Math.min(d, d2) && latLng.longitude < Math.max(latLng2.longitude, latLng3.longitude)) {
                double d3 = latLng.longitude;
                double d4 = latLng2.longitude;
                double d5 = latLng3.latitude;
                double d6 = latLng2.latitude;
                if ((((d3 - d4) * (d5 - d6)) / (latLng3.longitude - d4)) + d6 > latLng.latitude) {
                    i2++;
                }
            }
        }
        return i2 % 2 == 1;
    }

    public static void setmBitmap(ImageView imageView) {
        mBitmap = imageView;
    }

    public static SWLatLng initLatLng(SWLatLng sWLatLng, Context context) {
        if (sWLatLng.getGLat() < 1.0d || sWLatLng.getGLon() < 1.0d) {
            CoordinateConverter coordinateConverter = new CoordinateConverter(context);
            coordinateConverter.from(CoordinateConverter.CoordType.BAIDU).coord(new LatLng(sWLatLng.getBLat(), sWLatLng.getBLon()));
            LatLng convert = coordinateConverter.convert();
            sWLatLng.setGLat(convert.latitude);
            sWLatLng.setGLon(convert.longitude);
        }
        return sWLatLng;
    }
}
