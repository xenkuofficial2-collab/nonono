package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Rm7UYhg {
    public final float HFMOOd6dn;
    public final float UgSSdblux;
    public final float ezDzCv6;
    public final float f6rOkeW;
    public final float l844Z;
    public final float ul9uLJUM;
    public final float whjgU;

    public Rm7UYhg(float f, float f2, float f3, float f4, float f5, float f6, float UI_f7) {
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = f3;
        this.ul9uLJUM = f4;
        this.l844Z = f5;
        this.UgSSdblux = f6;
        this.HFMOOd6dn = UI_f7;
    }

    public static Rm7UYhg ezDzCv6(Rm7UYhg rm7UYhg, float f, float f2, float f3, float f4, float f5, float f6, float UI_f7, int i) {
        if ((i & 1) != 0) {
            f = rm7UYhg.f6rOkeW;
        }
        float f8 = f;
        if ((i & 2) != 0) {
            f2 = rm7UYhg.whjgU;
        }
        float Ads_f9 = f2;
        if ((i & 4) != 0) {
            f3 = rm7UYhg.ezDzCv6;
        }
        float f10 = f3;
        if ((i & 8) != 0) {
            f4 = rm7UYhg.ul9uLJUM;
        }
        float f11 = f4;
        if ((i & 16) != 0) {
            f5 = rm7UYhg.l844Z;
        }
        float f12 = f5;
        if ((i & 32) != 0) {
            f6 = rm7UYhg.UgSSdblux;
        }
        float f13 = f6;
        if ((i & 64) != 0) {
            UI_f7 = rm7UYhg.HFMOOd6dn;
        }
        rm7UYhg.getClass();
        return new Rm7UYhg(f8, Ads_f9, f10, f11, f12, f13, UI_f7);
    }

    public final Rm7UYhg HFMOOd6dn(float f, float f2, float f3, float f4, float f5) {
        if (f <= TimelineKeyframeEngine.ezDzCv6) {
            return this;
        }
        float f6 = this.ezDzCv6;
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f6 / f, 0.01f, 20.0f);
        float UI_f7 = (f5 * f6) / (f4 < 1.0f ? 1.0f : f4);
        float f8 = 1.0f - (j8bBm6Bc / f6);
        return ezDzCv6(this, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Token.FOR).l844Z(f2 * UI_f7 * f8, f3 * UI_f7 * f8);
    }

    public final Rm7UYhg UgSSdblux(float f, float f2, float f3) {
        if (f3 < 1.0f) {
            f3 = 1.0f;
        }
        float f4 = 180.0f / f3;
        return ezDzCv6(this, ((((((f * f4) + this.f6rOkeW) + 180.0f) % 360.0f) + 360.0f) % 360.0f) - 180.0f, EffectDef_p54LN8d.j8bBm6Bc(this.whjgU - (f2 * f4), -90.0f, 90.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Token.BREAK);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rm7UYhg)) {
            return false;
        }
        Rm7UYhg rm7UYhg = (Rm7UYhg) obj;
        return Float.compare(this.f6rOkeW, rm7UYhg.f6rOkeW) == 0 && Float.compare(this.whjgU, rm7UYhg.whjgU) == 0 && Float.compare(this.ezDzCv6, rm7UYhg.ezDzCv6) == 0 && Float.compare(this.ul9uLJUM, rm7UYhg.ul9uLJUM) == 0 && Float.compare(this.l844Z, rm7UYhg.l844Z) == 0 && Float.compare(this.UgSSdblux, rm7UYhg.UgSSdblux) == 0 && Float.compare(this.HFMOOd6dn, rm7UYhg.HFMOOd6dn) == 0;
    }

    public final ixiNe f6rOkeW(float f) {
        float tan = (f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)));
        float f2 = this.HFMOOd6dn;
        return new ixiNe(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (1.0f - f2) * tan, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f2, 187);
    }

    public final int hashCode() {
        return Float.hashCode(this.HFMOOd6dn) + lwH0w.whjgU(this.UgSSdblux, lwH0w.whjgU(this.l844Z, lwH0w.whjgU(this.ul9uLJUM, lwH0w.whjgU(this.ezDzCv6, lwH0w.whjgU(this.whjgU, Float.hashCode(this.f6rOkeW) * 31, 31), 31), 31), 31), 31);
    }

    public final Rm7UYhg l844Z(float f, float f2) {
        float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(-this.whjgU, -this.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, f, f2, TimelineKeyframeEngine.ezDzCv6);
        return ezDzCv6(this, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, this.ul9uLJUM + OOSfM96gc[0], this.l844Z + OOSfM96gc[1], this.UgSSdblux + OOSfM96gc[2], TimelineKeyframeEngine.ezDzCv6, 71);
    }

    public final String toString() {
        StringBuilder LjzdkTaiR = H6OWkXZ5h.LjzdkTaiR(this.f6rOkeW, this.whjgU, "Edit3DOrbit(yaw=", ", pitch=", ", distance=");
        H6OWkXZ5h.wG8XtF(LjzdkTaiR, this.ezDzCv6, ", pivotX=", this.ul9uLJUM, ", pivotY=");
        H6OWkXZ5h.wG8XtF(LjzdkTaiR, this.l844Z, ", pivotZ=", this.UgSSdblux, ", lens=");
        return H6OWkXZ5h.v1apS(LjzdkTaiR, this.HFMOOd6dn, ")");
    }

    public final float[] ul9uLJUM(float f, float f2, float f3) {
        float[] HyZdy = EffectDef_vg0.HyZdy(new m9fuUr(((-f) / 2.0f) - this.ul9uLJUM, ((-f2) / 2.0f) - this.l844Z, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, this.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1788), f, f2);
        float[] HyZdy2 = EffectDef_vg0.HyZdy(new m9fuUr(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, this.f6rOkeW, 1023), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        return DepthMeshTextureRenderer.BeCsUfuE(EffectDef_vg0.HyZdy(new m9fuUr(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (this.ezDzCv6 - 1.0f) * ((f3 / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)))) * this.HFMOOd6dn, this.whjgU, TimelineKeyframeEngine.ezDzCv6, 1279), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6), DepthMeshTextureRenderer.BeCsUfuE(HyZdy2, HyZdy));
    }

    public final DataModel_yluye whjgU(float f, float f2) {
        float tan = ((f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)))) * this.HFMOOd6dn * this.ezDzCv6;
        float abs = Math.abs(this.UgSSdblux) + Math.abs(this.l844Z) + Math.abs(this.ul9uLJUM) + f2;
        float f3 = 0.02f * tan;
        if (f3 < 0.001f) {
            f3 = 0.001f;
        }
        Float valueOf = Float.valueOf(f3);
        if (abs < 1.0f) {
            abs = 1.0f;
        }
        return new DataModel_yluye(valueOf, Float.valueOf(tan + abs));
    }

    public /* synthetic */ Rm7UYhg() {
        this(-30.0f, -15.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
    }
}
