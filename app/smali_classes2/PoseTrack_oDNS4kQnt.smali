.class public final enum LPoseTrack_oDNS4kQnt;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum AAWjF6fH:LPoseTrack_oDNS4kQnt;

.field public static final enum ADIKda:LPoseTrack_oDNS4kQnt;

.field public static final enum ETXmI:LPoseTrack_oDNS4kQnt;

.field public static final synthetic K9OlLG:[LPoseTrack_oDNS4kQnt;

.field public static final enum LyrUgTu:LPoseTrack_oDNS4kQnt;

.field public static final enum QVd7WzeM:LPoseTrack_oDNS4kQnt;

.field public static final enum wZgCypW:LPoseTrack_oDNS4kQnt;

.field public static final enum yzolvGg:LPoseTrack_oDNS4kQnt;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, LPoseTrack_oDNS4kQnt;

    const-string v1, "Invalid"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LPoseTrack_oDNS4kQnt;->ADIKda:LPoseTrack_oDNS4kQnt;

    new-instance v1, LPoseTrack_oDNS4kQnt;

    const-string v2, "Cancelled"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LPoseTrack_oDNS4kQnt;->AAWjF6fH:LPoseTrack_oDNS4kQnt;

    new-instance v2, LPoseTrack_oDNS4kQnt;

    const-string v3, "InitialPending"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LPoseTrack_oDNS4kQnt;->QVd7WzeM:LPoseTrack_oDNS4kQnt;

    new-instance v3, LPoseTrack_oDNS4kQnt;

    const-string v4, "RecomposePending"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LPoseTrack_oDNS4kQnt;->ETXmI:LPoseTrack_oDNS4kQnt;

    new-instance v4, LPoseTrack_oDNS4kQnt;

    const-string v5, "Recomposing"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LPoseTrack_oDNS4kQnt;->yzolvGg:LPoseTrack_oDNS4kQnt;

    new-instance v5, LPoseTrack_oDNS4kQnt;

    const-string v6, "ApplyPending"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v5, LPoseTrack_oDNS4kQnt;->LyrUgTu:LPoseTrack_oDNS4kQnt;

    new-instance v6, LPoseTrack_oDNS4kQnt;

    const-string v7, "Applied"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v6, LPoseTrack_oDNS4kQnt;->wZgCypW:LPoseTrack_oDNS4kQnt;

    filled-new-array/range {v0 .. v6}, [LPoseTrack_oDNS4kQnt;

    move-result-object v0

    sput-object v0, LPoseTrack_oDNS4kQnt;->K9OlLG:[LPoseTrack_oDNS4kQnt;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LPoseTrack_oDNS4kQnt;
    .locals 1

    const-class v0, LPoseTrack_oDNS4kQnt;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LPoseTrack_oDNS4kQnt;

    return-object p0
.end method

.method public static values()[LPoseTrack_oDNS4kQnt;
    .locals 1

    sget-object v0, LPoseTrack_oDNS4kQnt;->K9OlLG:[LPoseTrack_oDNS4kQnt;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LPoseTrack_oDNS4kQnt;

    return-object v0
.end method
