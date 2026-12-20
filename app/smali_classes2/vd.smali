.class public abstract Lvd;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final ezDzCv6:LWorkMgr_w0;

.field public static final f6rOkeW:LWorkMgr_w0;

.field public static final l844Z:LWorkMgr_w0;

.field public static final ul9uLJUM:LWorkMgr_w0;

.field public static final whjgU:LWorkMgr_w0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LWorkMgr_w0;

    const-wide v1, 0x3f9eb851eb851eb8L    # 0.03

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    const/4 v2, 0x3

    const/16 v3, 0x14

    const-string v4, "gads:cui_monitoring_session_sample_rate"

    invoke-direct {v0, v4, v1, v2, v3}, LWorkMgr_w0;-><init>(Ljava/io/Serializable;Ljava/lang/Object;II)V

    sput-object v0, Lvd;->f6rOkeW:LWorkMgr_w0;

    const-string v0, "gads:cui_monitoring_enabled"

    const/4 v1, 0x1

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lvd;->whjgU:LWorkMgr_w0;

    const-string v0, "gads:cui_monitoring_v2_enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lvd;->ezDzCv6:LWorkMgr_w0;

    const-string v0, "gads:cui_monitoring_v3_enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lvd;->ul9uLJUM:LWorkMgr_w0;

    const-string v0, "gads:cui_monitoring_v4_enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lvd;->l844Z:LWorkMgr_w0;

    return-void
.end method
