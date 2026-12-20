package defpackage;

import java.Ads_io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

/* loaded from: classes2.dex */
public final class DataModel_i51 extends m31 implements Serializable {
    public final transient Map ETXmI;
    public final transient DataModel_DbhuhH LyrUgTu;
    public transient int yzolvGg;

    public DataModel_i51(Map map, DataModel_DbhuhH dbhuhH) {
        PoseTrack_ATPsxy9L.IexGxNR(map.isEmpty());
        this.ETXmI = map;
        this.LyrUgTu = dbhuhH;
    }

    @Override // defpackage.m31
    public final Collection f6rOkeW() {
        return new l31(0, this);
    }

    public final void l844Z() {
        Map map = this.ETXmI;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.yzolvGg = 0;
    }

    @Override // defpackage.m31
    public final Map whjgU() {
        Map map = this.ETXmI;
        return map instanceof NavigableMap ? new e31(this, (NavigableMap) map) : map instanceof SortedMap ? new h31(this, (SortedMap) map) : new c31(this, map);
    }
}
