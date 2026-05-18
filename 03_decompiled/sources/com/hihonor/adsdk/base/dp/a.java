package com.hihonor.adsdk.base.dp;

import androidx.room.TypeConverter;
import com.hihonor.adsdk.base.bean.DetailPageCtrl;
import com.hihonor.adsdk.base.bean.Style;
import com.hihonor.adsdk.base.bean.TrackUrl;
import com.hihonor.adsdk.base.bean.Video;
import com.hihonor.adsdk.base.j.g;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private static final String hnadsa = "BaseAdConverter";

    @TypeConverter
    public static String hnadsa(Video video) {
        return g.hnadsa(video);
    }

    @TypeConverter
    public static String hnadsb(List<String> list) {
        return g.hnadsa(list);
    }

    @TypeConverter
    public static List<String> hnadsc(String str) {
        return g.hnadsc(str, String.class);
    }

    @TypeConverter
    public static Style hnadsd(String str) {
        return (Style) g.hnadsa(str, Style.class);
    }

    @TypeConverter
    public static TrackUrl hnadse(String str) {
        return (TrackUrl) g.hnadsa(str, TrackUrl.class);
    }

    @TypeConverter
    public static Video hnadsf(String str) {
        return (Video) g.hnadsa(str, Video.class);
    }

    @TypeConverter
    public static String hnadsa(TrackUrl trackUrl) {
        return g.hnadsa(trackUrl);
    }

    @TypeConverter
    public static DetailPageCtrl hnadsb(String str) {
        return (DetailPageCtrl) g.hnadsa(str, DetailPageCtrl.class);
    }

    @TypeConverter
    public static List<Integer> hnadsa(String str) {
        return g.hnadsc(str, Integer.class);
    }

    @TypeConverter
    public static String hnadsa(List<Integer> list) {
        return g.hnadsa(list);
    }

    @TypeConverter
    public static String hnadsa(Style style) {
        return g.hnadsa(style);
    }

    @TypeConverter
    public static String hnadsa(DetailPageCtrl detailPageCtrl) {
        return g.hnadsa(detailPageCtrl);
    }
}
