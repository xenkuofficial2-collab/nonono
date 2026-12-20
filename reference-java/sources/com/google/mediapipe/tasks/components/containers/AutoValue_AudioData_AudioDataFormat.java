package com.google.mediapipe.tasks.components.containers;

import com.google.mediapipe.tasks.components.containers.AudioData;
import defpackage.H6OWkXZ5h;
import defpackage.xd5R7wH;

/* loaded from: classes2.dex */
final class AutoValue_AudioData_AudioDataFormat extends AudioData.AudioDataFormat {
    private final int numOfChannels;
    private final float sampleRate;

    public static final class Builder extends AudioData.AudioDataFormat.Builder {
        private Integer numOfChannels;
        private Float sampleRate;

        @Override // com.google.mediapipe.tasks.components.containers.AudioData.AudioDataFormat.Builder
        public AudioData.AudioDataFormat autoBuild() {
            String str = this.numOfChannels == null ? " numOfChannels" : "";
            if (this.sampleRate == null) {
                str = str.concat(" sampleRate");
            }
            if (str.isEmpty()) {
                return new AutoValue_AudioData_AudioDataFormat(this.numOfChannels.intValue(), this.sampleRate.floatValue());
            }
            xd5R7wH.UgSSdblux("Missing required properties:".concat(str));
            return null;
        }

        @Override // com.google.mediapipe.tasks.components.containers.AudioData.AudioDataFormat.Builder
        public AudioData.AudioDataFormat.Builder setNumOfChannels(int i) {
            this.numOfChannels = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.mediapipe.tasks.components.containers.AudioData.AudioDataFormat.Builder
        public AudioData.AudioDataFormat.Builder setSampleRate(float f) {
            this.sampleRate = Float.valueOf(f);
            return this;
        }
    }

    private AutoValue_AudioData_AudioDataFormat(int i, float f) {
        this.numOfChannels = i;
        this.sampleRate = f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AudioData.AudioDataFormat) {
            AudioData.AudioDataFormat audioDataFormat = (AudioData.AudioDataFormat) obj;
            if (this.numOfChannels == audioDataFormat.getNumOfChannels() && Float.floatToIntBits(this.sampleRate) == Float.floatToIntBits(audioDataFormat.getSampleRate())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.mediapipe.tasks.components.containers.AudioData.AudioDataFormat
    public int getNumOfChannels() {
        return this.numOfChannels;
    }

    @Override // com.google.mediapipe.tasks.components.containers.AudioData.AudioDataFormat
    public float getSampleRate() {
        return this.sampleRate;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.sampleRate) ^ ((this.numOfChannels ^ 1000003) * 1000003);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioDataFormat{numOfChannels=");
        sb.append(this.numOfChannels);
        sb.append(", sampleRate=");
        return H6OWkXZ5h.v1apS(sb, this.sampleRate, "}");
    }
}
