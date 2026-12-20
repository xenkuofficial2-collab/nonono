package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final /* synthetic */ class cLD1B implements JMynTU3J {
    public final /* synthetic */ pcD6QGD1 AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ cLD1B(pcD6QGD1 pcd6qgd1, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = pcd6qgd1;
    }

    @Override // defpackage.JMynTU3J
    public final Object l844Z() {
        SQLiteDatabase f6rOkeW;
        int i = this.ADIKda;
        pcD6QGD1 pcd6qgd1 = this.AAWjF6fH;
        switch (i) {
            case 0:
                long QVd7WzeM = pcd6qgd1.AAWjF6fH.QVd7WzeM() - pcd6qgd1.ETXmI.ul9uLJUM;
                f6rOkeW = pcd6qgd1.f6rOkeW();
                f6rOkeW.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(QVd7WzeM)};
                    Cursor rawQuery = f6rOkeW.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            pcd6qgd1.UgSSdblux(rawQuery.getInt(0), b2CIRsOe.MESSAGE_TOO_OLD, rawQuery.getString(1));
                        } catch (Throwable th) {
                            rawQuery.close();
                            throw th;
                        }
                    }
                    rawQuery.close();
                    int delete = f6rOkeW.delete("events", "timestamp_ms < ?", strArr);
                    f6rOkeW.setTransactionSuccessful();
                    f6rOkeW.endTransaction();
                    return Integer.valueOf(delete);
                } finally {
                }
            default:
                pcd6qgd1.getClass();
                int i2 = TinHsmT.l844Z;
                UI_ktUO5n5xH ktuo5n5xh = new UI_ktUO5n5xH(2, false);
                ktuo5n5xh.AAWjF6fH = null;
                ktuo5n5xh.QVd7WzeM = new ArrayList();
                ktuo5n5xh.ETXmI = null;
                ktuo5n5xh.yzolvGg = "";
                HashMap hashMap = new HashMap();
                f6rOkeW = pcd6qgd1.f6rOkeW();
                f6rOkeW.beginTransaction();
                try {
                    TinHsmT tinHsmT = (TinHsmT) pcD6QGD1.AAWjF6fH(f6rOkeW.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new Net_RFYrcIjg(7, pcd6qgd1, hashMap, ktuo5n5xh));
                    f6rOkeW.setTransactionSuccessful();
                    return tinHsmT;
                } finally {
                }
        }
    }
}
