package com.google.mediapipe.framework.image;

import com.google.mediapipe.framework.image.MPImageProperties;
import defpackage.lwH0w;
import defpackage.xd5R7wH;

/* renamed from: com.google.mediapipe.framework.image.$AutoValue_MPImageProperties, reason: invalid class name */
/* loaded from: classes2.dex */
abstract class C$AutoValue_MPImageProperties extends MPImageProperties {
    private final int imageFormat;
    private final int storageType;

    /* renamed from: com.google.mediapipe.framework.image.$AutoValue_MPImageProperties$Builder */
    public static class Builder extends MPImageProperties.Builder {
        private Integer imageFormat;
        private Integer storageType;

        @Override // com.google.mediapipe.framework.image.MPImageProperties.Builder
        public MPImageProperties build() {
            String str = this.imageFormat == null ? " imageFormat" : "";
            if (this.storageType == null) {
                str = str.concat(" storageType");
            }
            if (str.isEmpty()) {
                return new AutoValue_MPImageProperties(this.imageFormat.intValue(), this.storageType.intValue());
            }
            xd5R7wH.UgSSdblux("Missing required properties:".concat(str));
            return null;
        }

        @Override // com.google.mediapipe.framework.image.MPImageProperties.Builder
        public MPImageProperties.Builder setImageFormat(int i) {
            this.imageFormat = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.mediapipe.framework.image.MPImageProperties.Builder
        public MPImageProperties.Builder setStorageType(int i) {
            this.storageType = Integer.valueOf(i);
            return this;
        }
    }

    public C$AutoValue_MPImageProperties(int i, int i2) {
        this.imageFormat = i;
        this.storageType = i2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof MPImageProperties) {
            MPImageProperties mPImageProperties = (MPImageProperties) obj;
            if (this.imageFormat == mPImageProperties.getImageFormat() && this.storageType == mPImageProperties.getStorageType()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.mediapipe.framework.image.MPImageProperties
    public int getImageFormat() {
        return this.imageFormat;
    }

    @Override // com.google.mediapipe.framework.image.MPImageProperties
    public int getStorageType() {
        return this.storageType;
    }

    @Override // com.google.mediapipe.framework.image.MPImageProperties
    public int hashCode() {
        return this.storageType ^ ((this.imageFormat ^ 1000003) * 1000003);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MPImageProperties{imageFormat=");
        sb.append(this.imageFormat);
        sb.append(", storageType=");
        return lwH0w.QVd7WzeM("}", this.storageType, sb);
    }
}
