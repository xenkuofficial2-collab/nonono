package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes2.dex */
public final class jl extends DRR6J {
    public final String AAWjF6fH;
    public final String ADIKda;
    public final long HFMOOd6dn;
    public final String UgSSdblux;
    public final Activity l844Z;
    public final long pCMOplmOO;
    public final Map ul9uLJUM;

    /* JADX WARN: Removed duplicated region for block: B:9:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jl(UI_zs zsVar, Map map) {
        super(zsVar, 4, "createCalendarEvent");
        long parseLong;
        String str;
        this.ul9uLJUM = map;
        this.l844Z = zsVar.pCMOplmOO();
        this.UgSSdblux = VqSO4Lt("description");
        this.ADIKda = VqSO4Lt("summary");
        String str2 = (String) map.get("start_ticks");
        long j = -1;
        if (str2 != null) {
            try {
                parseLong = Long.parseLong(str2);
            } catch (NumberFormatException unused) {
            }
            this.HFMOOd6dn = parseLong;
            str = (String) this.ul9uLJUM.get("end_ticks");
            if (str != null) {
                try {
                    j = Long.parseLong(str);
                } catch (NumberFormatException unused2) {
                }
            }
            this.pCMOplmOO = j;
            this.AAWjF6fH = VqSO4Lt("location");
        }
        parseLong = -1;
        this.HFMOOd6dn = parseLong;
        str = (String) this.ul9uLJUM.get("end_ticks");
        if (str != null) {
        }
        this.pCMOplmOO = j;
        this.AAWjF6fH = VqSO4Lt("location");
    }

    public final String VqSO4Lt(String str) {
        Map map = this.ul9uLJUM;
        return TextUtils.isEmpty((CharSequence) map.get(str)) ? "" : (String) map.get(str);
    }
}
