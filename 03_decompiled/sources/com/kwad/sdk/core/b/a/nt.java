package com.kwad.sdk.core.b.a;

import com.kwad.components.core.video.a.d;
import com.yfanads.ads.chanel.ks.utils.KSUtil;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class nt implements com.kwad.sdk.core.d<d.b> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(d.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(d.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(d.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.anK = jSONObject.optLong("start_play_duration_ms");
        bVar.anL = jSONObject.optLong("first_frame_duration_ms");
        bVar.anM = jSONObject.optLong("block_total_duration_ms");
        bVar.videoDuration = jSONObject.optLong("video_duration_ms");
        bVar.anp = jSONObject.optInt("block_times");
        bVar.videoUrl = jSONObject.optString("video_url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(bVar.videoUrl)) {
            bVar.videoUrl = "";
        }
        bVar.llsid = jSONObject.optLong(KSUtil.REQUEST_ID);
        bVar.creativeId = jSONObject.optLong("creative_id");
        bVar.authorId = jSONObject.optLong("ad_info_uid");
        bVar.anI = jSONObject.optString("ad_info_user_name");
        if (obj.toString().equals(bVar.anI)) {
            bVar.anI = "";
        }
        bVar.adStyle = jSONObject.optInt("ad_style");
        bVar.anJ = jSONObject.optInt("ad_media_player_type");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(d.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = bVar.anK;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "start_play_duration_ms", j);
        }
        long j2 = bVar.anL;
        if (j2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "first_frame_duration_ms", j2);
        }
        long j3 = bVar.anM;
        if (j3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "block_total_duration_ms", j3);
        }
        long j4 = bVar.videoDuration;
        if (j4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "video_duration_ms", j4);
        }
        int i = bVar.anp;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "block_times", i);
        }
        String str = bVar.videoUrl;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "video_url", bVar.videoUrl);
        }
        long j5 = bVar.llsid;
        if (j5 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, KSUtil.REQUEST_ID, j5);
        }
        long j6 = bVar.creativeId;
        if (j6 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "creative_id", j6);
        }
        long j7 = bVar.authorId;
        if (j7 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "ad_info_uid", j7);
        }
        String str2 = bVar.anI;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "ad_info_user_name", bVar.anI);
        }
        int i2 = bVar.adStyle;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "ad_style", i2);
        }
        int i3 = bVar.anJ;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "ad_media_player_type", i3);
        }
        return jSONObject;
    }
}
