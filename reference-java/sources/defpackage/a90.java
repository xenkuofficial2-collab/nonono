package defpackage;

import java.util.HashMap;

/* loaded from: classes2.dex */
public final class a90 {
    public final HashMap f6rOkeW = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0023 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void f6rOkeW(String str, vn0 vn0Var) {
        on0 on0Var;
        bl nATouEU;
        if (this.f6rOkeW.containsKey(str)) {
            return;
        }
        bl blVar = null;
        if (vn0Var != null) {
            try {
                nATouEU = vn0Var.f6rOkeW.nATouEU();
                if (vn0Var != null) {
                    try {
                        blVar = vn0Var.f6rOkeW.aiTr9M();
                    } finally {
                        try {
                        } catch (on0 unused) {
                        }
                    }
                }
                boolean Ads_z = true;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.p6neFw)).booleanValue()) {
                    if (vn0Var != null) {
                        try {
                            vn0Var.f6rOkeW();
                        } catch (on0 unused2) {
                        }
                    }
                    Ads_z = false;
                }
                this.f6rOkeW.put(str, new z80(str, nATouEU, blVar, Ads_z));
            } finally {
                try {
                } catch (on0 unused3) {
                }
            }
        }
        nATouEU = null;
        if (vn0Var != null) {
        }
        boolean z2 = true;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.p6neFw)).booleanValue()) {
        }
        this.f6rOkeW.put(str, new z80(str, nATouEU, blVar, z2));
    }

    public final synchronized z80 whjgU(String str) {
        return (z80) this.f6rOkeW.get(str);
    }
}
