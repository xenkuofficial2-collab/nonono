package defpackage;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class gh implements yJuho {
    public final /* synthetic */ HgJy4y4c ezDzCv6;
    public boolean f6rOkeW;
    public final /* synthetic */ Map l844Z;
    public final /* synthetic */ HashMap ul9uLJUM;
    public final /* synthetic */ boolean whjgU;

    public gh(UI_hh hhVar, boolean Ads_z, HgJy4y4c hgJy4y4c, HashMap hashMap, Map map) {
        this.whjgU = Ads_z;
        this.ezDzCv6 = hgJy4y4c;
        this.ul9uLJUM = hashMap;
        this.l844Z = map;
        Objects.requireNonNull(hhVar);
        this.f6rOkeW = false;
    }

    @Override // defpackage.yJuho
    public final void kYyJL6z(int i) {
    }

    @Override // defpackage.yJuho
    public final void rinpGNjq6(boolean Ads_z) {
        if (this.f6rOkeW) {
            return;
        }
        HgJy4y4c hgJy4y4c = this.ezDzCv6;
        if (Ads_z && this.whjgU) {
            ((c40) hgJy4y4c).jaf6vzc1U();
        }
        this.f6rOkeW = true;
        String str = (String) this.l844Z.get("event_id");
        Boolean valueOf = Boolean.valueOf(Ads_z);
        HashMap hashMap = this.ul9uLJUM;
        hashMap.put(str, valueOf);
        ((ii) hgJy4y4c).ezDzCv6("openIntentAsync", hashMap);
    }
}
