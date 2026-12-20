.class public abstract Lsd;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final HFMOOd6dn:LWorkMgr_w0;

.field public static final UgSSdblux:LWorkMgr_w0;

.field public static final ezDzCv6:LWorkMgr_w0;

.field public static final f6rOkeW:LWorkMgr_w0;

.field public static final l844Z:LWorkMgr_w0;

.field public static final pCMOplmOO:LWorkMgr_w0;

.field public static final ul9uLJUM:LWorkMgr_w0;

.field public static final whjgU:LWorkMgr_w0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    const-string v0, "gads:app_permissions_caching_expiry_ms:expiry"

    const-wide/32 v1, 0xea60

    invoke-static {v1, v2, v0}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lsd;->f6rOkeW:LWorkMgr_w0;

    const-wide/16 v0, 0x1388

    const-string v2, "gads:audio_caching_expiry_ms:expiry"

    invoke-static {v0, v1, v2}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v2

    sput-object v2, Lsd;->whjgU:LWorkMgr_w0;

    const-string v2, "gads:battery_caching_expiry_ms:expiry"

    const-wide/16 v3, 0x2710

    invoke-static {v3, v4, v2}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v2

    sput-object v2, Lsd;->ezDzCv6:LWorkMgr_w0;

    const-string v2, "gads:device_info_caching_expiry_ms:expiry"

    const-wide/32 v3, 0x493e0

    invoke-static {v3, v4, v2}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v2

    sput-object v2, Lsd;->ul9uLJUM:LWorkMgr_w0;

    const-wide/32 v2, 0x927c0

    const-string v4, "gads:hsdp_caching_expiry_ms:expiry"

    invoke-static {v2, v3, v4}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v4

    sput-object v4, Lsd;->l844Z:LWorkMgr_w0;

    const-string v4, "gads:memory_caching_expiry_ms:expiry"

    invoke-static {v0, v1, v4}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v4

    sput-object v4, Lsd;->UgSSdblux:LWorkMgr_w0;

    const-string v4, "gads:sdk_environment_caching_expiry_ms:expiry"

    invoke-static {v2, v3, v4}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v2

    sput-object v2, Lsd;->HFMOOd6dn:LWorkMgr_w0;

    const-string v2, "gads:telephony_caching_expiry_ms:expiry"

    invoke-static {v0, v1, v2}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lsd;->pCMOplmOO:LWorkMgr_w0;

    return-void
.end method
