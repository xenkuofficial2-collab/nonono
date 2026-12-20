package defpackage;

/* loaded from: classes2.dex */
public final class xUxCQX3 implements nAQQfTi9 {
    public final yuVIJjIt AAWjF6fH;
    public final float ADIKda;
    public final float HFMOOd6dn;
    public final PoseTrack_mQg0fh QVd7WzeM;
    public final float UgSSdblux;
    public final float ezDzCv6;
    public final float f6rOkeW;
    public final float l844Z;
    public final float pCMOplmOO;
    public final float ul9uLJUM;
    public final float whjgU;

    public xUxCQX3(float f, float f2, float f3, float f4, float f5, float f6, float UI_f7, float f8, float Ads_f9, yuVIJjIt yuvijjit, PoseTrack_mQg0fh mqg0fh) {
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = f3;
        this.ul9uLJUM = f4;
        this.l844Z = f5;
        this.UgSSdblux = f6;
        this.HFMOOd6dn = UI_f7;
        this.pCMOplmOO = f8;
        this.ADIKda = Ads_f9;
        this.AAWjF6fH = yuvijjit;
        this.QVd7WzeM = mqg0fh;
    }

    @Override // defpackage.nAQQfTi9
    public final awtYwvbE AAWjF6fH(float f, float f2) {
        float f3 = f - (this.pCMOplmOO / 2.0f);
        float f4 = f2 - (this.ADIKda / 2.0f);
        GXIrryl0 vm8bbaTX = EffectDef_gFtJR2g0.vm8bbaTX((Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32), this.AAWjF6fH.whjgU);
        if (vm8bbaTX == null) {
            return null;
        }
        long j = vm8bbaTX.f6rOkeW;
        return new awtYwvbE(Float.intBitsToFloat((int) (j >> 32)) * this.ul9uLJUM, Float.intBitsToFloat((int) (j & 4294967295L)) * this.l844Z);
    }

    @Override // defpackage.nAQQfTi9
    public final GLRender_NOXDWhz ADIKda(String str) {
        return null;
    }

    @Override // defpackage.nAQQfTi9
    public final float ETXmI() {
        return this.f6rOkeW;
    }

    @Override // defpackage.nAQQfTi9
    public final float[] HFMOOd6dn(String str) {
        return null;
    }

    @Override // defpackage.nAQQfTi9
    public final awtYwvbE K9OlLG(String str) {
        GXIrryl0 gXIrryl0 = (GXIrryl0) this.QVd7WzeM.invoke(str);
        if (gXIrryl0 == null) {
            return null;
        }
        long j = gXIrryl0.f6rOkeW;
        return new awtYwvbE((this.pCMOplmOO / 2.0f) + Float.intBitsToFloat((int) (j >> 32)), (this.ADIKda / 2.0f) + Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    @Override // defpackage.nAQQfTi9
    public final awtYwvbE LyrUgTu(float f, float f2) {
        float f3 = f / this.ul9uLJUM;
        float f4 = f2 / this.l844Z;
        GXIrryl0 vm8bbaTX = EffectDef_gFtJR2g0.vm8bbaTX((Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32), this.AAWjF6fH.f6rOkeW);
        if (vm8bbaTX == null) {
            return null;
        }
        long j = vm8bbaTX.f6rOkeW;
        return new awtYwvbE((this.pCMOplmOO / 2.0f) + Float.intBitsToFloat((int) (j >> 32)), (this.ADIKda / 2.0f) + Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    @Override // defpackage.nAQQfTi9
    public final float QVd7WzeM() {
        return this.ADIKda;
    }

    @Override // defpackage.nAQQfTi9
    public final float UgSSdblux() {
        return this.HFMOOd6dn;
    }

    @Override // defpackage.nAQQfTi9
    public final float VqSO4Lt() {
        return this.ezDzCv6;
    }

    @Override // defpackage.nAQQfTi9
    public final float pCMOplmOO() {
        return this.whjgU;
    }

    @Override // defpackage.nAQQfTi9
    public final float[] wZgCypW(float f) {
        awtYwvbE LyrUgTu;
        awtYwvbE LyrUgTu2;
        awtYwvbE LyrUgTu3;
        if (f > TimelineKeyframeEngine.ezDzCv6 || (LyrUgTu = LyrUgTu(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6)) == null || (LyrUgTu2 = LyrUgTu(1.0f, TimelineKeyframeEngine.ezDzCv6)) == null || (LyrUgTu3 = LyrUgTu(TimelineKeyframeEngine.ezDzCv6, 1.0f)) == null) {
            return null;
        }
        float f2 = LyrUgTu2.f6rOkeW;
        float f3 = LyrUgTu.f6rOkeW;
        float f4 = LyrUgTu2.whjgU;
        float f5 = LyrUgTu.whjgU;
        return new float[]{f2 - f3, f4 - f5, LyrUgTu3.f6rOkeW - f3, LyrUgTu3.whjgU - f5, f3, f5};
    }

    @Override // defpackage.nAQQfTi9
    public final float whjgU() {
        return this.UgSSdblux;
    }

    @Override // defpackage.nAQQfTi9
    public final float yzolvGg() {
        return this.pCMOplmOO;
    }
}
