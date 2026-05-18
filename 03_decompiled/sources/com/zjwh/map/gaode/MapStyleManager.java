package com.zjwh.map.gaode;

import android.content.Context;
import com.amap.api.maps.model.CustomMapStyleOptions;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class MapStyleManager {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x000f -> B:6:0x001e). Please report as a decompilation issue!!! */
    private byte[] convert2ByteArray(InputStream inputStream) {
        byte[] bArr = null;
        try {
            try {
                try {
                    bArr = new byte[inputStream.available()];
                    inputStream.read(bArr);
                    inputStream.close();
                    inputStream = inputStream;
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                inputStream = inputStream;
                if (inputStream != null) {
                    inputStream.close();
                    inputStream = inputStream;
                }
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            inputStream = e3;
        }
        return bArr;
    }

    public CustomMapStyleOptions getStyleOptions(Context context) {
        CustomMapStyleOptions customMapStyleOptions = new CustomMapStyleOptions();
        try {
            customMapStyleOptions.setEnable(true).setStyleData(convert2ByteArray(context.getAssets().open("style.data"))).setStyleExtraData(convert2ByteArray(context.getAssets().open("style_extra.data")));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return customMapStyleOptions;
    }
}
