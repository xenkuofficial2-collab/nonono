.class public final LWorkMgr_xj0x3;
.super LWorkMgr_oNs2ozoXF;
.source "SourceFile"


# instance fields
.field public final synthetic AAWjF6fH:LWorkMgr_w6epFAJOX;

.field public final synthetic QVd7WzeM:Ljava/util/UUID;


# direct methods
.method public constructor <init>(LWorkMgr_w6epFAJOX;Ljava/util/UUID;)V
    .locals 0

    iput-object p1, p0, LWorkMgr_xj0x3;->AAWjF6fH:LWorkMgr_w6epFAJOX;

    iput-object p2, p0, LWorkMgr_xj0x3;->QVd7WzeM:Ljava/util/UUID;

    invoke-direct {p0}, LWorkMgr_oNs2ozoXF;-><init>()V

    return-void
.end method


# virtual methods
.method public final whjgU()V
    .locals 2

    iget-object v0, p0, LWorkMgr_xj0x3;->AAWjF6fH:LWorkMgr_w6epFAJOX;

    iget-object v1, v0, LWorkMgr_w6epFAJOX;->ezDzCv6:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->ezDzCv6()V

    :try_start_0
    iget-object p0, p0, LWorkMgr_xj0x3;->QVd7WzeM:Ljava/util/UUID;

    invoke-virtual {p0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, p0}, LWorkMgr_oNs2ozoXF;->f6rOkeW(LWorkMgr_w6epFAJOX;Ljava/lang/String;)V

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->wZgCypW()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    iget-object p0, v0, LWorkMgr_w6epFAJOX;->whjgU:LNUGcc17J;

    iget-object v1, v0, LWorkMgr_w6epFAJOX;->ezDzCv6:Landroidx/work/impl/WorkDatabase;

    iget-object v0, v0, LWorkMgr_w6epFAJOX;->l844Z:Ljava/util/List;

    invoke-static {p0, v1, v0}, LWorkMgr_bwZjasqjM;->whjgU(LNUGcc17J;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    return-void

    :catchall_0
    move-exception p0

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->QVd7WzeM()V

    throw p0
.end method
