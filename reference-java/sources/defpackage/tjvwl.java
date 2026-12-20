package defpackage;

/* loaded from: classes.dex */
public final class tjvwl implements QSmcwHoKz {
    public final TSR4P ezDzCv6;
    public final TSR4P f6rOkeW;
    public final TSR4P ul9uLJUM;
    public final TSR4P whjgU;

    public tjvwl(TSR4P tsr4p, TSR4P tsr4p2, TSR4P tsr4p3, TSR4P tsr4p4) {
        this.f6rOkeW = tsr4p;
        this.whjgU = tsr4p2;
        this.ezDzCv6 = tsr4p3;
        this.ul9uLJUM = tsr4p4;
    }

    public static tjvwl whjgU(tjvwl tjvwlVar, TSR4P tsr4p, TSR4P tsr4p2, TSR4P tsr4p3, TSR4P tsr4p4, int i) {
        if ((i & 1) != 0) {
            tsr4p = tjvwlVar.f6rOkeW;
        }
        if ((i & 2) != 0) {
            tsr4p2 = tjvwlVar.whjgU;
        }
        if ((i & 4) != 0) {
            tsr4p3 = tjvwlVar.ezDzCv6;
        }
        if ((i & 8) != 0) {
            tsr4p4 = tjvwlVar.ul9uLJUM;
        }
        tjvwlVar.getClass();
        return new tjvwl(tsr4p, tsr4p2, tsr4p3, tsr4p4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tjvwl)) {
            return false;
        }
        tjvwl tjvwlVar = (tjvwl) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, tjvwlVar.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, tjvwlVar.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, tjvwlVar.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, tjvwlVar.ul9uLJUM);
    }

    @Override // defpackage.QSmcwHoKz
    public final EffectDef_ZbzY8 f6rOkeW(long j, bf7HG bf7hg, RIs4oPKOG rIs4oPKOG) {
        float f6rOkeW = this.f6rOkeW.f6rOkeW(j, rIs4oPKOG);
        float f6rOkeW2 = this.whjgU.f6rOkeW(j, rIs4oPKOG);
        float f6rOkeW3 = this.ezDzCv6.f6rOkeW(j, rIs4oPKOG);
        float f6rOkeW4 = this.ul9uLJUM.f6rOkeW(j, rIs4oPKOG);
        float whjgU = gGXc3OEx.whjgU(j);
        float f = f6rOkeW + f6rOkeW4;
        if (f > whjgU) {
            float f2 = whjgU / f;
            f6rOkeW *= f2;
            f6rOkeW4 *= f2;
        }
        float f3 = f6rOkeW2 + f6rOkeW3;
        if (f3 > whjgU) {
            float f4 = whjgU / f3;
            f6rOkeW2 *= f4;
            f6rOkeW3 *= f4;
        }
        if (f6rOkeW < TimelineKeyframeEngine.ezDzCv6 || f6rOkeW2 < TimelineKeyframeEngine.ezDzCv6 || f6rOkeW3 < TimelineKeyframeEngine.ezDzCv6 || f6rOkeW4 < TimelineKeyframeEngine.ezDzCv6) {
            StringBuilder LjzdkTaiR = H6OWkXZ5h.LjzdkTaiR(f6rOkeW, f6rOkeW2, "Corner size in Px can't be negative(topStart = ", ", topEnd = ", ", bottomEnd = ");
            LjzdkTaiR.append(f6rOkeW3);
            LjzdkTaiR.append(", bottomStart = ");
            LjzdkTaiR.append(f6rOkeW4);
            LjzdkTaiR.append(")!");
            DpV6Uo.f6rOkeW(LjzdkTaiR.toString());
        }
        if (f6rOkeW + f6rOkeW2 + f6rOkeW3 + f6rOkeW4 == TimelineKeyframeEngine.ezDzCv6) {
            return new f0T4Eu(PoseTrack_RG1xsfDXV.ezDzCv6(0L, j));
        }
        G47j96X ezDzCv6 = PoseTrack_RG1xsfDXV.ezDzCv6(0L, j);
        bf7HG bf7hg2 = bf7HG.ADIKda;
        float f5 = bf7hg == bf7hg2 ? f6rOkeW : f6rOkeW2;
        long floatToRawIntBits = (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L);
        if (bf7hg == bf7hg2) {
            f6rOkeW = f6rOkeW2;
        }
        long floatToRawIntBits2 = (Float.floatToRawIntBits(f6rOkeW) << 32) | (Float.floatToRawIntBits(f6rOkeW) & 4294967295L);
        float f6 = bf7hg == bf7hg2 ? f6rOkeW3 : f6rOkeW4;
        long floatToRawIntBits3 = (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L);
        if (bf7hg != bf7hg2) {
            f6rOkeW4 = f6rOkeW3;
        }
        return new C1gnnE(new BseKmlQs(ezDzCv6.f6rOkeW, ezDzCv6.whjgU, ezDzCv6.ezDzCv6, ezDzCv6.ul9uLJUM, floatToRawIntBits, floatToRawIntBits2, floatToRawIntBits3, (Float.floatToRawIntBits(f6rOkeW4) << 32) | (Float.floatToRawIntBits(f6rOkeW4) & 4294967295L)));
    }

    public final int hashCode() {
        return this.ul9uLJUM.hashCode() + ((this.ezDzCv6.hashCode() + ((this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f6rOkeW + ", topEnd = " + this.whjgU + ", bottomEnd = " + this.ezDzCv6 + ", bottomStart = " + this.ul9uLJUM + ')';
    }
}
