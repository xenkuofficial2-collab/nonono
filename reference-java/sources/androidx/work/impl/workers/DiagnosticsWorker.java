package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import defpackage.BfODZc;
import defpackage.Eq0h9UWZu;
import defpackage.GvDwFeCSK;
import defpackage.JfxwV;
import defpackage.MxOrvpb7;
import defpackage.ODfsaj;
import defpackage.Vrbos;
import defpackage.ef6Xt5S3;
import defpackage.gFtJR2g0;
import defpackage.ktUO5n5xH;
import defpackage.qY5ToOl;
import defpackage.rZXh6A5;
import defpackage.w6epFAJOX;
import defpackage.xPpWBp;
import defpackage.z3SpmYI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    public final Vrbos doWork() {
        ef6Xt5S3 ef6xt5s3;
        ktUO5n5xH ktuo5n5xh;
        ODfsaj oDfsaj;
        rZXh6A5 rzxh6a5;
        w6epFAJOX whjgU = w6epFAJOX.whjgU(getApplicationContext());
        WorkDatabase workDatabase = whjgU.ezDzCv6;
        workDatabase.getClass();
        xPpWBp rGxYDgGQl = workDatabase.rGxYDgGQl();
        ODfsaj qLct9R1Ik = workDatabase.qLct9R1Ik();
        rZXh6A5 O6GpiiET = workDatabase.O6GpiiET();
        ktUO5n5xH K9OlLG = workDatabase.K9OlLG();
        whjgU.whjgU.ezDzCv6.getClass();
        long currentTimeMillis = System.currentTimeMillis() - 86400000;
        rGxYDgGQl.getClass();
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        ezDzCv6.pCMOplmOO(1, currentTimeMillis);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) rGxYDgGQl.f6rOkeW;
        workDatabase_Impl.whjgU();
        Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
        try {
            int EdgpIq = gFtJR2g0.EdgpIq(yzolvGg, "id");
            int EdgpIq2 = gFtJR2g0.EdgpIq(yzolvGg, "state");
            int EdgpIq3 = gFtJR2g0.EdgpIq(yzolvGg, "worker_class_name");
            int EdgpIq4 = gFtJR2g0.EdgpIq(yzolvGg, "input_merger_class_name");
            int EdgpIq5 = gFtJR2g0.EdgpIq(yzolvGg, "input");
            int EdgpIq6 = gFtJR2g0.EdgpIq(yzolvGg, "output");
            int EdgpIq7 = gFtJR2g0.EdgpIq(yzolvGg, "initial_delay");
            int EdgpIq8 = gFtJR2g0.EdgpIq(yzolvGg, "interval_duration");
            int EdgpIq9 = gFtJR2g0.EdgpIq(yzolvGg, "flex_duration");
            int EdgpIq10 = gFtJR2g0.EdgpIq(yzolvGg, "run_attempt_count");
            int EdgpIq11 = gFtJR2g0.EdgpIq(yzolvGg, "backoff_policy");
            ef6xt5s3 = ezDzCv6;
            try {
                int EdgpIq12 = gFtJR2g0.EdgpIq(yzolvGg, "backoff_delay_duration");
                int EdgpIq13 = gFtJR2g0.EdgpIq(yzolvGg, "last_enqueue_time");
                int EdgpIq14 = gFtJR2g0.EdgpIq(yzolvGg, "minimum_retention_duration");
                int EdgpIq15 = gFtJR2g0.EdgpIq(yzolvGg, "schedule_requested_at");
                int EdgpIq16 = gFtJR2g0.EdgpIq(yzolvGg, "run_in_foreground");
                int EdgpIq17 = gFtJR2g0.EdgpIq(yzolvGg, "out_of_quota_policy");
                int EdgpIq18 = gFtJR2g0.EdgpIq(yzolvGg, "period_count");
                int EdgpIq19 = gFtJR2g0.EdgpIq(yzolvGg, "generation");
                int EdgpIq20 = gFtJR2g0.EdgpIq(yzolvGg, "next_schedule_time_override");
                int EdgpIq21 = gFtJR2g0.EdgpIq(yzolvGg, "next_schedule_time_override_generation");
                int EdgpIq22 = gFtJR2g0.EdgpIq(yzolvGg, "stop_reason");
                int EdgpIq23 = gFtJR2g0.EdgpIq(yzolvGg, "required_network_type");
                int EdgpIq24 = gFtJR2g0.EdgpIq(yzolvGg, "requires_charging");
                int EdgpIq25 = gFtJR2g0.EdgpIq(yzolvGg, "requires_device_idle");
                int EdgpIq26 = gFtJR2g0.EdgpIq(yzolvGg, "requires_battery_not_low");
                int EdgpIq27 = gFtJR2g0.EdgpIq(yzolvGg, "requires_storage_not_low");
                int EdgpIq28 = gFtJR2g0.EdgpIq(yzolvGg, "trigger_content_update_delay");
                int EdgpIq29 = gFtJR2g0.EdgpIq(yzolvGg, "trigger_max_content_delay");
                int EdgpIq30 = gFtJR2g0.EdgpIq(yzolvGg, "content_uri_triggers");
                int i = EdgpIq14;
                ArrayList arrayList = new ArrayList(yzolvGg.getCount());
                while (yzolvGg.moveToNext()) {
                    byte[] bArr = null;
                    String string = yzolvGg.isNull(EdgpIq) ? null : yzolvGg.getString(EdgpIq);
                    int j8bBm6Bc = BfODZc.j8bBm6Bc(yzolvGg.getInt(EdgpIq2));
                    String string2 = yzolvGg.isNull(EdgpIq3) ? null : yzolvGg.getString(EdgpIq3);
                    String string3 = yzolvGg.isNull(EdgpIq4) ? null : yzolvGg.getString(EdgpIq4);
                    z3SpmYI f6rOkeW = z3SpmYI.f6rOkeW(yzolvGg.isNull(EdgpIq5) ? null : yzolvGg.getBlob(EdgpIq5));
                    z3SpmYI f6rOkeW2 = z3SpmYI.f6rOkeW(yzolvGg.isNull(EdgpIq6) ? null : yzolvGg.getBlob(EdgpIq6));
                    long j = yzolvGg.getLong(EdgpIq7);
                    long j2 = yzolvGg.getLong(EdgpIq8);
                    long j3 = yzolvGg.getLong(EdgpIq9);
                    int i2 = yzolvGg.getInt(EdgpIq10);
                    int JDp16 = BfODZc.JDp16(yzolvGg.getInt(EdgpIq11));
                    long j4 = yzolvGg.getLong(EdgpIq12);
                    long j5 = yzolvGg.getLong(EdgpIq13);
                    int i3 = i;
                    long j6 = yzolvGg.getLong(i3);
                    int i4 = EdgpIq10;
                    int i5 = EdgpIq15;
                    long j7 = yzolvGg.getLong(i5);
                    EdgpIq15 = i5;
                    int i6 = EdgpIq16;
                    boolean z = yzolvGg.getInt(i6) != 0;
                    EdgpIq16 = i6;
                    int i7 = EdgpIq17;
                    int lfEweIeJ = BfODZc.lfEweIeJ(yzolvGg.getInt(i7));
                    EdgpIq17 = i7;
                    int i8 = EdgpIq18;
                    int i9 = yzolvGg.getInt(i8);
                    EdgpIq18 = i8;
                    int i10 = EdgpIq19;
                    int i11 = yzolvGg.getInt(i10);
                    EdgpIq19 = i10;
                    int i12 = EdgpIq20;
                    long j8 = yzolvGg.getLong(i12);
                    EdgpIq20 = i12;
                    int i13 = EdgpIq21;
                    int i14 = yzolvGg.getInt(i13);
                    EdgpIq21 = i13;
                    int i15 = EdgpIq22;
                    int i16 = yzolvGg.getInt(i15);
                    EdgpIq22 = i15;
                    int i17 = EdgpIq23;
                    int rDKpR1 = BfODZc.rDKpR1(yzolvGg.getInt(i17));
                    EdgpIq23 = i17;
                    int i18 = EdgpIq24;
                    boolean z2 = yzolvGg.getInt(i18) != 0;
                    EdgpIq24 = i18;
                    int i19 = EdgpIq25;
                    boolean z3 = yzolvGg.getInt(i19) != 0;
                    EdgpIq25 = i19;
                    int i20 = EdgpIq26;
                    boolean z4 = yzolvGg.getInt(i20) != 0;
                    EdgpIq26 = i20;
                    int i21 = EdgpIq27;
                    boolean z5 = yzolvGg.getInt(i21) != 0;
                    EdgpIq27 = i21;
                    int i22 = EdgpIq28;
                    long j9 = yzolvGg.getLong(i22);
                    EdgpIq28 = i22;
                    int i23 = EdgpIq29;
                    long j10 = yzolvGg.getLong(i23);
                    EdgpIq29 = i23;
                    int i24 = EdgpIq30;
                    if (!yzolvGg.isNull(i24)) {
                        bArr = yzolvGg.getBlob(i24);
                    }
                    EdgpIq30 = i24;
                    arrayList.add(new JfxwV(string, j8bBm6Bc, string2, string3, f6rOkeW, f6rOkeW2, j, j2, j3, new Eq0h9UWZu(rDKpR1, z2, z3, z4, z5, j9, j10, BfODZc.AAWjF6fH(bArr)), i2, JDp16, j4, j5, j6, j7, z, lfEweIeJ, i9, i11, j8, i14, i16));
                    EdgpIq10 = i4;
                    i = i3;
                }
                yzolvGg.close();
                ef6xt5s3.ul9uLJUM();
                ArrayList ADIKda = rGxYDgGQl.ADIKda();
                ArrayList l844Z = rGxYDgGQl.l844Z();
                if (arrayList.isEmpty()) {
                    ktuo5n5xh = K9OlLG;
                    oDfsaj = qLct9R1Ik;
                    rzxh6a5 = O6GpiiET;
                } else {
                    MxOrvpb7 wDcZsq = MxOrvpb7.wDcZsq();
                    int i25 = GvDwFeCSK.f6rOkeW;
                    wDcZsq.getClass();
                    MxOrvpb7 wDcZsq2 = MxOrvpb7.wDcZsq();
                    ktuo5n5xh = K9OlLG;
                    oDfsaj = qLct9R1Ik;
                    rzxh6a5 = O6GpiiET;
                    GvDwFeCSK.f6rOkeW(oDfsaj, rzxh6a5, ktuo5n5xh, arrayList);
                    wDcZsq2.getClass();
                }
                if (!ADIKda.isEmpty()) {
                    MxOrvpb7 wDcZsq3 = MxOrvpb7.wDcZsq();
                    int i26 = GvDwFeCSK.f6rOkeW;
                    wDcZsq3.getClass();
                    MxOrvpb7 wDcZsq4 = MxOrvpb7.wDcZsq();
                    GvDwFeCSK.f6rOkeW(oDfsaj, rzxh6a5, ktuo5n5xh, ADIKda);
                    wDcZsq4.getClass();
                }
                if (!l844Z.isEmpty()) {
                    MxOrvpb7 wDcZsq5 = MxOrvpb7.wDcZsq();
                    int i27 = GvDwFeCSK.f6rOkeW;
                    wDcZsq5.getClass();
                    MxOrvpb7 wDcZsq6 = MxOrvpb7.wDcZsq();
                    GvDwFeCSK.f6rOkeW(oDfsaj, rzxh6a5, ktuo5n5xh, l844Z);
                    wDcZsq6.getClass();
                }
                return new qY5ToOl(z3SpmYI.whjgU);
            } catch (Throwable th) {
                th = th;
                yzolvGg.close();
                ef6xt5s3.ul9uLJUM();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            ef6xt5s3 = ezDzCv6;
        }
    }
}
