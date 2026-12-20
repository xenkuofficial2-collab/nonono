package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final /* synthetic */ class u4a1Hk implements ulDjjgX9, JMynTU3J {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ u4a1Hk(int i, long j, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
        this.AAWjF6fH = j;
    }

    @Override // defpackage.ulDjjgX9
    public ScheduledFuture f6rOkeW(UI_UCRH6ME ucrh6me) {
        int i = this.ADIKda;
        Object obj = this.yzolvGg;
        long j = this.AAWjF6fH;
        Object obj2 = this.ETXmI;
        v0ZRpWkf6 v0zrpwkf6 = (v0ZRpWkf6) this.QVd7WzeM;
        switch (i) {
            case 1:
                return v0zrpwkf6.AAWjF6fH.schedule(new Uhk8jPoc(v0zrpwkf6, (Runnable) obj2, ucrh6me, 2), j, (TimeUnit) obj);
            default:
                return v0zrpwkf6.AAWjF6fH.schedule(new WorkMgr_SNmoTzLe(0, v0zrpwkf6, (Callable) obj2, ucrh6me), j, (TimeUnit) obj);
        }
    }

    @Override // defpackage.JMynTU3J
    public Object l844Z() {
        MLInfer_uJAF4F ujaf4f = (MLInfer_uJAF4F) this.QVd7WzeM;
        Iterable iterable = (Iterable) this.ETXmI;
        nq7dCf nq7dcf = (nq7dCf) this.yzolvGg;
        pcD6QGD1 pcd6qgd1 = (pcD6QGD1) ujaf4f.ETXmI;
        pcd6qgd1.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(pcD6QGD1.ADIKda(iterable));
            SQLiteDatabase f6rOkeW = pcd6qgd1.f6rOkeW();
            f6rOkeW.beginTransaction();
            try {
                f6rOkeW.compileStatement(concat).execute();
                Cursor rawQuery = f6rOkeW.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    try {
                        pcd6qgd1.UgSSdblux(rawQuery.getInt(0), b2CIRsOe.MAX_RETRIES_REACHED, rawQuery.getString(1));
                    } catch (Throwable th) {
                        rawQuery.close();
                        throw th;
                    }
                }
                rawQuery.close();
                f6rOkeW.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                f6rOkeW.setTransactionSuccessful();
            } finally {
                f6rOkeW.endTransaction();
            }
        }
        pcd6qgd1.ezDzCv6(new JGhGCjpj(((Lavgh) ujaf4f.K9OlLG).QVd7WzeM() + this.AAWjF6fH, nq7dcf));
        return null;
    }

    public /* synthetic */ u4a1Hk(v0ZRpWkf6 v0zrpwkf6, Object obj, long j, TimeUnit timeUnit, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = v0zrpwkf6;
        this.ETXmI = obj;
        this.AAWjF6fH = j;
        this.yzolvGg = timeUnit;
    }
}
