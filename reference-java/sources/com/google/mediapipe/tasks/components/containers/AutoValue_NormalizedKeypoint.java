package com.google.mediapipe.tasks.components.containers;

import defpackage.hLre3N;
import java.util.Optional;

/* loaded from: classes2.dex */
final class AutoValue_NormalizedKeypoint extends NormalizedKeypoint {
    private final Optional<String> label;
    private final Optional<Float> score;
    private final float x;
    private final float y;

    public AutoValue_NormalizedKeypoint(float f, float f2, Optional<String> optional, Optional<Float> optional2) {
        this.x = f;
        this.y = f2;
        if (optional == null) {
            hLre3N.HFMOOd6dn("Null label");
            throw null;
        }
        this.label = optional;
        if (optional2 != null) {
            this.score = optional2;
        } else {
            hLre3N.HFMOOd6dn("Null score");
            throw null;
        }
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedKeypoint
    public Optional<String> label() {
        return this.label;
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedKeypoint
    public Optional<Float> score() {
        return this.score;
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedKeypoint
    public float x() {
        return this.x;
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedKeypoint
    public float y() {
        return this.y;
    }
}
