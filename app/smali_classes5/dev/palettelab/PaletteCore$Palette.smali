.class public final Ldev/palettelab/PaletteCore$Palette;
.super Ljava/lang/Object;
.source "PaletteCore.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/palettelab/PaletteCore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Palette"
.end annotation


# instance fields
.field public cols:[Ljava/lang/String;

.field public d:D

.field public mood:Ljava/lang/String;

.field public n:I

.field public name:Ljava/lang/String;

.field public readable:Z


# direct methods
.method public constructor <init>()V
    .registers 1

    .prologue
    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
