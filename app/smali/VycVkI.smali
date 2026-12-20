.class public final synthetic LVycVkI;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOeH2scV0n;


# instance fields
.field public final synthetic AAWjF6fH:LA9fVfH659;

.field public final synthetic ADIKda:LNt31MBi;

.field public final synthetic ETXmI:LGLRender_q04aYW;

.field public final synthetic LyrUgTu:F

.field public final synthetic QVd7WzeM:LDataModel_fWKegs;

.field public final synthetic wZgCypW:LPoseTrack_oXtxfp9;

.field public final synthetic yzolvGg:LuIPuN;


# direct methods
.method public synthetic constructor <init>(LNt31MBi;LA9fVfH659;LDataModel_fWKegs;LGLRender_q04aYW;LuIPuN;FLPoseTrack_oXtxfp9;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVycVkI;->ADIKda:LNt31MBi;

    iput-object p2, p0, LVycVkI;->AAWjF6fH:LA9fVfH659;

    iput-object p3, p0, LVycVkI;->QVd7WzeM:LDataModel_fWKegs;

    iput-object p4, p0, LVycVkI;->ETXmI:LGLRender_q04aYW;

    iput-object p5, p0, LVycVkI;->yzolvGg:LuIPuN;

    iput p6, p0, LVycVkI;->LyrUgTu:F

    iput-object p7, p0, LVycVkI;->wZgCypW:LPoseTrack_oXtxfp9;

    return-void
.end method


# virtual methods
.method public final f6rOkeW()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LVycVkI;->ADIKda:LNt31MBi;

    if-eqz v0, :cond_0

    iget-object v0, p0, LVycVkI;->AAWjF6fH:LA9fVfH659;

    if-nez v0, :cond_0

    iget-object v0, p0, LVycVkI;->ETXmI:LGLRender_q04aYW;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LVycVkI;->yzolvGg:LuIPuN;

    iget v1, p0, LVycVkI;->LyrUgTu:F

    iget-object v2, p0, LVycVkI;->wZgCypW:LPoseTrack_oXtxfp9;

    invoke-static {v0, v1, v2}, LGLRender_q04aYW;->udFZ2CUi(LuIPuN;FLPoseTrack_oXtxfp9;)J

    move-result-wide v0

    iget-object p0, p0, LVycVkI;->QVd7WzeM:LDataModel_fWKegs;

    iput-wide v0, p0, LDataModel_fWKegs;->ADIKda:J

    :cond_0
    const p0, 0x84c0

    invoke-static {p0}, Landroid/opengl/GLES20;->glActiveTexture(I)V

    sget-object p0, LRHta768t;->f6rOkeW:LRHta768t;

    return-object p0
.end method
