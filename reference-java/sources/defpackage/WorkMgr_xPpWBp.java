package defpackage;

import android.database.Cursor;
import android.util.Log;
import androidx.work.impl.WorkDatabase_Impl;
import java.Ads_io.File;
import java.Ads_io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class WorkMgr_xPpWBp {
    public final Object AAWjF6fH;
    public final Object ADIKda;
    public final Object ETXmI;
    public final Object HFMOOd6dn;
    public final Object LyrUgTu;
    public final Object QVd7WzeM;
    public Object UgSSdblux;
    public final Object ezDzCv6;
    public final Object f6rOkeW;
    public Object l844Z;
    public final Object pCMOplmOO;
    public Object ul9uLJUM;
    public final Object whjgU;
    public final Object yzolvGg;

    public WorkMgr_xPpWBp(WorkDatabase_Impl workDatabase_Impl) {
        this.f6rOkeW = workDatabase_Impl;
        int i = 5;
        this.whjgU = new WorkMgr_SxV8nZO(workDatabase_Impl, i);
        new WorkMgr_yEzJerM(workDatabase_Impl, 12);
        this.ezDzCv6 = new WorkMgr_yEzJerM(workDatabase_Impl, 13);
        this.ul9uLJUM = new WorkMgr_yEzJerM(workDatabase_Impl, 14);
        this.l844Z = new WorkMgr_yEzJerM(workDatabase_Impl, 15);
        this.UgSSdblux = new WorkMgr_yEzJerM(workDatabase_Impl, 16);
        this.HFMOOd6dn = new WorkMgr_yEzJerM(workDatabase_Impl, 17);
        this.pCMOplmOO = new WorkMgr_yEzJerM(workDatabase_Impl, 18);
        this.ADIKda = new WorkMgr_yEzJerM(workDatabase_Impl, 19);
        this.AAWjF6fH = new WorkMgr_yEzJerM(workDatabase_Impl, 4);
        new WorkMgr_yEzJerM(workDatabase_Impl, i);
        this.QVd7WzeM = new WorkMgr_yEzJerM(workDatabase_Impl, 6);
        this.ETXmI = new WorkMgr_yEzJerM(workDatabase_Impl, 7);
        this.yzolvGg = new WorkMgr_yEzJerM(workDatabase_Impl, 8);
        new WorkMgr_yEzJerM(workDatabase_Impl, 9);
        new WorkMgr_yEzJerM(workDatabase_Impl, 10);
        this.LyrUgTu = new WorkMgr_yEzJerM(workDatabase_Impl, 11);
    }

    public ArrayList AAWjF6fH() {
        ef6Xt5S3 ef6xt5s3;
        int EdgpIq;
        int EdgpIq2;
        int EdgpIq3;
        int EdgpIq4;
        int EdgpIq5;
        int EdgpIq6;
        int EdgpIq7;
        int EdgpIq8;
        int EdgpIq9;
        int EdgpIq10;
        int EdgpIq11;
        int EdgpIq12;
        int EdgpIq13;
        int EdgpIq14;
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        workDatabase_Impl.whjgU();
        Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
        try {
            EdgpIq = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "id");
            EdgpIq2 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "state");
            EdgpIq3 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "worker_class_name");
            EdgpIq4 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "input_merger_class_name");
            EdgpIq5 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "input");
            EdgpIq6 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "output");
            EdgpIq7 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "initial_delay");
            EdgpIq8 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "interval_duration");
            EdgpIq9 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "flex_duration");
            EdgpIq10 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "run_attempt_count");
            EdgpIq11 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "backoff_policy");
            EdgpIq12 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "backoff_delay_duration");
            EdgpIq13 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "last_enqueue_time");
            EdgpIq14 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "minimum_retention_duration");
            ef6xt5s3 = ezDzCv6;
        } catch (Throwable th) {
            th = th;
            ef6xt5s3 = ezDzCv6;
        }
        try {
            int EdgpIq15 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "schedule_requested_at");
            int EdgpIq16 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "run_in_foreground");
            int EdgpIq17 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "out_of_quota_policy");
            int EdgpIq18 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "period_count");
            int EdgpIq19 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "generation");
            int EdgpIq20 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "next_schedule_time_override");
            int EdgpIq21 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "next_schedule_time_override_generation");
            int EdgpIq22 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "stop_reason");
            int EdgpIq23 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "required_network_type");
            int EdgpIq24 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_charging");
            int EdgpIq25 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_device_idle");
            int EdgpIq26 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_battery_not_low");
            int EdgpIq27 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_storage_not_low");
            int EdgpIq28 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "trigger_content_update_delay");
            int EdgpIq29 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "trigger_max_content_delay");
            int EdgpIq30 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "content_uri_triggers");
            int i = EdgpIq14;
            ArrayList arrayList = new ArrayList(yzolvGg.getCount());
            while (yzolvGg.moveToNext()) {
                byte[] bArr = null;
                String string = yzolvGg.isNull(EdgpIq) ? null : yzolvGg.getString(EdgpIq);
                int j8bBm6Bc = BitmapEffectRenderer_Merged.j8bBm6Bc(yzolvGg.getInt(EdgpIq2));
                String string2 = yzolvGg.isNull(EdgpIq3) ? null : yzolvGg.getString(EdgpIq3);
                String string3 = yzolvGg.isNull(EdgpIq4) ? null : yzolvGg.getString(EdgpIq4);
                z3SpmYI f6rOkeW = z3SpmYI.f6rOkeW(yzolvGg.isNull(EdgpIq5) ? null : yzolvGg.getBlob(EdgpIq5));
                z3SpmYI f6rOkeW2 = z3SpmYI.f6rOkeW(yzolvGg.isNull(EdgpIq6) ? null : yzolvGg.getBlob(EdgpIq6));
                long j = yzolvGg.getLong(EdgpIq7);
                long j2 = yzolvGg.getLong(EdgpIq8);
                long j3 = yzolvGg.getLong(EdgpIq9);
                int i2 = yzolvGg.getInt(EdgpIq10);
                int JDp16 = BitmapEffectRenderer_Merged.JDp16(yzolvGg.getInt(EdgpIq11));
                long j4 = yzolvGg.getLong(EdgpIq12);
                long j5 = yzolvGg.getLong(EdgpIq13);
                int i3 = i;
                long j6 = yzolvGg.getLong(i3);
                i = i3;
                int i4 = EdgpIq15;
                long j7 = yzolvGg.getLong(i4);
                EdgpIq15 = i4;
                int i5 = EdgpIq16;
                boolean Ads_z = yzolvGg.getInt(i5) != 0;
                EdgpIq16 = i5;
                int i6 = EdgpIq17;
                int lfEweIeJ = BitmapEffectRenderer_Merged.lfEweIeJ(yzolvGg.getInt(i6));
                EdgpIq17 = i6;
                int i7 = EdgpIq18;
                int Ads_i8 = yzolvGg.getInt(i7);
                EdgpIq18 = i7;
                int UI_i9 = EdgpIq19;
                int i10 = yzolvGg.getInt(UI_i9);
                EdgpIq19 = UI_i9;
                int i11 = EdgpIq20;
                long j8 = yzolvGg.getLong(i11);
                EdgpIq20 = i11;
                int i12 = EdgpIq21;
                int i13 = yzolvGg.getInt(i12);
                EdgpIq21 = i12;
                int i14 = EdgpIq22;
                int i15 = yzolvGg.getInt(i14);
                EdgpIq22 = i14;
                int i16 = EdgpIq23;
                int rDKpR1 = BitmapEffectRenderer_Merged.rDKpR1(yzolvGg.getInt(i16));
                EdgpIq23 = i16;
                int i17 = EdgpIq24;
                boolean z2 = yzolvGg.getInt(i17) != 0;
                EdgpIq24 = i17;
                int i18 = EdgpIq25;
                boolean z3 = yzolvGg.getInt(i18) != 0;
                EdgpIq25 = i18;
                int i19 = EdgpIq26;
                boolean Ads_z4 = yzolvGg.getInt(i19) != 0;
                EdgpIq26 = i19;
                int i20 = EdgpIq27;
                boolean z5 = yzolvGg.getInt(i20) != 0;
                EdgpIq27 = i20;
                int DataModel_i21 = EdgpIq28;
                long j9 = yzolvGg.getLong(DataModel_i21);
                EdgpIq28 = DataModel_i21;
                int i22 = EdgpIq29;
                long j10 = yzolvGg.getLong(i22);
                EdgpIq29 = i22;
                int i23 = EdgpIq30;
                if (!yzolvGg.isNull(i23)) {
                    bArr = yzolvGg.getBlob(i23);
                }
                EdgpIq30 = i23;
                arrayList.add(new WorkMgr_JfxwV(string, j8bBm6Bc, string2, string3, f6rOkeW, f6rOkeW2, j, j2, j3, new Eq0h9UWZu(rDKpR1, z2, z3, Ads_z4, z5, j9, j10, BitmapEffectRenderer_Merged.AAWjF6fH(bArr)), i2, JDp16, j4, j5, j6, j7, Ads_z, lfEweIeJ, Ads_i8, i10, j8, i13, i15));
            }
            yzolvGg.close();
            ef6xt5s3.ul9uLJUM();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            yzolvGg.close();
            ef6xt5s3.ul9uLJUM();
            throw th;
        }
    }

    public ArrayList ADIKda() {
        ef6Xt5S3 ef6xt5s3;
        int EdgpIq;
        int EdgpIq2;
        int EdgpIq3;
        int EdgpIq4;
        int EdgpIq5;
        int EdgpIq6;
        int EdgpIq7;
        int EdgpIq8;
        int EdgpIq9;
        int EdgpIq10;
        int EdgpIq11;
        int EdgpIq12;
        int EdgpIq13;
        int EdgpIq14;
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        workDatabase_Impl.whjgU();
        Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
        try {
            EdgpIq = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "id");
            EdgpIq2 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "state");
            EdgpIq3 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "worker_class_name");
            EdgpIq4 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "input_merger_class_name");
            EdgpIq5 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "input");
            EdgpIq6 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "output");
            EdgpIq7 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "initial_delay");
            EdgpIq8 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "interval_duration");
            EdgpIq9 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "flex_duration");
            EdgpIq10 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "run_attempt_count");
            EdgpIq11 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "backoff_policy");
            EdgpIq12 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "backoff_delay_duration");
            EdgpIq13 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "last_enqueue_time");
            EdgpIq14 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "minimum_retention_duration");
            ef6xt5s3 = ezDzCv6;
        } catch (Throwable th) {
            th = th;
            ef6xt5s3 = ezDzCv6;
        }
        try {
            int EdgpIq15 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "schedule_requested_at");
            int EdgpIq16 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "run_in_foreground");
            int EdgpIq17 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "out_of_quota_policy");
            int EdgpIq18 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "period_count");
            int EdgpIq19 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "generation");
            int EdgpIq20 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "next_schedule_time_override");
            int EdgpIq21 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "next_schedule_time_override_generation");
            int EdgpIq22 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "stop_reason");
            int EdgpIq23 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "required_network_type");
            int EdgpIq24 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_charging");
            int EdgpIq25 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_device_idle");
            int EdgpIq26 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_battery_not_low");
            int EdgpIq27 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_storage_not_low");
            int EdgpIq28 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "trigger_content_update_delay");
            int EdgpIq29 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "trigger_max_content_delay");
            int EdgpIq30 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "content_uri_triggers");
            int i = EdgpIq14;
            ArrayList arrayList = new ArrayList(yzolvGg.getCount());
            while (yzolvGg.moveToNext()) {
                byte[] bArr = null;
                String string = yzolvGg.isNull(EdgpIq) ? null : yzolvGg.getString(EdgpIq);
                int j8bBm6Bc = BitmapEffectRenderer_Merged.j8bBm6Bc(yzolvGg.getInt(EdgpIq2));
                String string2 = yzolvGg.isNull(EdgpIq3) ? null : yzolvGg.getString(EdgpIq3);
                String string3 = yzolvGg.isNull(EdgpIq4) ? null : yzolvGg.getString(EdgpIq4);
                z3SpmYI f6rOkeW = z3SpmYI.f6rOkeW(yzolvGg.isNull(EdgpIq5) ? null : yzolvGg.getBlob(EdgpIq5));
                z3SpmYI f6rOkeW2 = z3SpmYI.f6rOkeW(yzolvGg.isNull(EdgpIq6) ? null : yzolvGg.getBlob(EdgpIq6));
                long j = yzolvGg.getLong(EdgpIq7);
                long j2 = yzolvGg.getLong(EdgpIq8);
                long j3 = yzolvGg.getLong(EdgpIq9);
                int i2 = yzolvGg.getInt(EdgpIq10);
                int JDp16 = BitmapEffectRenderer_Merged.JDp16(yzolvGg.getInt(EdgpIq11));
                long j4 = yzolvGg.getLong(EdgpIq12);
                long j5 = yzolvGg.getLong(EdgpIq13);
                int i3 = i;
                long j6 = yzolvGg.getLong(i3);
                i = i3;
                int i4 = EdgpIq15;
                long j7 = yzolvGg.getLong(i4);
                EdgpIq15 = i4;
                int i5 = EdgpIq16;
                boolean Ads_z = yzolvGg.getInt(i5) != 0;
                EdgpIq16 = i5;
                int i6 = EdgpIq17;
                int lfEweIeJ = BitmapEffectRenderer_Merged.lfEweIeJ(yzolvGg.getInt(i6));
                EdgpIq17 = i6;
                int i7 = EdgpIq18;
                int Ads_i8 = yzolvGg.getInt(i7);
                EdgpIq18 = i7;
                int UI_i9 = EdgpIq19;
                int i10 = yzolvGg.getInt(UI_i9);
                EdgpIq19 = UI_i9;
                int i11 = EdgpIq20;
                long j8 = yzolvGg.getLong(i11);
                EdgpIq20 = i11;
                int i12 = EdgpIq21;
                int i13 = yzolvGg.getInt(i12);
                EdgpIq21 = i12;
                int i14 = EdgpIq22;
                int i15 = yzolvGg.getInt(i14);
                EdgpIq22 = i14;
                int i16 = EdgpIq23;
                int rDKpR1 = BitmapEffectRenderer_Merged.rDKpR1(yzolvGg.getInt(i16));
                EdgpIq23 = i16;
                int i17 = EdgpIq24;
                boolean z2 = yzolvGg.getInt(i17) != 0;
                EdgpIq24 = i17;
                int i18 = EdgpIq25;
                boolean z3 = yzolvGg.getInt(i18) != 0;
                EdgpIq25 = i18;
                int i19 = EdgpIq26;
                boolean Ads_z4 = yzolvGg.getInt(i19) != 0;
                EdgpIq26 = i19;
                int i20 = EdgpIq27;
                boolean z5 = yzolvGg.getInt(i20) != 0;
                EdgpIq27 = i20;
                int DataModel_i21 = EdgpIq28;
                long j9 = yzolvGg.getLong(DataModel_i21);
                EdgpIq28 = DataModel_i21;
                int i22 = EdgpIq29;
                long j10 = yzolvGg.getLong(i22);
                EdgpIq29 = i22;
                int i23 = EdgpIq30;
                if (!yzolvGg.isNull(i23)) {
                    bArr = yzolvGg.getBlob(i23);
                }
                EdgpIq30 = i23;
                arrayList.add(new WorkMgr_JfxwV(string, j8bBm6Bc, string2, string3, f6rOkeW, f6rOkeW2, j, j2, j3, new Eq0h9UWZu(rDKpR1, z2, z3, Ads_z4, z5, j9, j10, BitmapEffectRenderer_Merged.AAWjF6fH(bArr)), i2, JDp16, j4, j5, j6, j7, Ads_z, lfEweIeJ, Ads_i8, i10, j8, i13, i15));
            }
            yzolvGg.close();
            ef6xt5s3.ul9uLJUM();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            yzolvGg.close();
            ef6xt5s3.ul9uLJUM();
            throw th;
        }
    }

    public ArrayList ETXmI() {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        ezDzCv6.rj2oTU(1);
        workDatabase_Impl.whjgU();
        Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
        try {
            ArrayList arrayList = new ArrayList(yzolvGg.getCount());
            while (yzolvGg.moveToNext()) {
                arrayList.add(yzolvGg.isNull(0) ? null : yzolvGg.getString(0));
            }
            return arrayList;
        } finally {
            yzolvGg.close();
            ezDzCv6.ul9uLJUM();
        }
    }

    public ArrayList HFMOOd6dn(int i) {
        ef6Xt5S3 ef6xt5s3;
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        ezDzCv6.pCMOplmOO(1, i);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        workDatabase_Impl.whjgU();
        Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
        try {
            int EdgpIq = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "id");
            int EdgpIq2 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "state");
            int EdgpIq3 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "worker_class_name");
            int EdgpIq4 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "input_merger_class_name");
            int EdgpIq5 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "input");
            int EdgpIq6 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "output");
            int EdgpIq7 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "initial_delay");
            int EdgpIq8 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "interval_duration");
            int EdgpIq9 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "flex_duration");
            int EdgpIq10 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "run_attempt_count");
            int EdgpIq11 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "backoff_policy");
            int EdgpIq12 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "backoff_delay_duration");
            int EdgpIq13 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "last_enqueue_time");
            int EdgpIq14 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "minimum_retention_duration");
            ef6xt5s3 = ezDzCv6;
            try {
                int EdgpIq15 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "schedule_requested_at");
                int EdgpIq16 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "run_in_foreground");
                int EdgpIq17 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "out_of_quota_policy");
                int EdgpIq18 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "period_count");
                int EdgpIq19 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "generation");
                int EdgpIq20 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "next_schedule_time_override");
                int EdgpIq21 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "next_schedule_time_override_generation");
                int EdgpIq22 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "stop_reason");
                int EdgpIq23 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "required_network_type");
                int EdgpIq24 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_charging");
                int EdgpIq25 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_device_idle");
                int EdgpIq26 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_battery_not_low");
                int EdgpIq27 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_storage_not_low");
                int EdgpIq28 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "trigger_content_update_delay");
                int EdgpIq29 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "trigger_max_content_delay");
                int EdgpIq30 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "content_uri_triggers");
                int i2 = EdgpIq14;
                ArrayList arrayList = new ArrayList(yzolvGg.getCount());
                while (yzolvGg.moveToNext()) {
                    byte[] bArr = null;
                    String string = yzolvGg.isNull(EdgpIq) ? null : yzolvGg.getString(EdgpIq);
                    int j8bBm6Bc = BitmapEffectRenderer_Merged.j8bBm6Bc(yzolvGg.getInt(EdgpIq2));
                    String string2 = yzolvGg.isNull(EdgpIq3) ? null : yzolvGg.getString(EdgpIq3);
                    String string3 = yzolvGg.isNull(EdgpIq4) ? null : yzolvGg.getString(EdgpIq4);
                    z3SpmYI f6rOkeW = z3SpmYI.f6rOkeW(yzolvGg.isNull(EdgpIq5) ? null : yzolvGg.getBlob(EdgpIq5));
                    z3SpmYI f6rOkeW2 = z3SpmYI.f6rOkeW(yzolvGg.isNull(EdgpIq6) ? null : yzolvGg.getBlob(EdgpIq6));
                    long j = yzolvGg.getLong(EdgpIq7);
                    long j2 = yzolvGg.getLong(EdgpIq8);
                    long j3 = yzolvGg.getLong(EdgpIq9);
                    int i3 = yzolvGg.getInt(EdgpIq10);
                    int JDp16 = BitmapEffectRenderer_Merged.JDp16(yzolvGg.getInt(EdgpIq11));
                    long j4 = yzolvGg.getLong(EdgpIq12);
                    long j5 = yzolvGg.getLong(EdgpIq13);
                    int i4 = i2;
                    long j6 = yzolvGg.getLong(i4);
                    i2 = i4;
                    int i5 = EdgpIq15;
                    long j7 = yzolvGg.getLong(i5);
                    EdgpIq15 = i5;
                    int i6 = EdgpIq16;
                    boolean Ads_z = yzolvGg.getInt(i6) != 0;
                    EdgpIq16 = i6;
                    int i7 = EdgpIq17;
                    int lfEweIeJ = BitmapEffectRenderer_Merged.lfEweIeJ(yzolvGg.getInt(i7));
                    EdgpIq17 = i7;
                    int Ads_i8 = EdgpIq18;
                    int UI_i9 = yzolvGg.getInt(Ads_i8);
                    EdgpIq18 = Ads_i8;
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
                    int rDKpR1 = BitmapEffectRenderer_Merged.rDKpR1(yzolvGg.getInt(i17));
                    EdgpIq23 = i17;
                    int i18 = EdgpIq24;
                    boolean z2 = yzolvGg.getInt(i18) != 0;
                    EdgpIq24 = i18;
                    int i19 = EdgpIq25;
                    boolean z3 = yzolvGg.getInt(i19) != 0;
                    EdgpIq25 = i19;
                    int i20 = EdgpIq26;
                    boolean Ads_z4 = yzolvGg.getInt(i20) != 0;
                    EdgpIq26 = i20;
                    int DataModel_i21 = EdgpIq27;
                    boolean z5 = yzolvGg.getInt(DataModel_i21) != 0;
                    EdgpIq27 = DataModel_i21;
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
                    arrayList.add(new WorkMgr_JfxwV(string, j8bBm6Bc, string2, string3, f6rOkeW, f6rOkeW2, j, j2, j3, new Eq0h9UWZu(rDKpR1, z2, z3, Ads_z4, z5, j9, j10, BitmapEffectRenderer_Merged.AAWjF6fH(bArr)), i3, JDp16, j4, j5, j6, j7, Ads_z, lfEweIeJ, UI_i9, i11, j8, i14, i16));
                }
                yzolvGg.close();
                ef6xt5s3.ul9uLJUM();
                return arrayList;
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

    public float K9OlLG(float f) {
        DataModel_j7erPF j7erpf = (DataModel_j7erPF) this.AAWjF6fH;
        float HFMOOd6dn = (Float.isNaN(j7erpf.HFMOOd6dn()) ? TimelineKeyframeEngine.ezDzCv6 : j7erpf.HFMOOd6dn()) + f;
        float ezDzCv6 = UgSSdblux().ezDzCv6();
        Float KGq6Kc274 = BVWVeKmIb.KGq6Kc274(UgSSdblux().f6rOkeW.values());
        return EffectDef_p54LN8d.j8bBm6Bc(HFMOOd6dn, ezDzCv6, KGq6Kc274 != null ? KGq6Kc274.floatValue() : Float.NaN);
    }

    public void LjzdkTaiR(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        workDatabase_Impl.whjgU();
        WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) this.ul9uLJUM;
        iIivHb f6rOkeW = yezjerm.f6rOkeW();
        f6rOkeW.pCMOplmOO(1, BitmapEffectRenderer_Merged.vnhhF08tq(i));
        if (str == null) {
            f6rOkeW.rj2oTU(2);
        } else {
            f6rOkeW.l844Z(2, str);
        }
        workDatabase_Impl.ezDzCv6();
        try {
            f6rOkeW.f6rOkeW();
            workDatabase_Impl.wZgCypW();
        } finally {
            workDatabase_Impl.QVd7WzeM();
            yezjerm.ezDzCv6(f6rOkeW);
        }
    }

    public WorkMgr_JfxwV LyrUgTu(String str) {
        ef6Xt5S3 ef6xt5s3;
        int EdgpIq;
        int EdgpIq2;
        int EdgpIq3;
        int EdgpIq4;
        int EdgpIq5;
        int EdgpIq6;
        int EdgpIq7;
        int EdgpIq8;
        int EdgpIq9;
        int EdgpIq10;
        int EdgpIq11;
        int EdgpIq12;
        int EdgpIq13;
        int EdgpIq14;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(1, "SELECT * FROM workspec WHERE id=?");
        if (str == null) {
            ezDzCv6.rj2oTU(1);
        } else {
            ezDzCv6.l844Z(1, str);
        }
        workDatabase_Impl.whjgU();
        Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
        try {
            EdgpIq = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "id");
            EdgpIq2 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "state");
            EdgpIq3 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "worker_class_name");
            EdgpIq4 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "input_merger_class_name");
            EdgpIq5 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "input");
            EdgpIq6 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "output");
            EdgpIq7 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "initial_delay");
            EdgpIq8 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "interval_duration");
            EdgpIq9 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "flex_duration");
            EdgpIq10 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "run_attempt_count");
            EdgpIq11 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "backoff_policy");
            EdgpIq12 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "backoff_delay_duration");
            EdgpIq13 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "last_enqueue_time");
            EdgpIq14 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "minimum_retention_duration");
            ef6xt5s3 = ezDzCv6;
        } catch (Throwable th) {
            th = th;
            ef6xt5s3 = ezDzCv6;
        }
        try {
            int EdgpIq15 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "schedule_requested_at");
            int EdgpIq16 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "run_in_foreground");
            int EdgpIq17 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "out_of_quota_policy");
            int EdgpIq18 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "period_count");
            int EdgpIq19 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "generation");
            int EdgpIq20 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "next_schedule_time_override");
            int EdgpIq21 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "next_schedule_time_override_generation");
            int EdgpIq22 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "stop_reason");
            int EdgpIq23 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "required_network_type");
            int EdgpIq24 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_charging");
            int EdgpIq25 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_device_idle");
            int EdgpIq26 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_battery_not_low");
            int EdgpIq27 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_storage_not_low");
            int EdgpIq28 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "trigger_content_update_delay");
            int EdgpIq29 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "trigger_max_content_delay");
            int EdgpIq30 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "content_uri_triggers");
            WorkMgr_JfxwV jfxwV = null;
            byte[] blob = null;
            if (yzolvGg.moveToFirst()) {
                String string = yzolvGg.isNull(EdgpIq) ? null : yzolvGg.getString(EdgpIq);
                int j8bBm6Bc = BitmapEffectRenderer_Merged.j8bBm6Bc(yzolvGg.getInt(EdgpIq2));
                String string2 = yzolvGg.isNull(EdgpIq3) ? null : yzolvGg.getString(EdgpIq3);
                String string3 = yzolvGg.isNull(EdgpIq4) ? null : yzolvGg.getString(EdgpIq4);
                z3SpmYI f6rOkeW = z3SpmYI.f6rOkeW(yzolvGg.isNull(EdgpIq5) ? null : yzolvGg.getBlob(EdgpIq5));
                z3SpmYI f6rOkeW2 = z3SpmYI.f6rOkeW(yzolvGg.isNull(EdgpIq6) ? null : yzolvGg.getBlob(EdgpIq6));
                long j = yzolvGg.getLong(EdgpIq7);
                long j2 = yzolvGg.getLong(EdgpIq8);
                long j3 = yzolvGg.getLong(EdgpIq9);
                int i = yzolvGg.getInt(EdgpIq10);
                int JDp16 = BitmapEffectRenderer_Merged.JDp16(yzolvGg.getInt(EdgpIq11));
                long j4 = yzolvGg.getLong(EdgpIq12);
                long j5 = yzolvGg.getLong(EdgpIq13);
                long j6 = yzolvGg.getLong(EdgpIq14);
                long j7 = yzolvGg.getLong(EdgpIq15);
                boolean Ads_z = yzolvGg.getInt(EdgpIq16) != 0;
                int lfEweIeJ = BitmapEffectRenderer_Merged.lfEweIeJ(yzolvGg.getInt(EdgpIq17));
                int i2 = yzolvGg.getInt(EdgpIq18);
                int i3 = yzolvGg.getInt(EdgpIq19);
                long j8 = yzolvGg.getLong(EdgpIq20);
                int i4 = yzolvGg.getInt(EdgpIq21);
                int i5 = yzolvGg.getInt(EdgpIq22);
                int rDKpR1 = BitmapEffectRenderer_Merged.rDKpR1(yzolvGg.getInt(EdgpIq23));
                boolean z2 = yzolvGg.getInt(EdgpIq24) != 0;
                boolean z3 = yzolvGg.getInt(EdgpIq25) != 0;
                boolean Ads_z4 = yzolvGg.getInt(EdgpIq26) != 0;
                boolean z5 = yzolvGg.getInt(EdgpIq27) != 0;
                long j9 = yzolvGg.getLong(EdgpIq28);
                long j10 = yzolvGg.getLong(EdgpIq29);
                if (!yzolvGg.isNull(EdgpIq30)) {
                    blob = yzolvGg.getBlob(EdgpIq30);
                }
                jfxwV = new WorkMgr_JfxwV(string, j8bBm6Bc, string2, string3, f6rOkeW, f6rOkeW2, j, j2, j3, new Eq0h9UWZu(rDKpR1, z2, z3, Ads_z4, z5, j9, j10, BitmapEffectRenderer_Merged.AAWjF6fH(blob)), i, JDp16, j4, j5, j6, j7, Ads_z, lfEweIeJ, i2, i3, j8, i4, i5);
            }
            yzolvGg.close();
            ef6xt5s3.ul9uLJUM();
            return jfxwV;
        } catch (Throwable th2) {
            th = th2;
            yzolvGg.close();
            ef6xt5s3.ul9uLJUM();
            throw th;
        }
    }

    public void O6GpiiET(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        workDatabase_Impl.whjgU();
        WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) this.pCMOplmOO;
        iIivHb f6rOkeW = yezjerm.f6rOkeW();
        f6rOkeW.pCMOplmOO(1, j);
        if (str == null) {
            f6rOkeW.rj2oTU(2);
        } else {
            f6rOkeW.l844Z(2, str);
        }
        workDatabase_Impl.ezDzCv6();
        try {
            f6rOkeW.f6rOkeW();
            workDatabase_Impl.wZgCypW();
        } finally {
            workDatabase_Impl.QVd7WzeM();
            yezjerm.ezDzCv6(f6rOkeW);
        }
    }

    public int QVd7WzeM(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            ezDzCv6.rj2oTU(1);
        } else {
            ezDzCv6.l844Z(1, str);
        }
        workDatabase_Impl.whjgU();
        Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
        try {
            int i = 0;
            if (yzolvGg.moveToFirst()) {
                Integer valueOf = yzolvGg.isNull(0) ? null : Integer.valueOf(yzolvGg.getInt(0));
                if (valueOf != null) {
                    i = BitmapEffectRenderer_Merged.j8bBm6Bc(valueOf.intValue());
                }
            }
            return i;
        } finally {
            yzolvGg.close();
            ezDzCv6.ul9uLJUM();
        }
    }

    public jwwjB UgSSdblux() {
        return (jwwjB) ((DataModel_V5wTnZ) this.yzolvGg).getValue();
    }

    public float VqSO4Lt() {
        DataModel_j7erPF j7erpf = (DataModel_j7erPF) this.AAWjF6fH;
        if (!Float.isNaN(j7erpf.HFMOOd6dn())) {
            return j7erpf.HFMOOd6dn();
        }
        Analytics_xd5R7wH.UgSSdblux("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        return TimelineKeyframeEngine.ezDzCv6;
    }

    public Object ezDzCv6(float f, float f2, Object obj) {
        Graphics_e2XuJ e2xuj = (Graphics_e2XuJ) this.f6rOkeW;
        jwwjB UgSSdblux = UgSSdblux();
        float ul9uLJUM = UgSSdblux.ul9uLJUM(obj);
        float floatValue = ((Number) ((OeH2scV0n) this.whjgU).f6rOkeW()).floatValue();
        if (ul9uLJUM != f && !Float.isNaN(ul9uLJUM)) {
            if (ul9uLJUM < f) {
                if (f2 >= floatValue) {
                    Object whjgU = UgSSdblux.whjgU(f, true);
                    whjgU.getClass();
                    return whjgU;
                }
                Object whjgU2 = UgSSdblux.whjgU(f, true);
                whjgU2.getClass();
                if (f >= Math.abs(Math.abs(((Number) e2xuj.invoke(Float.valueOf(Math.abs(UgSSdblux.ul9uLJUM(whjgU2) - ul9uLJUM)))).floatValue()) + ul9uLJUM)) {
                    return whjgU2;
                }
            } else {
                if (f2 <= (-floatValue)) {
                    Object whjgU3 = UgSSdblux.whjgU(f, false);
                    whjgU3.getClass();
                    return whjgU3;
                }
                Object whjgU4 = UgSSdblux.whjgU(f, false);
                whjgU4.getClass();
                float abs = Math.abs(ul9uLJUM - Math.abs(((Number) e2xuj.invoke(Float.valueOf(Math.abs(ul9uLJUM - UgSSdblux.ul9uLJUM(whjgU4))))).floatValue()));
                if (f >= TimelineKeyframeEngine.ezDzCv6 ? f <= abs : Math.abs(f) >= abs) {
                    return whjgU4;
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f6rOkeW(ThEksu thEksu, GFJAX3 gfjax3, ZoQjxgQI zoQjxgQI) {
        P4hvw0hp p4hvw0hp;
        int i;
        Object f6rOkeW;
        dLG4I dlg4i = (dLG4I) this.ul9uLJUM;
        DataModel_j7erPF j7erpf = (DataModel_j7erPF) this.AAWjF6fH;
        try {
            if (zoQjxgQI instanceof P4hvw0hp) {
                p4hvw0hp = (P4hvw0hp) zoQjxgQI;
                int i2 = p4hvw0hp.QVd7WzeM;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    p4hvw0hp.QVd7WzeM = i2 - Integer.MIN_VALUE;
                    Object obj = p4hvw0hp.ADIKda;
                    i = p4hvw0hp.QVd7WzeM;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        yfLoAoYqJ yfloaoyqj = (yfLoAoYqJ) this.l844Z;
                        Skjdi skjdi = null;
                        PoseTrack_X10Z9 x10z9 = new PoseTrack_X10Z9(this, gfjax3, skjdi, 0);
                        p4hvw0hp.QVd7WzeM = 1;
                        yfloaoyqj.getClass();
                        Object AAWjF6fH = EffectDef_VVuLd.AAWjF6fH(new Uh7pZ(thEksu, yfloaoyqj, x10z9, skjdi, 4), p4hvw0hp);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (AAWjF6fH == chvqd) {
                            return chvqd;
                        }
                    } else {
                        if (i != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    f6rOkeW = UgSSdblux().f6rOkeW(j7erpf.HFMOOd6dn());
                    if (f6rOkeW != null && Math.abs(j7erpf.HFMOOd6dn() - UgSSdblux().ul9uLJUM(f6rOkeW)) <= 0.5f && ((Boolean) dlg4i.invoke(f6rOkeW)).booleanValue()) {
                        rj2oTU(f6rOkeW);
                    }
                    return RHta768t.f6rOkeW;
                }
            }
            if (i != 0) {
            }
            f6rOkeW = UgSSdblux().f6rOkeW(j7erpf.HFMOOd6dn());
            if (f6rOkeW != null) {
                rj2oTU(f6rOkeW);
            }
            return RHta768t.f6rOkeW;
        } finally {
        }
        p4hvw0hp = new P4hvw0hp(this, zoQjxgQI);
        Object obj2 = p4hvw0hp.ADIKda;
        i = p4hvw0hp.QVd7WzeM;
    }

    public void kYyJL6z(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        workDatabase_Impl.whjgU();
        WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) this.LyrUgTu;
        iIivHb f6rOkeW = yezjerm.f6rOkeW();
        f6rOkeW.pCMOplmOO(1, i);
        if (str == null) {
            f6rOkeW.rj2oTU(2);
        } else {
            f6rOkeW.l844Z(2, str);
        }
        workDatabase_Impl.ezDzCv6();
        try {
            f6rOkeW.f6rOkeW();
            workDatabase_Impl.wZgCypW();
        } finally {
            workDatabase_Impl.QVd7WzeM();
            yezjerm.ezDzCv6(f6rOkeW);
        }
    }

    public ArrayList l844Z() {
        ef6Xt5S3 ef6xt5s3;
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        ezDzCv6.pCMOplmOO(1, 200L);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        workDatabase_Impl.whjgU();
        Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
        try {
            int EdgpIq = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "id");
            int EdgpIq2 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "state");
            int EdgpIq3 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "worker_class_name");
            int EdgpIq4 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "input_merger_class_name");
            int EdgpIq5 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "input");
            int EdgpIq6 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "output");
            int EdgpIq7 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "initial_delay");
            int EdgpIq8 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "interval_duration");
            int EdgpIq9 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "flex_duration");
            int EdgpIq10 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "run_attempt_count");
            int EdgpIq11 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "backoff_policy");
            int EdgpIq12 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "backoff_delay_duration");
            int EdgpIq13 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "last_enqueue_time");
            int EdgpIq14 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "minimum_retention_duration");
            ef6xt5s3 = ezDzCv6;
            try {
                int EdgpIq15 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "schedule_requested_at");
                int EdgpIq16 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "run_in_foreground");
                int EdgpIq17 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "out_of_quota_policy");
                int EdgpIq18 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "period_count");
                int EdgpIq19 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "generation");
                int EdgpIq20 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "next_schedule_time_override");
                int EdgpIq21 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "next_schedule_time_override_generation");
                int EdgpIq22 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "stop_reason");
                int EdgpIq23 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "required_network_type");
                int EdgpIq24 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_charging");
                int EdgpIq25 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_device_idle");
                int EdgpIq26 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_battery_not_low");
                int EdgpIq27 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_storage_not_low");
                int EdgpIq28 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "trigger_content_update_delay");
                int EdgpIq29 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "trigger_max_content_delay");
                int EdgpIq30 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "content_uri_triggers");
                int i = EdgpIq14;
                ArrayList arrayList = new ArrayList(yzolvGg.getCount());
                while (yzolvGg.moveToNext()) {
                    byte[] bArr = null;
                    String string = yzolvGg.isNull(EdgpIq) ? null : yzolvGg.getString(EdgpIq);
                    int j8bBm6Bc = BitmapEffectRenderer_Merged.j8bBm6Bc(yzolvGg.getInt(EdgpIq2));
                    String string2 = yzolvGg.isNull(EdgpIq3) ? null : yzolvGg.getString(EdgpIq3);
                    String string3 = yzolvGg.isNull(EdgpIq4) ? null : yzolvGg.getString(EdgpIq4);
                    z3SpmYI f6rOkeW = z3SpmYI.f6rOkeW(yzolvGg.isNull(EdgpIq5) ? null : yzolvGg.getBlob(EdgpIq5));
                    z3SpmYI f6rOkeW2 = z3SpmYI.f6rOkeW(yzolvGg.isNull(EdgpIq6) ? null : yzolvGg.getBlob(EdgpIq6));
                    long j = yzolvGg.getLong(EdgpIq7);
                    long j2 = yzolvGg.getLong(EdgpIq8);
                    long j3 = yzolvGg.getLong(EdgpIq9);
                    int i2 = yzolvGg.getInt(EdgpIq10);
                    int JDp16 = BitmapEffectRenderer_Merged.JDp16(yzolvGg.getInt(EdgpIq11));
                    long j4 = yzolvGg.getLong(EdgpIq12);
                    long j5 = yzolvGg.getLong(EdgpIq13);
                    int i3 = i;
                    long j6 = yzolvGg.getLong(i3);
                    i = i3;
                    int i4 = EdgpIq15;
                    long j7 = yzolvGg.getLong(i4);
                    EdgpIq15 = i4;
                    int i5 = EdgpIq16;
                    boolean Ads_z = yzolvGg.getInt(i5) != 0;
                    EdgpIq16 = i5;
                    int i6 = EdgpIq17;
                    int lfEweIeJ = BitmapEffectRenderer_Merged.lfEweIeJ(yzolvGg.getInt(i6));
                    EdgpIq17 = i6;
                    int i7 = EdgpIq18;
                    int Ads_i8 = yzolvGg.getInt(i7);
                    EdgpIq18 = i7;
                    int UI_i9 = EdgpIq19;
                    int i10 = yzolvGg.getInt(UI_i9);
                    EdgpIq19 = UI_i9;
                    int i11 = EdgpIq20;
                    long j8 = yzolvGg.getLong(i11);
                    EdgpIq20 = i11;
                    int i12 = EdgpIq21;
                    int i13 = yzolvGg.getInt(i12);
                    EdgpIq21 = i12;
                    int i14 = EdgpIq22;
                    int i15 = yzolvGg.getInt(i14);
                    EdgpIq22 = i14;
                    int i16 = EdgpIq23;
                    int rDKpR1 = BitmapEffectRenderer_Merged.rDKpR1(yzolvGg.getInt(i16));
                    EdgpIq23 = i16;
                    int i17 = EdgpIq24;
                    boolean z2 = yzolvGg.getInt(i17) != 0;
                    EdgpIq24 = i17;
                    int i18 = EdgpIq25;
                    boolean z3 = yzolvGg.getInt(i18) != 0;
                    EdgpIq25 = i18;
                    int i19 = EdgpIq26;
                    boolean Ads_z4 = yzolvGg.getInt(i19) != 0;
                    EdgpIq26 = i19;
                    int i20 = EdgpIq27;
                    boolean z5 = yzolvGg.getInt(i20) != 0;
                    EdgpIq27 = i20;
                    int DataModel_i21 = EdgpIq28;
                    long j9 = yzolvGg.getLong(DataModel_i21);
                    EdgpIq28 = DataModel_i21;
                    int i22 = EdgpIq29;
                    long j10 = yzolvGg.getLong(i22);
                    EdgpIq29 = i22;
                    int i23 = EdgpIq30;
                    if (!yzolvGg.isNull(i23)) {
                        bArr = yzolvGg.getBlob(i23);
                    }
                    EdgpIq30 = i23;
                    arrayList.add(new WorkMgr_JfxwV(string, j8bBm6Bc, string2, string3, f6rOkeW, f6rOkeW2, j, j2, j3, new Eq0h9UWZu(rDKpR1, z2, z3, Ads_z4, z5, j9, j10, BitmapEffectRenderer_Merged.AAWjF6fH(bArr)), i2, JDp16, j4, j5, j6, j7, Ads_z, lfEweIeJ, Ads_i8, i10, j8, i13, i15));
                }
                yzolvGg.close();
                ef6xt5s3.ul9uLJUM();
                return arrayList;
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

    public ArrayList pCMOplmOO() {
        ef6Xt5S3 ef6xt5s3;
        int EdgpIq;
        int EdgpIq2;
        int EdgpIq3;
        int EdgpIq4;
        int EdgpIq5;
        int EdgpIq6;
        int EdgpIq7;
        int EdgpIq8;
        int EdgpIq9;
        int EdgpIq10;
        int EdgpIq11;
        int EdgpIq12;
        int EdgpIq13;
        int EdgpIq14;
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        workDatabase_Impl.whjgU();
        Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
        try {
            EdgpIq = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "id");
            EdgpIq2 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "state");
            EdgpIq3 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "worker_class_name");
            EdgpIq4 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "input_merger_class_name");
            EdgpIq5 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "input");
            EdgpIq6 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "output");
            EdgpIq7 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "initial_delay");
            EdgpIq8 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "interval_duration");
            EdgpIq9 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "flex_duration");
            EdgpIq10 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "run_attempt_count");
            EdgpIq11 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "backoff_policy");
            EdgpIq12 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "backoff_delay_duration");
            EdgpIq13 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "last_enqueue_time");
            EdgpIq14 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "minimum_retention_duration");
            ef6xt5s3 = ezDzCv6;
        } catch (Throwable th) {
            th = th;
            ef6xt5s3 = ezDzCv6;
        }
        try {
            int EdgpIq15 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "schedule_requested_at");
            int EdgpIq16 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "run_in_foreground");
            int EdgpIq17 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "out_of_quota_policy");
            int EdgpIq18 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "period_count");
            int EdgpIq19 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "generation");
            int EdgpIq20 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "next_schedule_time_override");
            int EdgpIq21 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "next_schedule_time_override_generation");
            int EdgpIq22 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "stop_reason");
            int EdgpIq23 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "required_network_type");
            int EdgpIq24 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_charging");
            int EdgpIq25 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_device_idle");
            int EdgpIq26 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_battery_not_low");
            int EdgpIq27 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "requires_storage_not_low");
            int EdgpIq28 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "trigger_content_update_delay");
            int EdgpIq29 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "trigger_max_content_delay");
            int EdgpIq30 = EffectDef_gFtJR2g0.EdgpIq(yzolvGg, "content_uri_triggers");
            int i = EdgpIq14;
            ArrayList arrayList = new ArrayList(yzolvGg.getCount());
            while (yzolvGg.moveToNext()) {
                byte[] bArr = null;
                String string = yzolvGg.isNull(EdgpIq) ? null : yzolvGg.getString(EdgpIq);
                int j8bBm6Bc = BitmapEffectRenderer_Merged.j8bBm6Bc(yzolvGg.getInt(EdgpIq2));
                String string2 = yzolvGg.isNull(EdgpIq3) ? null : yzolvGg.getString(EdgpIq3);
                String string3 = yzolvGg.isNull(EdgpIq4) ? null : yzolvGg.getString(EdgpIq4);
                z3SpmYI f6rOkeW = z3SpmYI.f6rOkeW(yzolvGg.isNull(EdgpIq5) ? null : yzolvGg.getBlob(EdgpIq5));
                z3SpmYI f6rOkeW2 = z3SpmYI.f6rOkeW(yzolvGg.isNull(EdgpIq6) ? null : yzolvGg.getBlob(EdgpIq6));
                long j = yzolvGg.getLong(EdgpIq7);
                long j2 = yzolvGg.getLong(EdgpIq8);
                long j3 = yzolvGg.getLong(EdgpIq9);
                int i2 = yzolvGg.getInt(EdgpIq10);
                int JDp16 = BitmapEffectRenderer_Merged.JDp16(yzolvGg.getInt(EdgpIq11));
                long j4 = yzolvGg.getLong(EdgpIq12);
                long j5 = yzolvGg.getLong(EdgpIq13);
                int i3 = i;
                long j6 = yzolvGg.getLong(i3);
                i = i3;
                int i4 = EdgpIq15;
                long j7 = yzolvGg.getLong(i4);
                EdgpIq15 = i4;
                int i5 = EdgpIq16;
                boolean Ads_z = yzolvGg.getInt(i5) != 0;
                EdgpIq16 = i5;
                int i6 = EdgpIq17;
                int lfEweIeJ = BitmapEffectRenderer_Merged.lfEweIeJ(yzolvGg.getInt(i6));
                EdgpIq17 = i6;
                int i7 = EdgpIq18;
                int Ads_i8 = yzolvGg.getInt(i7);
                EdgpIq18 = i7;
                int UI_i9 = EdgpIq19;
                int i10 = yzolvGg.getInt(UI_i9);
                EdgpIq19 = UI_i9;
                int i11 = EdgpIq20;
                long j8 = yzolvGg.getLong(i11);
                EdgpIq20 = i11;
                int i12 = EdgpIq21;
                int i13 = yzolvGg.getInt(i12);
                EdgpIq21 = i12;
                int i14 = EdgpIq22;
                int i15 = yzolvGg.getInt(i14);
                EdgpIq22 = i14;
                int i16 = EdgpIq23;
                int rDKpR1 = BitmapEffectRenderer_Merged.rDKpR1(yzolvGg.getInt(i16));
                EdgpIq23 = i16;
                int i17 = EdgpIq24;
                boolean z2 = yzolvGg.getInt(i17) != 0;
                EdgpIq24 = i17;
                int i18 = EdgpIq25;
                boolean z3 = yzolvGg.getInt(i18) != 0;
                EdgpIq25 = i18;
                int i19 = EdgpIq26;
                boolean Ads_z4 = yzolvGg.getInt(i19) != 0;
                EdgpIq26 = i19;
                int i20 = EdgpIq27;
                boolean z5 = yzolvGg.getInt(i20) != 0;
                EdgpIq27 = i20;
                int DataModel_i21 = EdgpIq28;
                long j9 = yzolvGg.getLong(DataModel_i21);
                EdgpIq28 = DataModel_i21;
                int i22 = EdgpIq29;
                long j10 = yzolvGg.getLong(i22);
                EdgpIq29 = i22;
                int i23 = EdgpIq30;
                if (!yzolvGg.isNull(i23)) {
                    bArr = yzolvGg.getBlob(i23);
                }
                EdgpIq30 = i23;
                arrayList.add(new WorkMgr_JfxwV(string, j8bBm6Bc, string2, string3, f6rOkeW, f6rOkeW2, j, j2, j3, new Eq0h9UWZu(rDKpR1, z2, z3, Ads_z4, z5, j9, j10, BitmapEffectRenderer_Merged.AAWjF6fH(bArr)), i2, JDp16, j4, j5, j6, j7, Ads_z, lfEweIeJ, Ads_i8, i10, j8, i13, i15));
            }
            yzolvGg.close();
            ef6xt5s3.ul9uLJUM();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            yzolvGg.close();
            ef6xt5s3.ul9uLJUM();
            throw th;
        }
    }

    public void qLct9R1Ik(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        workDatabase_Impl.whjgU();
        WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) this.QVd7WzeM;
        iIivHb f6rOkeW = yezjerm.f6rOkeW();
        if (str == null) {
            f6rOkeW.rj2oTU(1);
        } else {
            f6rOkeW.l844Z(1, str);
        }
        f6rOkeW.pCMOplmOO(2, i);
        workDatabase_Impl.ezDzCv6();
        try {
            f6rOkeW.f6rOkeW();
            workDatabase_Impl.wZgCypW();
        } finally {
            workDatabase_Impl.QVd7WzeM();
            yezjerm.ezDzCv6(f6rOkeW);
        }
    }

    public void rGxYDgGQl(Object obj) {
        ((DataModel_V5wTnZ) this.ETXmI).setValue(obj);
    }

    public void rj2oTU(Object obj) {
        ((DataModel_V5wTnZ) this.HFMOOd6dn).setValue(obj);
    }

    public void ul9uLJUM(MLInfer_uJAF4F ujaf4f) {
        File file;
        UI_un0.ETXmI();
        UI_un0.ETXmI();
        WorkMgr_kKz4q kkz4q = (WorkMgr_kKz4q) this.ul9uLJUM;
        kkz4q.getClass();
        try {
            Ads_VXsn68o vXsn68o = (Ads_VXsn68o) kkz4q.QVd7WzeM;
            String str = (String) kkz4q.AAWjF6fH;
            vXsn68o.getClass();
            new File((File) vXsn68o.QVd7WzeM, str).createNewFile();
        } catch (IOException unused) {
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        try {
            try {
                try {
                    ((HT7MoQF2W) this.ADIKda).whjgU(new Analytics_xd5R7wH(11));
                    ((Analytics_TUrrQLH) this.UgSSdblux).HFMOOd6dn();
                } finally {
                    UI_un0.ETXmI();
                    try {
                        WorkMgr_kKz4q kkz4q2 = (WorkMgr_kKz4q) this.ul9uLJUM;
                        Ads_VXsn68o vXsn68o2 = (Ads_VXsn68o) kkz4q2.QVd7WzeM;
                        String str2 = (String) kkz4q2.AAWjF6fH;
                        vXsn68o2.getClass();
                        new File((File) vXsn68o2.QVd7WzeM, str2).delete();
                    } catch (Exception unused2) {
                    }
                }
            } catch (Exception unused3) {
                UI_un0.ETXmI();
                WorkMgr_kKz4q kkz4q3 = (WorkMgr_kKz4q) this.ul9uLJUM;
                Ads_VXsn68o vXsn68o3 = (Ads_VXsn68o) kkz4q3.QVd7WzeM;
                String str3 = (String) kkz4q3.AAWjF6fH;
                vXsn68o3.getClass();
                file = new File((File) vXsn68o3.QVd7WzeM, str3);
            }
            if (!ujaf4f.HFMOOd6dn().whjgU.f6rOkeW) {
                Log.isLoggable("FirebaseCrashlytics", 3);
                throw new RuntimeException("Collection Ads_of crash reports disabled in Crashlytics settings.");
            }
            Analytics_TUrrQLH tUrrQLH = (Analytics_TUrrQLH) this.UgSSdblux;
            tUrrQLH.getClass();
            UI_un0.ETXmI();
            Waw5eRKpW waw5eRKpW = tUrrQLH.LyrUgTu;
            if (!(waw5eRKpW != null && waw5eRKpW.l844Z.get())) {
                Log.isLoggable("FirebaseCrashlytics", 2);
                try {
                    tUrrQLH.whjgU(true, ujaf4f, true);
                    Log.isLoggable("FirebaseCrashlytics", 2);
                } catch (Exception unused4) {
                }
            }
            ((Analytics_TUrrQLH) this.UgSSdblux).pCMOplmOO(((pvwaZB) ((AtomicReference) ujaf4f.qLct9R1Ik).get()).f6rOkeW);
            WorkMgr_kKz4q kkz4q4 = (WorkMgr_kKz4q) this.ul9uLJUM;
            Ads_VXsn68o vXsn68o4 = (Ads_VXsn68o) kkz4q4.QVd7WzeM;
            String str4 = (String) kkz4q4.AAWjF6fH;
            vXsn68o4.getClass();
            file = new File((File) vXsn68o4.QVd7WzeM, str4);
            file.delete();
        } catch (Exception unused5) {
        }
    }

    public void v1apS(String str, z3SpmYI z3spmyi) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        workDatabase_Impl.whjgU();
        WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) this.HFMOOd6dn;
        iIivHb f6rOkeW = yezjerm.f6rOkeW();
        byte[] ezDzCv6 = z3SpmYI.ezDzCv6(z3spmyi);
        if (ezDzCv6 == null) {
            f6rOkeW.rj2oTU(1);
        } else {
            f6rOkeW.wZgCypW(1, ezDzCv6);
        }
        if (str == null) {
            f6rOkeW.rj2oTU(2);
        } else {
            f6rOkeW.l844Z(2, str);
        }
        workDatabase_Impl.ezDzCv6();
        try {
            f6rOkeW.f6rOkeW();
            workDatabase_Impl.wZgCypW();
        } finally {
            workDatabase_Impl.QVd7WzeM();
            yezjerm.ezDzCv6(f6rOkeW);
        }
    }

    public void wZgCypW(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        workDatabase_Impl.whjgU();
        WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) this.ETXmI;
        iIivHb f6rOkeW = yezjerm.f6rOkeW();
        f6rOkeW.pCMOplmOO(1, j);
        if (str == null) {
            f6rOkeW.rj2oTU(2);
        } else {
            f6rOkeW.l844Z(2, str);
        }
        workDatabase_Impl.ezDzCv6();
        try {
            f6rOkeW.f6rOkeW();
            workDatabase_Impl.wZgCypW();
        } finally {
            workDatabase_Impl.QVd7WzeM();
            yezjerm.ezDzCv6(f6rOkeW);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object whjgU(Object obj, ThEksu thEksu, vcdmTr vcdmtr, ZoQjxgQI zoQjxgQI) {
        jqxcouGU jqxcougu;
        int i;
        Object f6rOkeW;
        dLG4I dlg4i = (dLG4I) this.ul9uLJUM;
        DataModel_j7erPF j7erpf = (DataModel_j7erPF) this.AAWjF6fH;
        try {
            if (zoQjxgQI instanceof jqxcouGU) {
                jqxcougu = (jqxcouGU) zoQjxgQI;
                int i2 = jqxcougu.QVd7WzeM;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    jqxcougu.QVd7WzeM = i2 - Integer.MIN_VALUE;
                    jqxcouGU jqxcougu2 = jqxcougu;
                    Object obj2 = jqxcougu2.ADIKda;
                    i = jqxcougu2.QVd7WzeM;
                    Skjdi skjdi = null;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                        if (!UgSSdblux().f6rOkeW.containsKey(obj)) {
                            rj2oTU(obj);
                            return RHta768t.f6rOkeW;
                        }
                        yfLoAoYqJ yfloaoyqj = (yfLoAoYqJ) this.l844Z;
                        try {
                            PoseTrack_WySunq wySunq = new PoseTrack_WySunq(this, obj, vcdmtr, skjdi, 0);
                            jqxcougu2.QVd7WzeM = 1;
                            yfloaoyqj.getClass();
                            Object AAWjF6fH = EffectDef_VVuLd.AAWjF6fH(new Uh7pZ(thEksu, yfloaoyqj, wySunq, skjdi, 4), jqxcougu2);
                            cHVQD chvqd = cHVQD.ADIKda;
                            if (AAWjF6fH == chvqd) {
                                return chvqd;
                            }
                        } catch (Throwable th) {
                            th = th;
                            skjdi = null;
                            rGxYDgGQl(skjdi);
                            Object f6rOkeW2 = UgSSdblux().f6rOkeW(j7erpf.HFMOOd6dn());
                            if (f6rOkeW2 != null && Math.abs(j7erpf.HFMOOd6dn() - UgSSdblux().ul9uLJUM(f6rOkeW2)) <= 0.5f && ((Boolean) dlg4i.invoke(f6rOkeW2)).booleanValue()) {
                                rj2oTU(f6rOkeW2);
                            }
                            throw th;
                        }
                    } else {
                        if (i != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                    }
                    rGxYDgGQl(null);
                    f6rOkeW = UgSSdblux().f6rOkeW(j7erpf.HFMOOd6dn());
                    if (f6rOkeW != null && Math.abs(j7erpf.HFMOOd6dn() - UgSSdblux().ul9uLJUM(f6rOkeW)) <= 0.5f && ((Boolean) dlg4i.invoke(f6rOkeW)).booleanValue()) {
                        rj2oTU(f6rOkeW);
                    }
                    return RHta768t.f6rOkeW;
                }
            }
            if (i != 0) {
            }
            rGxYDgGQl(null);
            f6rOkeW = UgSSdblux().f6rOkeW(j7erpf.HFMOOd6dn());
            if (f6rOkeW != null) {
                rj2oTU(f6rOkeW);
            }
            return RHta768t.f6rOkeW;
        } catch (Throwable th2) {
            th = th2;
        }
        jqxcougu = new jqxcouGU(this, zoQjxgQI);
        jqxcouGU jqxcougu22 = jqxcougu;
        Object obj22 = jqxcougu22.ADIKda;
        i = jqxcougu22.QVd7WzeM;
        Skjdi skjdi2 = null;
    }

    public ArrayList yzolvGg() {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f6rOkeW;
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
        ezDzCv6.l844Z(1, "offline_ping_sender_work");
        workDatabase_Impl.whjgU();
        Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
        try {
            ArrayList arrayList = new ArrayList(yzolvGg.getCount());
            while (yzolvGg.moveToNext()) {
                arrayList.add(yzolvGg.isNull(0) ? null : yzolvGg.getString(0));
            }
            return arrayList;
        } finally {
            yzolvGg.close();
            ezDzCv6.ul9uLJUM();
        }
    }

    public WorkMgr_xPpWBp(Analytics_xAHeaZ xaheaz, Analytics_VTCCSLK vtccslk, QbB3Yj qbB3Yj, Graphics_VfGLH9F vfGLH9F, HT7MoQF2W hT7MoQF2W, HT7MoQF2W hT7MoQF2W2, Ads_VXsn68o vXsn68o, fcNDybMR fcndybmr, UI_uv0 uv0Var, UI_un0 un0Var) {
        this.whjgU = vfGLH9F;
        xaheaz.f6rOkeW();
        this.f6rOkeW = xaheaz.f6rOkeW;
        this.HFMOOd6dn = vtccslk;
        this.ETXmI = qbB3Yj;
        this.ADIKda = hT7MoQF2W;
        this.AAWjF6fH = hT7MoQF2W2;
        this.pCMOplmOO = vXsn68o;
        this.QVd7WzeM = fcndybmr;
        this.yzolvGg = uv0Var;
        this.LyrUgTu = un0Var;
        System.currentTimeMillis();
        this.ezDzCv6 = new v01(7);
    }

    public WorkMgr_xPpWBp(tCoDq tcodq, Graphics_e2XuJ e2xuj, OeH2scV0n oeH2scV0n, GLRender_N2FX9 n2fx9, dLG4I dlg4i) {
        this.f6rOkeW = e2xuj;
        this.whjgU = oeH2scV0n;
        this.ezDzCv6 = n2fx9;
        this.ul9uLJUM = dlg4i;
        this.l844Z = new yfLoAoYqJ();
        this.UgSSdblux = new LKAjAduc5(this);
        this.HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(tcodq);
        this.pCMOplmOO = EffectDef_lpDEzQ097.rj2oTU(new ywBIk(this, 0));
        this.ADIKda = EffectDef_lpDEzQ097.rj2oTU(new ywBIk(this, 1));
        this.AAWjF6fH = new DataModel_j7erPF(Float.NaN);
        EffectDef_lpDEzQ097.rGxYDgGQl(new ywBIk(this, 2), Graphics_yhKfRoIU.nccOKIk2y);
        this.QVd7WzeM = new DataModel_j7erPF(TimelineKeyframeEngine.ezDzCv6);
        this.ETXmI = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.yzolvGg = EffectDef_lpDEzQ097.Nz1TwXGk(new jwwjB(LQieKsISC.ADIKda));
        this.LyrUgTu = new QG0kz0(this);
    }
}
