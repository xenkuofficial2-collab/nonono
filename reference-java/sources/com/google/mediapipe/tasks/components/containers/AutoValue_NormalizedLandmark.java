package com.google.mediapipe.tasks.components.containers;

import defpackage.hLre3N;
import java.util.Optional;

/* loaded from: classes2.dex */
final class AutoValue_NormalizedLandmark extends NormalizedLandmark {
    private final Optional<Float> presence;
    private final Optional<Float> visibility;
    private final float x;
    private final float y;
    private final float z;

    public AutoValue_NormalizedLandmark(float f, float f2, float f3, Optional<Float> optional, Optional<Float> optional2) {
        this.x = f;
        this.y = f2;
        this.z = f3;
        if (optional == null) {
            hLre3N.HFMOOd6dn("Null visibility");
            throw null;
        }
        this.visibility = optional;
        if (optional2 != null) {
            this.presence = optional2;
        } else {
            hLre3N.HFMOOd6dn("Null presence");
            throw null;
        }
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedLandmark
    public Optional<Float> presence() {
        return this.presence;
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedLandmark
    public Optional<Float> visibility() {
        return this.visibility;
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedLandmark
    public float x() {
        return this.x;
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedLandmark
    public float y() {
        return this.y;
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedLandmark
    public float z() {
        return this.z;
    }
}
