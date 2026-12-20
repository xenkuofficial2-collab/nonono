package defpackage;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes.dex */
public final class dNQcGzg implements Comparator {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ dNQcGzg(long j, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = j;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long j;
        int i = this.ADIKda;
        long j2 = this.AAWjF6fH;
        switch (i) {
            case 0:
                float f = ((H2ruV) ((Map.Entry) obj).getValue()).f6rOkeW;
                Float valueOf = Float.valueOf(GXIrryl0.UgSSdblux(GXIrryl0.HFMOOd6dn((Float.floatToRawIntBits(r7.whjgU) & 4294967295L) | (Float.floatToRawIntBits(f) << 32), j2)));
                float f2 = ((H2ruV) ((Map.Entry) obj2).getValue()).f6rOkeW;
                return Timeline_vOY1MgJ.yzolvGg(valueOf, Float.valueOf(GXIrryl0.UgSSdblux(GXIrryl0.HFMOOd6dn((Float.floatToRawIntBits(r8.whjgU) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), j2))));
            default:
                J86R1 j86r1 = (J86R1) obj;
                j86r1.getClass();
                long j3 = j86r1.ezDzCv6;
                long j4 = 0;
                if (j2 < j3) {
                    j = j3 - j2;
                } else {
                    long j5 = j86r1.ul9uLJUM;
                    j = j2 >= j5 ? j2 - j5 : 0L;
                }
                Long valueOf2 = Long.valueOf(j);
                J86R1 j86r12 = (J86R1) obj2;
                j86r12.getClass();
                long j6 = j86r12.ezDzCv6;
                if (j2 < j6) {
                    j4 = j6 - j2;
                } else {
                    long j7 = j86r12.ul9uLJUM;
                    if (j2 >= j7) {
                        j4 = j2 - j7;
                    }
                }
                return Timeline_vOY1MgJ.yzolvGg(valueOf2, Long.valueOf(j4));
        }
    }
}
