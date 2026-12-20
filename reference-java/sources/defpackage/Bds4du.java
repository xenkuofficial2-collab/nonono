package defpackage;

import android.os.Handler;
import java.Ads_io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class Bds4du implements ga0 {
    public long ADIKda;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [hr1] */
    /* JADX WARN: Type inference failed for: r4v7, types: [hr1] */
    public long f6rOkeW(ByteBuffer byteBuffer) {
        i1 i1Var;
        h1 h1Var;
        long j = this.ADIKda;
        if (j > 0) {
            return j;
        }
        try {
            ByteBuffer duplicate = byteBuffer.duplicate();
            duplicate.flip();
            f1 f1Var = new f1(new rr(duplicate), sr.ezDzCv6);
            ArrayList arrayList = f1Var.LyrUgTu;
            if (f1Var.AAWjF6fH != null && f1Var.QVd7WzeM != er1.wZgCypW) {
                arrayList = new hr1(arrayList, f1Var);
            }
            Iterator it = arrayList.iterator();
            while (true) {
                i1Var = null;
                if (!it.hasNext()) {
                    h1Var = null;
                    break;
                }
                g1 g1Var = (g1) it.next();
                if (g1Var instanceof h1) {
                    h1Var = (h1) g1Var;
                    break;
                }
            }
            ArrayList arrayList2 = h1Var.LyrUgTu;
            if (h1Var.AAWjF6fH != null && h1Var.QVd7WzeM != er1.wZgCypW) {
                arrayList2 = new hr1(arrayList2, h1Var);
            }
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                g1 g1Var2 = (g1) it2.next();
                if (g1Var2 instanceof i1) {
                    i1Var = (i1) g1Var2;
                    break;
                }
            }
            long j2 = (i1Var.O6GpiiET * 1000) / i1Var.rGxYDgGQl;
            this.ADIKda = j2;
            return j2;
        } catch (IOException | RuntimeException unused) {
            return 0L;
        }
    }

    @Override // defpackage.ga0
    /* renamed from: wZgCypW */
    public void mo305wZgCypW(Object obj) {
        l10 l10Var;
        s32 s32Var = (s32) obj;
        long j = this.ADIKda;
        x32 x32Var = s32Var.whjgU;
        if (s32Var == x32Var.pCMOplmOO && (l10Var = x32Var.ETXmI) != null) {
            MediaCodec_z32 z32Var = (MediaCodec_z32) l10Var.AAWjF6fH;
            z32Var.pKfbhz1 = true;
            c62 c62Var = z32Var.Wfzx5PyIL;
            Handler handler = (Handler) c62Var.f6rOkeW;
            if (handler != null) {
                handler.post(new t12(c62Var, j));
            }
        }
    }
}
