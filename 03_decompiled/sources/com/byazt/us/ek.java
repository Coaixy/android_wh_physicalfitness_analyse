package com.byazt.us;

import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface ek {
    String getCacheParentDir();

    String getCid();

    String getCodeId();

    int getConnectTimeOutMills();

    long getCurrent();

    mi getCurrentVideoInfo();

    Object getExtra(String str);

    String getFileNameKey();

    int getHeight();

    String getLogExtra();

    JSONObject getPassThroughJson();

    int getPitayaCacheSize();

    int getPitayaCode();

    String getPitayaErrorMsg();

    float getPlaySpeedRatio();

    List<String> getPlayTrackUrls();

    int getPlayerType();

    int getPreloadSize();

    int getReadTimeOutMills();

    int getScene();

    int getSourceType();

    String getUrl();

    int getVideoEncodeType();

    mi getVideoH264();

    mi getVideoH265();

    long getVideoSize();

    int getVideoSkipResult();

    int getWidth();

    int getWriteTimeOutMills();

    boolean isAudio();

    boolean isH265();

    boolean isPreloadAll();

    boolean isQuiet();

    void putExtra(String str, Object obj);

    Object removeExtra(String str);

    void setAudio(boolean z);

    void setCacheParentDir(String str);

    void setCid(String str);

    void setCodeId(String str);

    void setConnectTimeOutMills(int i);

    void setCurrent(long j);

    void setHeight(int i);

    void setLogExtra(String str);

    void setPlayTrackUrls(List<String> list);

    void setPlayerType(int i);

    void setQuiet(boolean z);

    void setReadTimeOutMills(int i);

    void setScene(int i);

    void setSourceType(int i);

    void setVideoEncodeType(int i);

    void setVideoH264(mi miVar);

    void setVideoH265(mi miVar);

    void setVideoSkipResult(int i);

    void setWidth(int i);

    void setWriteTimeOutMills(int i);
}
