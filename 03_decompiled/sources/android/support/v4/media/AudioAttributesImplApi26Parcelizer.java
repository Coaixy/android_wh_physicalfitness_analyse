package android.support.v4.media;

import androidx.annotation.RestrictTo;
import androidx.media.AudioAttributesImplApi26;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public final class AudioAttributesImplApi26Parcelizer extends androidx.media.AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(VersionedParcel parcel) {
        return androidx.media.AudioAttributesImplApi26Parcelizer.read(parcel);
    }

    public static void write(AudioAttributesImplApi26 obj, VersionedParcel parcel) {
        androidx.media.AudioAttributesImplApi26Parcelizer.write(obj, parcel);
    }
}
