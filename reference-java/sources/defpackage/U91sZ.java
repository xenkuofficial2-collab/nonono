package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class U91sZ {
    public static final QU1NFV ezDzCv6;
    public static final Set f6rOkeW;
    public static final PoseTrack_BwRocq whjgU;

    static {
        Set<N1Z5V> singleton = Collections.singleton(lRAn8.f6rOkeW);
        f6rOkeW = singleton;
        UI_ktUO5n5xH ktuo5n5xh = new UI_ktUO5n5xH(1);
        ktuo5n5xh.yzolvGg = EffectDef_P7QN3tBz.QVd7WzeM;
        for (N1Z5V n1z5v : singleton) {
            HashMap hashMap = (HashMap) ktuo5n5xh.QVd7WzeM;
            HashMap hashMap2 = (HashMap) ktuo5n5xh.AAWjF6fH;
            EffectDef_merbN6e.O6GpiiET(n1z5v, "key");
            boolean Ads_z = n1z5v.ezDzCv6;
            if (!Ads_z) {
                hashMap.remove(n1z5v);
                hashMap2.put(n1z5v, UI_ktUO5n5xH.LyrUgTu);
            } else if (!Ads_z) {
                Analytics_hLre3N.wZgCypW("key must be repeating");
                return;
            } else {
                hashMap2.remove(n1z5v);
                hashMap.put(n1z5v, UI_ktUO5n5xH.wZgCypW);
            }
        }
        PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq();
        HashMap hashMap3 = new HashMap();
        bwRocq.ADIKda = hashMap3;
        HashMap hashMap4 = new HashMap();
        bwRocq.AAWjF6fH = hashMap4;
        hashMap3.putAll((HashMap) ktuo5n5xh.AAWjF6fH);
        hashMap4.putAll((HashMap) ktuo5n5xh.QVd7WzeM);
        bwRocq.QVd7WzeM = (fwbU16SnD) ktuo5n5xh.ETXmI;
        bwRocq.ETXmI = (BiPF2Kn) ktuo5n5xh.yzolvGg;
        whjgU = bwRocq;
        ezDzCv6 = new QU1NFV(9);
    }
}
