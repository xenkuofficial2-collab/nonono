package defpackage;

/* loaded from: classes2.dex */
public abstract class ne {
    public static final WorkMgr_w0 UgSSdblux;
    public static final WorkMgr_w0 ezDzCv6;
    public static final WorkMgr_w0 ul9uLJUM;
    public static final WorkMgr_w0 f6rOkeW = WorkMgr_w0.BeCsUfuE(10000, "gads:dynamite_load:fail:sample_rate");
    public static final WorkMgr_w0 whjgU = WorkMgr_w0.j8bBm6Bc("gads:report_dynamite_crash_in_background_thread", false);
    public static final WorkMgr_w0 l844Z = WorkMgr_w0.j8bBm6Bc("gads:sdk_crash_report_full_stacktrace", false);

    static {
        int i = 4;
        int i2 = 20;
        ezDzCv6 = new WorkMgr_w0("gads:public_beta:traffic_multiplier", "1.0", i, i2);
        ul9uLJUM = new WorkMgr_w0("gads:sdk_crash_report_class_prefix", "com.google.", i, i2);
        UgSSdblux = new WorkMgr_w0("gads:trapped_exception_sample_rate", Double.valueOf(0.01d), 3, i2);
    }
}
