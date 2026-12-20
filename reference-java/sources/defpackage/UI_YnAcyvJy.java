package defpackage;

import android.content.Context;
import android.widget.EdgeEffect;

/* loaded from: classes.dex */
public final class UI_YnAcyvJy extends EdgeEffect {
    public final float f6rOkeW;
    public float whjgU;

    public UI_YnAcyvJy(Context context) {
        super(context);
        this.f6rOkeW = EffectDef_ahYTF0COw.whjgU(context).ADIKda * 1.0f;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i) {
        this.whjgU = TimelineKeyframeEngine.ezDzCv6;
        super.onAbsorb(i);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f, float f2) {
        this.whjgU = TimelineKeyframeEngine.ezDzCv6;
        super.onPull(f, f2);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.whjgU = TimelineKeyframeEngine.ezDzCv6;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f) {
        this.whjgU = TimelineKeyframeEngine.ezDzCv6;
        super.onPull(f);
    }
}
