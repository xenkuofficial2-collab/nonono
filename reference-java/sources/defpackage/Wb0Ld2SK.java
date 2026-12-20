package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class Wb0Ld2SK {
    public final ArrayList ezDzCv6;
    public final WorkMgr_w6epFAJOX f6rOkeW;
    public boolean l844Z;
    public final ArrayList ul9uLJUM = new ArrayList();
    public final List whjgU;

    static {
        DepthMeshTextureRenderer.A05T2PMh("WorkContinuationImpl");
    }

    public Wb0Ld2SK(WorkMgr_w6epFAJOX w6epfajox, List list) {
        this.f6rOkeW = w6epfajox;
        this.whjgU = list;
        this.ezDzCv6 = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            String uuid = ((RHzaV3u) list.get(i)).f6rOkeW.toString();
            uuid.getClass();
            this.ezDzCv6.add(uuid);
            this.ul9uLJUM.add(uuid);
        }
    }

    public static HashSet f6rOkeW(Wb0Ld2SK wb0Ld2SK) {
        HashSet hashSet = new HashSet();
        wb0Ld2SK.getClass();
        return hashSet;
    }
}
