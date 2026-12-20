.class public final LMZ0JgHC;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f6rOkeW:LDataModel_eQlr9C;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LDataModel_eQlr9C;

    const-string v1, "P(?:(\\d+)Y)?(?:(\\d+)M)?(?:(\\d+)W)?(?:(\\d+)D)?"

    invoke-direct {v0, v1}, LDataModel_eQlr9C;-><init>(Ljava/lang/String;)V

    sput-object v0, LMZ0JgHC;->f6rOkeW:LDataModel_eQlr9C;

    return-void
.end method
