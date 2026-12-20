package defpackage;

/* loaded from: classes2.dex */
public final class PEyeilhN4 {
    public Graphics_d1CbL f6rOkeW = null;
    public Graphics_YU2hfiI whjgU = null;
    public IPZeZUvD1 ezDzCv6 = null;
    public OEaAD ul9uLJUM = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PEyeilhN4)) {
            return false;
        }
        PEyeilhN4 pEyeilhN4 = (PEyeilhN4) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, pEyeilhN4.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, pEyeilhN4.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, pEyeilhN4.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, pEyeilhN4.ul9uLJUM);
    }

    public final int hashCode() {
        Graphics_d1CbL d1cbl = this.f6rOkeW;
        int hashCode = (d1cbl == null ? 0 : d1cbl.hashCode()) * 31;
        Graphics_YU2hfiI yU2hfiI = this.whjgU;
        int hashCode2 = (hashCode + (yU2hfiI == null ? 0 : yU2hfiI.hashCode())) * 31;
        IPZeZUvD1 iPZeZUvD1 = this.ezDzCv6;
        int hashCode3 = (hashCode2 + (iPZeZUvD1 == null ? 0 : iPZeZUvD1.hashCode())) * 31;
        OEaAD oEaAD = this.ul9uLJUM;
        return hashCode3 + (oEaAD != null ? oEaAD.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f6rOkeW + ", canvas=" + this.whjgU + ", canvasDrawScope=" + this.ezDzCv6 + ", borderPath=" + this.ul9uLJUM + ')';
    }
}
