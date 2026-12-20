package com.google.mediapipe.framework.image;

import com.google.mediapipe.framework.image.C$AutoValue_MPImageProperties;

/* loaded from: classes2.dex */
public abstract class MPImageProperties {

    public static abstract class Builder {
        public abstract MPImageProperties build();

        public abstract Builder setImageFormat(int i);

        public abstract Builder setStorageType(int i);
    }

    public static Builder builder() {
        return new C$AutoValue_MPImageProperties.Builder();
    }

    public abstract int getImageFormat();

    public abstract int getStorageType();

    public abstract int hashCode();
}
