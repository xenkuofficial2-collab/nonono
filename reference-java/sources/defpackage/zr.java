package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class zr {
    public final h41 f6rOkeW;
    public boolean ul9uLJUM;
    public final ArrayList whjgU = new ArrayList();
    public ByteBuffer[] ezDzCv6 = new ByteBuffer[0];

    public zr(h41 h41Var) {
        this.f6rOkeW = h41Var;
        os osVar = os.l844Z;
        this.ul9uLJUM = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zr)) {
            return false;
        }
        h41 h41Var = this.f6rOkeW;
        int size = h41Var.size();
        h41 h41Var2 = ((zr) obj).f6rOkeW;
        if (size != h41Var2.size()) {
            return false;
        }
        for (int i = 0; i < h41Var.size(); i++) {
            if (h41Var.get(i) != h41Var2.get(i)) {
                return false;
            }
        }
        return true;
    }

    public final boolean ezDzCv6() {
        return this.ul9uLJUM && ((qu) this.whjgU.get(l844Z())).l844Z() && !this.ezDzCv6[l844Z()].hasRemaining();
    }

    public final os f6rOkeW(os osVar) {
        if (osVar.equals(os.l844Z)) {
            throw new du("Unhandled input format:", osVar);
        }
        int i = 0;
        while (true) {
            h41 h41Var = this.f6rOkeW;
            if (i >= h41Var.size()) {
                return osVar;
            }
            qu quVar = (qu) h41Var.get(i);
            os ul9uLJUM = quVar.ul9uLJUM(osVar);
            if (quVar.UgSSdblux()) {
                PoseTrack_ATPsxy9L.QsFrG(!ul9uLJUM.equals(r0));
                osVar = ul9uLJUM;
            }
            i++;
        }
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    public final int l844Z() {
        return this.ezDzCv6.length - 1;
    }

    public final void ul9uLJUM(ByteBuffer byteBuffer) {
        boolean Ads_z;
        do {
            int i = 0;
            Ads_z = false;
            while (i <= l844Z()) {
                if (!this.ezDzCv6[i].hasRemaining()) {
                    ArrayList arrayList = this.whjgU;
                    qu quVar = (qu) arrayList.get(i);
                    if (!quVar.l844Z()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.ezDzCv6[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : qu.f6rOkeW;
                        long remaining = byteBuffer2.remaining();
                        quVar.ADIKda(byteBuffer2);
                        this.ezDzCv6[i] = quVar.ezDzCv6();
                        boolean z2 = true;
                        if (remaining - byteBuffer2.remaining() <= 0 && !this.ezDzCv6[i].hasRemaining()) {
                            z2 = false;
                        }
                        Ads_z |= z2;
                    } else if (!this.ezDzCv6[i].hasRemaining() && i < l844Z()) {
                        ((qu) arrayList.get(i + 1)).whjgU();
                    }
                }
                i++;
            }
        } while (Ads_z);
    }

    public final boolean whjgU() {
        return !this.whjgU.isEmpty();
    }
}
