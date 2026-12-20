.class public abstract Lfe;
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
    .locals 3

    const-string v0, "gads:delegating_web_view_client_recursion_detection:enabled"

    const/4 v1, 0x0

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lfe;->f6rOkeW:LWorkMgr_w0;

    const-string v0, "gads:paw_app_signals:document_start_js:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lfe;->whjgU:LWorkMgr_w0;

    const-string v0, "gads:paw_app_signals:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lfe;->ezDzCv6:LWorkMgr_w0;

    const-string v0, "gads:paw_delegate_web_view_client:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lfe;->ul9uLJUM:LWorkMgr_w0;

    const-string v0, "gads:paw_cache:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lfe;->l844Z:LWorkMgr_w0;

    const-string v0, "gads:paw_cache:refresh_interval_seconds"

    const-wide/16 v1, 0x1e

    invoke-static {v1, v2, v0}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lfe;->UgSSdblux:LWorkMgr_w0;

    const-string v0, "gads:paw_cache:retry_delay_seconds"

    const-wide/16 v1, 0xa

    invoke-static {v1, v2, v0}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lfe;->HFMOOd6dn:LWorkMgr_w0;

    const-string v0, "gads:paw_cache:ttl_ms"

    const-wide/32 v1, 0xea60

    invoke-static {v1, v2, v0}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lfe;->pCMOplmOO:LWorkMgr_w0;

    return-void
.end method
