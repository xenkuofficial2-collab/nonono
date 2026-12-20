package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class U1246QOy6 {
    public final Set AAWjF6fH;
    public final long ADIKda;
    public final boolean ETXmI;
    public final long HFMOOd6dn;
    public final List QVd7WzeM;
    public final boolean UgSSdblux;
    public final List ezDzCv6;
    public final String f6rOkeW;
    public final float l844Z;
    public final long pCMOplmOO;
    public final float ul9uLJUM;
    public final String whjgU;
    public final B8naNB yzolvGg;

    public U1246QOy6(String str, String str2, List list, float f, float f2, boolean Ads_z, long j, long j2, long j3, Set set, List list2, boolean z2, B8naNB b8naNB) {
        str.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = list;
        this.ul9uLJUM = f;
        this.l844Z = f2;
        this.UgSSdblux = Ads_z;
        this.HFMOOd6dn = j;
        this.pCMOplmOO = j2;
        this.ADIKda = j3;
        this.AAWjF6fH = set;
        this.QVd7WzeM = list2;
        this.ETXmI = z2;
        this.yzolvGg = b8naNB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    public static U1246QOy6 f6rOkeW(U1246QOy6 u1246QOy6, String str, ArrayList arrayList, ArrayList arrayList2, B8naNB b8naNB, int i) {
        String str2 = (i & 1) != 0 ? u1246QOy6.f6rOkeW : str;
        String str3 = u1246QOy6.whjgU;
        ArrayList arrayList3 = (i & 4) != 0 ? u1246QOy6.ezDzCv6 : arrayList;
        float f = u1246QOy6.ul9uLJUM;
        float f2 = u1246QOy6.l844Z;
        boolean Ads_z = u1246QOy6.UgSSdblux;
        long j = u1246QOy6.HFMOOd6dn;
        long j2 = u1246QOy6.pCMOplmOO;
        long j3 = u1246QOy6.ADIKda;
        Set set = u1246QOy6.AAWjF6fH;
        ArrayList arrayList4 = (i & 1024) != 0 ? u1246QOy6.QVd7WzeM : arrayList2;
        boolean z2 = (i & 2048) != 0 ? u1246QOy6.ETXmI : true;
        B8naNB b8naNB2 = (i & 4096) != 0 ? u1246QOy6.yzolvGg : b8naNB;
        str2.getClass();
        return new U1246QOy6(str2, str3, arrayList3, f, f2, Ads_z, j, j2, j3, set, arrayList4, z2, b8naNB2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U1246QOy6)) {
            return false;
        }
        U1246QOy6 u1246QOy6 = (U1246QOy6) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, u1246QOy6.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, u1246QOy6.whjgU) && this.ezDzCv6.equals(u1246QOy6.ezDzCv6) && Float.compare(this.ul9uLJUM, u1246QOy6.ul9uLJUM) == 0 && Float.compare(this.l844Z, u1246QOy6.l844Z) == 0 && this.UgSSdblux == u1246QOy6.UgSSdblux && this.HFMOOd6dn == u1246QOy6.HFMOOd6dn && this.pCMOplmOO == u1246QOy6.pCMOplmOO && this.ADIKda == u1246QOy6.ADIKda && this.AAWjF6fH.equals(u1246QOy6.AAWjF6fH) && this.QVd7WzeM.equals(u1246QOy6.QVd7WzeM) && this.ETXmI == u1246QOy6.ETXmI && EffectDef_kpF3wsvz.efpUr(this.yzolvGg, u1246QOy6.yzolvGg);
    }

    public final int hashCode() {
        int hashCode = this.f6rOkeW.hashCode() * 31;
        String str = this.whjgU;
        int yzolvGg = cJndfciT.yzolvGg(x81uH1X.l844Z((this.AAWjF6fH.hashCode() + x81uH1X.UgSSdblux(this.ADIKda, x81uH1X.UgSSdblux(this.pCMOplmOO, x81uH1X.UgSSdblux(this.HFMOOd6dn, cJndfciT.yzolvGg(lwH0w.whjgU(this.l844Z, lwH0w.whjgU(this.ul9uLJUM, x81uH1X.l844Z((hashCode + (str == null ? 0 : str.hashCode())) * 31, this.ezDzCv6, 31), 31), 31), 31, this.UgSSdblux), 31), 31), 31)) * 31, this.QVd7WzeM, 31), 31, this.ETXmI);
        B8naNB b8naNB = this.yzolvGg;
        return yzolvGg + (b8naNB != null ? b8naNB.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("CameraTrack(videoLayerId=", this.f6rOkeW, ", cameraLayerId=", this.whjgU, ", points=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", solveErrorPx=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", fovYDeg=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(", tripod=");
        kYyJL6z.append(this.UgSSdblux);
        kYyJL6z.append(", referenceSourceMs=");
        kYyJL6z.append(this.HFMOOd6dn);
        x81uH1X.rGxYDgGQl(kYyJL6z, ", solvedFromMs=", this.pCMOplmOO, ", solvedToMs=");
        kYyJL6z.append(this.ADIKda);
        kYyJL6z.append(", excludedTrackIds=");
        kYyJL6z.append(this.AAWjF6fH);
        kYyJL6z.append(", createdLayerIds=");
        kYyJL6z.append(this.QVd7WzeM);
        kYyJL6z.append(", groundSet=");
        kYyJL6z.append(this.ETXmI);
        kYyJL6z.append(", bakedTiming=");
        kYyJL6z.append(this.yzolvGg);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }

    public final String whjgU() {
        return this.whjgU;
    }
}
